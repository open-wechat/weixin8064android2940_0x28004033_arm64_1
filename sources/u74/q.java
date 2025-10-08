package u74;

import com.tencent.mm.plugin.ting.media.TingMediaBrowserService1;

/* loaded from: classes9.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingMediaBrowserService1 f370805d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(TingMediaBrowserService1 tingMediaBrowserService1) {
        super(0);
        this.f370805d = tingMediaBrowserService1;
    }

    @Override // di5.a
    public Object invoke() {
        return new p(this.f370805d);
    }
}
