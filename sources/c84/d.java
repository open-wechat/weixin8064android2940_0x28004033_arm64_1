package c84;

import android.content.Context;
import android.view.Surface;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ui.TXCloudVideoView;
import gf5.hc0;
import gf5.kb0;
import xh0.t;
import xh0.w;
import xh0.y;
import y00.l0;

/* loaded from: classes9.dex */
public final class d implements a84.c, a84.b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f20857a;

    /* renamed from: b, reason: collision with root package name */
    public a84.a f20858b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f20859c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f20860d;

    /* renamed from: e, reason: collision with root package name */
    public kb0 f20861e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f20862f;

    /* renamed from: g, reason: collision with root package name */
    public final w f20863g;

    /* renamed from: h, reason: collision with root package name */
    public final int f20864h;

    /* renamed from: i, reason: collision with root package name */
    public final String f20865i;

    /* renamed from: j, reason: collision with root package name */
    public di5.l f20866j;

    public d(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f20857a = context;
        w wVarAa = ((v00.q) ((l0) n0.c(l0.class))).aa(context);
        this.f20863g = wVarAa;
        int iHashCode = hashCode();
        this.f20864h = iHashCode;
        this.f20865i = "MicroMsg.TingFinderLivePlayerCore@" + iHashCode;
        ((t) wVarAa).G(y.A, 21);
        sb5.d dVar = ((t) wVarAa).f423677f;
        if (dVar != null) {
            dVar.f354646h = new a(this);
        }
        ((t) wVarAa).K(0);
        ((t) wVarAa).E(new b(this));
    }

    @Override // a84.b
    public void a(di5.l lVar) {
        this.f20866j = lVar;
        if (lVar != null) {
            lVar.invoke(this);
        }
    }

    @Override // a84.c
    public float b() {
        return 1.0f;
    }

    @Override // a84.b
    public di5.l c() {
        return this.f20866j;
    }

    @Override // a84.c
    public void d(float f16) {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e() {
        /*
            Method dump skipped, instructions count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c84.d.e():void");
    }

    @Override // a84.c
    public void f(boolean z16) {
        this.f20860d = true;
        w.s(this.f20863g, false, true, false, 4, null);
    }

    @Override // a84.c
    public long g() {
        return 0L;
    }

    @Override // a84.c
    public long h() {
        return 0L;
    }

    @Override // a84.c
    public kb0 i() {
        kb0 kb0Var = this.f20861e;
        if (kb0Var == null) {
            kb0 kb0Var2 = kb0.f241598q;
            kotlin.jvm.internal.o.f(kb0Var2, "getDefaultInstance(...)");
            return kb0Var2;
        }
        if (kb0Var != null) {
            return kb0Var;
        }
        kotlin.jvm.internal.o.o("mPlayingItem");
        throw null;
    }

    @Override // a84.c
    public long j() {
        return 0L;
    }

    @Override // a84.c
    public String k() {
        return "TingFinderLivePlayerCore";
    }

    @Override // a84.c
    public void l(byte[] buffer, boolean z16, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(buffer, "buffer");
        m2.j(this.f20865i, "setAudioMixPcmBuffer sr:" + i17 + ", ch:" + i19 + ", format:" + i18 + ", len:" + buffer.length, null);
    }

    @Override // a84.c
    public void m(a84.a aVar) {
        this.f20858b = aVar;
    }

    @Override // a84.c
    public void n(hc0 tingPlayerContext) {
        kotlin.jvm.internal.o.g(tingPlayerContext, "tingPlayerContext");
        if (tingPlayerContext.f240671m[1]) {
            kb0 kb0VarB = tingPlayerContext.b();
            kotlin.jvm.internal.o.f(kb0VarB, "getPlayingItem(...)");
            this.f20861e = kb0VarB;
            e();
            return;
        }
        a84.a aVar = this.f20858b;
        if (aVar != null) {
            a84.a.a(aVar, 12, null, 2, null);
        }
    }

    @Override // a84.c
    public int o() {
        return this.f20864h;
    }

    @Override // a84.c
    public void release() {
        stop();
        ((t) this.f20863g).x();
    }

    @Override // a84.c
    public void reset() {
    }

    @Override // a84.c
    public void resume() {
        this.f20860d = false;
        if (this.f20861e != null) {
            e();
        } else {
            m2.s(this.f20865i, "resume but playingItem not initialized", null);
        }
    }

    @Override // a84.c
    public void seek(long j16) {
    }

    @Override // a84.b
    public void setSurface(Surface surface) {
        if (surface != null) {
            ((yh0.c) this.f20863g).n(surface, 0, 0);
        }
    }

    @Override // a84.c
    public void setVolume(float f16) {
    }

    @Override // a84.c
    public void stop() {
        m2.j(this.f20865i, "stop", null);
        this.f20858b = null;
        this.f20859c = true;
        w.s(this.f20863g, true, false, false, 6, null);
    }

    @Override // a84.b
    public int videoHeight() {
        TXCloudVideoView tXCloudVideoViewL = ((t) this.f20863g).l();
        if (tXCloudVideoViewL != null) {
            return tXCloudVideoViewL.getHeight();
        }
        return 0;
    }

    @Override // a84.b
    public int videoWidth() {
        TXCloudVideoView tXCloudVideoViewL = ((t) this.f20863g).l();
        if (tXCloudVideoViewL != null) {
            return tXCloudVideoViewL.getWidth();
        }
        return 0;
    }
}
