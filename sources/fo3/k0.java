package fo3;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeProductMergeMaskView;
import go3.z2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class k0 implements k1 {

    /* renamed from: a */
    public final /* synthetic */ k1 f232428a;

    /* renamed from: b */
    public final /* synthetic */ ScanCodeProductMergeMaskView f232429b;

    public k0(k1 k1Var, ScanCodeProductMergeMaskView scanCodeProductMergeMaskView) {
        this.f232428a = k1Var;
        this.f232429b = scanCodeProductMergeMaskView;
    }

    @Override // fo3.k1
    public void a(int i16, long j16, int i17) {
        this.f232428a.a(i16, j16, i17);
    }

    @Override // fo3.k1
    public void b(int i16) {
        ScanCodeProductMergeMaskView scanCodeProductMergeMaskView = this.f232429b;
        scanCodeProductMergeMaskView.E1 = i16;
        this.f232428a.b(i16);
        if (i16 != 3) {
            if (i16 != 6) {
                return;
            }
            Bitmap bitmap = scanCodeProductMergeMaskView.B1;
            if (bitmap != null && !bitmap.isRecycled()) {
                ImageView imageView = scanCodeProductMergeMaskView.f150359s1;
                if (imageView == null) {
                    kotlin.jvm.internal.o.o("blurView");
                    throw null;
                }
                imageView.setAlpha(1.0f);
                imageView.setImageBitmap(scanCodeProductMergeMaskView.B1);
                imageView.setVisibility(0);
                scanCodeProductMergeMaskView.D1 = true;
            }
            View view = scanCodeProductMergeMaskView.f150356p1;
            if (view != null) {
                view.setOnClickListener(null);
                return;
            } else {
                kotlin.jvm.internal.o.o("maskView");
                throw null;
            }
        }
        ImageView imageView2 = scanCodeProductMergeMaskView.f150359s1;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("blurView");
            throw null;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = imageView2.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        View view2 = scanCodeProductMergeMaskView.f150356p1;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("maskView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeProductMergeMaskView", "switchScanProductViewExpand", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeProductMergeMaskView", "switchScanProductViewExpand", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        z2.a(view2, 0.0f, 0.7f, 250L, new l0(scanCodeProductMergeMaskView));
        view2.setOnClickListener(new m0(scanCodeProductMergeMaskView));
        z2.a(scanCodeProductMergeMaskView.getScanTips(), 1.0f, 0.0f, 250L, null);
    }

    @Override // fo3.k1
    public void c(int i16, int i17) {
        this.f232428a.c(i16, i17);
    }
}
