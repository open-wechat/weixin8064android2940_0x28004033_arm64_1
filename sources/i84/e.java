package i84;

import android.os.Bundle;
import b94.e2;
import b94.n1;
import b94.p1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.WeakPtr;
import f74.v4;
import gf5.gc0;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public abstract class e extends android.support.v4.media.session.o {

    /* renamed from: f, reason: collision with root package name */
    public WeakPtr f268334f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f268335g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final int f268336h = 3000;

    /* renamed from: i, reason: collision with root package name */
    public final int f268337i = 10;

    /* renamed from: j, reason: collision with root package name */
    public gc0 f268338j;

    public e(WeakPtr weakPtr) {
        this.f268334f = weakPtr;
    }

    @Override // android.support.v4.media.session.o
    public void c() {
        if (!k()) {
            m2.j("MicroMsg.TingPlayAppBaseMediaSessionCallBack", "onPause call too much, just return", null);
            return;
        }
        e2 e2VarM = m();
        boolean z16 = false;
        if (e2VarM != null && !v4.b(e2VarM).i()) {
            z16 = true;
        }
        if (!z16) {
            m2.s("MicroMsg.TingPlayAppBaseMediaSessionCallBack", "onPause call but now is idle", null);
        } else {
            m2.j("MicroMsg.TingPlayAppBaseMediaSessionCallBack", "onPause", null);
            zs4.b.g(new b(this));
        }
    }

    @Override // android.support.v4.media.session.o
    public void d() {
        if (!k()) {
            m2.j("MicroMsg.TingPlayAppBaseMediaSessionCallBack", "onPlay call too much, just return", null);
            return;
        }
        e2 e2VarM = m();
        boolean z16 = false;
        if (e2VarM != null && !v4.b(e2VarM).i()) {
            z16 = true;
        }
        if (!z16) {
            m2.s("MicroMsg.TingPlayAppBaseMediaSessionCallBack", "onPlay call but now is idle", null);
        } else {
            m2.j("MicroMsg.TingPlayAppBaseMediaSessionCallBack", "onPlay", null);
            zs4.b.g(new c(this));
        }
    }

    @Override // android.support.v4.media.session.o
    public void e(String str, Bundle bundle) {
        m2.j("MicroMsg.TingPlayAppBaseMediaSessionCallBack", "onPlayFromMediaId mediaId: " + str, null);
    }

    @Override // android.support.v4.media.session.o
    public void i() {
        m2.j("MicroMsg.TingPlayAppBaseMediaSessionCallBack", "onStop", null);
        zs4.b.g(new d(this));
    }

    public final synchronized boolean k() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (!this.f268335g.isEmpty()) {
            Object first = this.f268335g.getFirst();
            kotlin.jvm.internal.o.f(first, "getFirst(...)");
            if (Math.abs(jCurrentTimeMillis - ((Number) first).longValue()) <= this.f268336h) {
                break;
            }
            this.f268335g.removeFirst();
        }
        if (this.f268335g.size() >= this.f268337i) {
            return false;
        }
        this.f268335g.addLast(Long.valueOf(jCurrentTimeMillis));
        return true;
    }

    public abstract g74.a l();

    public e2 m() {
        n1 n1Var;
        WeakPtr weakPtr = this.f268334f;
        if (weakPtr == null || (n1Var = (n1) weakPtr.lock()) == null) {
            return null;
        }
        return ((p1) n1Var).o0();
    }
}
