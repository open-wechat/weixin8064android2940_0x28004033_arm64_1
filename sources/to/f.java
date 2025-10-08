package to;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class f implements s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f366060a;

    public f(j jVar) {
        this.f366060a = jVar;
    }

    @Override // to.s
    public void a(uo.a aVar) {
        l lVar = this.f366060a.f366070i;
        lVar.c();
        m2.j("DanmakuDataSource", "addNow: danmaku = " + aVar, null);
        xo.l lVar2 = lVar.f366086b;
        if (aVar == null) {
            lVar2.getClass();
        } else {
            xo.j jVar = lVar2.f425679a;
            xo.j jVar2 = jVar.f425677b;
            while (jVar2 != jVar) {
                if (lVar2.f425680b.compare(jVar2.f425676a, aVar) >= 0) {
                    break;
                } else {
                    jVar2 = jVar2.f425677b;
                }
            }
            if (!aVar.equals(jVar2.f425676a)) {
                xo.j jVar3 = jVar2.f425678c;
                xo.j jVar4 = new xo.j(aVar, jVar2, jVar3);
                jVar3.f425677b = jVar4;
                jVar2.f425678c = jVar4;
                lVar2.f425682d++;
            }
        }
        lVar.e();
    }
}
