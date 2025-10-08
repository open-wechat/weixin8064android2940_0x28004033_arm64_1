package b22;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k f11265d;

    /* renamed from: e */
    public final /* synthetic */ boolean f11266e;

    public h(k kVar, boolean z16) {
        this.f11265d = kVar;
        this.f11266e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.f11265d;
        FrameLayout frameLayout = kVar.f11290e;
        if (frameLayout != null) {
            int width = frameLayout.getWidth();
            View viewFindViewById = kVar.getActivity().findViewById(R.id.io);
            int height = viewFindViewById != null ? viewFindViewById.getHeight() : 0;
            if (height == 0) {
                height = kVar.L3(width);
            }
            ImageView imageView = kVar.f11273h;
            ViewGroup.LayoutParams layoutParams = imageView != null ? imageView.getLayoutParams() : null;
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            layoutParams.height = height;
            ImageView imageView2 = kVar.f11273h;
            if (imageView2 != null) {
                imageView2.setLayoutParams(layoutParams);
            }
        }
        kVar.K3(this.f11266e);
    }
}
