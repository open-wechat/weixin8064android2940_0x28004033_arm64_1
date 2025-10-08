package r84;

import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes9.dex */
public final class h extends i84.e {
    @Override // i84.e, android.support.v4.media.session.o
    public void c() {
        super.c();
        ((t0) t0.f344539d).h(new a(this), "MicroMsg.TingRadioChannelMediaSessionCallBack");
    }

    @Override // i84.e, android.support.v4.media.session.o
    public void d() {
        super.d();
        ((t0) t0.f344539d).h(new b(this), "MicroMsg.TingRadioChannelMediaSessionCallBack");
    }

    @Override // android.support.v4.media.session.o
    public void f(long j16) {
        m2.j("MicroMsg.TingRadioChannelMediaSessionCallBack", "onSeekTo:" + j16, null);
        zs4.b.g(new c(this, j16));
    }

    @Override // android.support.v4.media.session.o
    public void g() {
        m2.j("MicroMsg.TingRadioChannelMediaSessionCallBack", "onSkipToNext", null);
        zs4.b.g(new d(this));
        ((t0) t0.f344539d).h(new e(this), "MicroMsg.TingRadioChannelMediaSessionCallBack");
    }

    @Override // android.support.v4.media.session.o
    public void h() {
        m2.j("MicroMsg.TingRadioChannelMediaSessionCallBack", "onSkipToPrevious", null);
        zs4.b.g(new f(this));
        ((t0) t0.f344539d).h(new g(this), "MicroMsg.TingRadioChannelMediaSessionCallBack");
    }

    @Override // i84.e
    public g74.a l() {
        return g74.a.f236589f;
    }
}
