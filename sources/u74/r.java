package u74;

import com.tencent.mm.plugin.ting.media.TingMediaBrowserService1;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingMediaBrowserService1 f370806d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(TingMediaBrowserService1 tingMediaBrowserService1) {
        super(0);
        this.f370806d = tingMediaBrowserService1;
    }

    @Override // di5.a
    public Object invoke() {
        return new o(new WeakReference((Runnable) ((oh5.n) this.f370806d.F).getValue()));
    }
}
