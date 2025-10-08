package n84;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.WeakPtr;

/* loaded from: classes9.dex */
public final class s extends i84.e {

    /* renamed from: k, reason: collision with root package name */
    public final g74.a f309423k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(WeakPtr weakPtr, g84.c config, g74.a tingBizType) {
        super(weakPtr);
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(tingBizType, "tingBizType");
        this.f309423k = tingBizType;
    }

    @Override // i84.e, android.support.v4.media.session.o
    public void c() {
        super.c();
    }

    @Override // i84.e, android.support.v4.media.session.o
    public void d() {
        super.d();
    }

    @Override // android.support.v4.media.session.o
    public void f(long j16) {
        m2.j("MicroMsg.TingRadioChannelMediaSessionCallBack", "onSeekTo:" + j16, null);
        zs4.b.g(new p(this, j16));
    }

    @Override // android.support.v4.media.session.o
    public void g() {
        m2.j("MicroMsg.TingRadioChannelMediaSessionCallBack", "onSkipToNext", null);
        zs4.b.g(new q(this));
    }

    @Override // android.support.v4.media.session.o
    public void h() {
        m2.j("MicroMsg.TingRadioChannelMediaSessionCallBack", "onSkipToPrevious", null);
        zs4.b.g(new r(this));
    }

    @Override // i84.e
    public g74.a l() {
        return this.f309423k;
    }
}
