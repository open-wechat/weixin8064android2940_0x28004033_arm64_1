package o31;

import android.widget.FrameLayout;
import com.tencent.magicbrush.ui.MagicBrushView;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f316298d;

    /* renamed from: e */
    public final /* synthetic */ MagicBrushView f316299e;

    public g(i iVar, MagicBrushView magicBrushView) {
        this.f316298d = iVar;
        this.f316299e = magicBrushView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.f316298d;
        og.g gVar = iVar.f316308f;
        gVar.getClass();
        MagicBrushView view = this.f316299e;
        o.g(view, "view");
        gVar.f319443a.remove(view);
        FrameLayout frameLayout = iVar.f316307e;
        o.d(frameLayout);
        frameLayout.removeView(view);
    }
}
