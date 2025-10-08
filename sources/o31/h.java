package o31;

import android.widget.FrameLayout;
import com.tencent.magicbrush.ui.MagicBrushView;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f316300d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f316301e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f316302f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f316303g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f316304h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MagicBrushView f316305i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f316306m;

    public h(int i16, int i17, int i18, int i19, i iVar, MagicBrushView magicBrushView, int i26) {
        this.f316300d = i16;
        this.f316301e = i17;
        this.f316302f = i18;
        this.f316303g = i19;
        this.f316304h = iVar;
        this.f316305i = magicBrushView;
        this.f316306m = i26;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f316300d, this.f316301e);
        layoutParams.setMargins(this.f316302f, this.f316303g, 0, 0);
        i iVar = this.f316304h;
        og.g gVar = iVar.f316308f;
        FrameLayout frameLayout = iVar.f316307e;
        o.d(frameLayout);
        int i16 = this.f316306m;
        MagicBrushView magicBrushView = this.f316305i;
        int iA = gVar.a(frameLayout, magicBrushView, i16);
        if (iA == -2) {
            magicBrushView.setLayoutParams(layoutParams);
            magicBrushView.requestLayout();
        } else {
            FrameLayout frameLayout2 = iVar.f316307e;
            o.d(frameLayout2);
            frameLayout2.removeView(magicBrushView);
            FrameLayout frameLayout3 = iVar.f316307e;
            o.d(frameLayout3);
            frameLayout3.addView(magicBrushView, iA, layoutParams);
        }
        magicBrushView.setOpaque(false);
    }
}
