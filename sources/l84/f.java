package l84;

import com.tencent.mm.plugin.ting.playapp.basic.now_playing.TingPlayAppMediaBrowserService;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingPlayAppMediaBrowserService f296695d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(TingPlayAppMediaBrowserService tingPlayAppMediaBrowserService) {
        super(0);
        this.f296695d = tingPlayAppMediaBrowserService;
    }

    @Override // di5.a
    public Object invoke() {
        return new c(new WeakReference((Runnable) ((oh5.n) this.f296695d.B).getValue()));
    }
}
