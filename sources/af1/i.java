package af1;

import com.tencent.magicbrush.ui.MagicBrushView;

/* loaded from: classes8.dex */
public final class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f2847d;

    public i(s sVar) {
        this.f2847d = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            MagicBrushView magicBrushView = this.f2847d.f2886v;
            if (magicBrushView != null) {
                magicBrushView.a();
            }
        } catch (Exception unused) {
        }
        this.f2847d.f2886v = null;
        this.f2847d.f2885u = null;
    }
}
