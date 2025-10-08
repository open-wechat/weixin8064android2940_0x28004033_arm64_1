package oq3;

import com.tencent.mm.plugin.sight.decode.ui.AdVideoPlayerLoadingBar;

/* loaded from: classes3.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdVideoPlayerLoadingBar f321421d;

    public c(AdVideoPlayerLoadingBar adVideoPlayerLoadingBar) {
        this.f321421d = adVideoPlayerLoadingBar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f321421d.q();
    }
}
