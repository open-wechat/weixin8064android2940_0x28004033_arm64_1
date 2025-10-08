package to;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes14.dex */
public class l {

    /* renamed from: b, reason: collision with root package name */
    public final xo.l f366086b;

    /* renamed from: c, reason: collision with root package name */
    public final xo.i f366087c;

    /* renamed from: e, reason: collision with root package name */
    public volatile long f366089e = -1;

    /* renamed from: a, reason: collision with root package name */
    public final List f366085a = new LinkedList();

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f366088d = new AtomicBoolean(false);

    public l(xo.i iVar, n nVar) {
        this.f366087c = iVar;
        this.f366086b = new xo.l(nVar, new k(this));
    }

    public void a(uo.a aVar) {
        c();
        Objects.toString(aVar);
        xo.l lVar = this.f366086b;
        if (aVar == null) {
            lVar.getClass();
        } else {
            xo.j jVar = lVar.f425679a;
            xo.j jVar2 = jVar.f425678c;
            while (jVar2 != jVar) {
                if (lVar.f425680b.compare(jVar2.f425676a, aVar) <= 0) {
                    break;
                } else {
                    jVar2 = jVar2.f425678c;
                }
            }
            if (!aVar.equals(jVar2.f425676a)) {
                xo.j jVar3 = jVar2.f425677b;
                xo.j jVar4 = new xo.j(aVar, jVar3, jVar2);
                jVar3.f425678c = jVar4;
                jVar2.f425677b = jVar4;
                lVar.f425682d++;
            }
        }
        e();
    }

    public void b() {
        m2.j("DanmakuDataSource", "clear danmaku queue", null);
        c();
        xo.l lVar = this.f366086b;
        xo.j jVar = lVar.f425679a;
        jVar.f425677b = jVar;
        jVar.f425678c = jVar;
        lVar.f425682d = 0;
        e();
    }

    public final void c() {
        while (!this.f366088d.compareAndSet(false, true)) {
            Thread.yield();
        }
    }

    public void d() {
        c();
        xo.j jVar = this.f366086b.f425679a;
        xo.j jVar2 = jVar.f425678c;
        uo.a aVar = (uo.a) (jVar2 != jVar ? jVar2.f425676a : null);
        if (aVar == null) {
            this.f366089e = -1L;
        } else {
            this.f366089e = aVar.f374528f;
        }
        e();
    }

    public final void e() {
        while (!this.f366088d.compareAndSet(true, false)) {
            m2.e("DanmakuDataSource", "update end is blocked! this can not happend!", null);
            Thread.yield();
        }
    }
}
