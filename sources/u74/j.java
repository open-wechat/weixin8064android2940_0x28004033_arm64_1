package u74;

import com.tencent.mm.plugin.ting.media.TingMediaBrowserService;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingMediaBrowserService f370787d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(TingMediaBrowserService tingMediaBrowserService) {
        super(0);
        this.f370787d = tingMediaBrowserService;
    }

    @Override // di5.a
    public Object invoke() {
        return new g(new WeakReference((Runnable) ((oh5.n) this.f370787d.A).getValue()));
    }
}
