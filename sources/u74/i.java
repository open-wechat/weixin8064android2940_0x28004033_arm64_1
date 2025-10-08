package u74;

import com.tencent.mm.plugin.ting.media.TingMediaBrowserService;

/* loaded from: classes9.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingMediaBrowserService f370786d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(TingMediaBrowserService tingMediaBrowserService) {
        super(0);
        this.f370786d = tingMediaBrowserService;
    }

    @Override // di5.a
    public Object invoke() {
        return new h(this.f370786d);
    }
}
