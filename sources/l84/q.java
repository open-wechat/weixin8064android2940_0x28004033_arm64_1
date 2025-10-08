package l84;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.WeakPtr;
import gf5.kc0;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class q extends android.support.v4.media.session.o {

    /* renamed from: f, reason: collision with root package name */
    public final g84.c f296719f;

    /* renamed from: g, reason: collision with root package name */
    public final WeakPtr f296720g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f296721h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final int f296722i = 3000;

    /* renamed from: j, reason: collision with root package name */
    public final int f296723j = 10;

    public q(g84.c cVar, WeakPtr weakPtr) {
        this.f296719f = cVar;
        this.f296720g = weakPtr;
    }

    @Override // android.support.v4.media.session.o
    public void c() {
        if (!k()) {
            m2.j("MicroMsg.TingPlayAppMediaSessionCallback", "onPause call too much, just return", null);
            return;
        }
        do5.m mVarL = l();
        if ((mVarL != null ? ((do5.n) mVarL).q1() : null) == kc0.Idle) {
            m2.s("MicroMsg.TingPlayAppMediaSessionCallback", "onPause call but now is idle", null);
        } else {
            m2.j("MicroMsg.TingPlayAppMediaSessionCallback", "onPause", null);
            zs4.b.g(new k(this));
        }
    }

    @Override // android.support.v4.media.session.o
    public void d() {
        if (!k()) {
            m2.j("MicroMsg.TingPlayAppMediaSessionCallback", "onPlay call too much, just return", null);
            return;
        }
        do5.m mVarL = l();
        if ((mVarL != null ? ((do5.n) mVarL).q1() : null) == kc0.Idle) {
            m2.s("MicroMsg.TingPlayAppMediaSessionCallback", "onPlay call but now is idle", null);
        } else {
            m2.j("MicroMsg.TingPlayAppMediaSessionCallback", "onPlay", null);
            zs4.b.g(new l(this));
        }
    }

    @Override // android.support.v4.media.session.o
    public void e(String str, Bundle bundle) {
        m2.j("MicroMsg.TingPlayAppMediaSessionCallback", "onPlayFromMediaId mediaId: " + str, null);
    }

    @Override // android.support.v4.media.session.o
    public void f(long j16) {
        m2.j("MicroMsg.TingPlayAppMediaSessionCallback", "onSeekTo:" + j16, null);
        zs4.b.g(new m(this, j16));
    }

    @Override // android.support.v4.media.session.o
    public void g() {
        m2.j("MicroMsg.TingPlayAppMediaSessionCallback", "onSkipToNext", null);
        zs4.b.g(new n(this));
    }

    @Override // android.support.v4.media.session.o
    public void h() {
        m2.j("MicroMsg.TingPlayAppMediaSessionCallback", "onSkipToPrevious", null);
        zs4.b.g(new o(this));
    }

    @Override // android.support.v4.media.session.o
    public void i() {
        m2.j("MicroMsg.TingPlayAppMediaSessionCallback", "onStop", null);
        zs4.b.g(new p(this));
    }

    public final synchronized boolean k() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (!this.f296721h.isEmpty()) {
            Object first = this.f296721h.getFirst();
            kotlin.jvm.internal.o.f(first, "getFirst(...)");
            if (Math.abs(jCurrentTimeMillis - ((Number) first).longValue()) <= this.f296722i) {
                break;
            }
            this.f296721h.removeFirst();
        }
        if (this.f296721h.size() >= this.f296723j) {
            return false;
        }
        this.f296721h.addLast(Long.valueOf(jCurrentTimeMillis));
        return true;
    }

    public final do5.m l() {
        do5.g gVar;
        WeakPtr weakPtr = this.f296720g;
        if (weakPtr == null || (gVar = (do5.g) weakPtr.lock()) == null) {
            return null;
        }
        return ((do5.i) gVar).g0();
    }
}
