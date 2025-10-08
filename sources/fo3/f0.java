package fo3;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.plugin.appbrand.jsapi.media.g6;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeProductMergeMaskView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanProductMaskDecorView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ScanCodeProductMergeMaskView f232390d;

    /* renamed from: e */
    public final /* synthetic */ boolean f232391e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(ScanCodeProductMergeMaskView scanCodeProductMergeMaskView, boolean z16) {
        super(0);
        this.f232390d = scanCodeProductMergeMaskView;
        this.f232391e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        ScanCodeProductMergeMaskView scanCodeProductMergeMaskView = this.f232390d;
        ImageView imageView = scanCodeProductMergeMaskView.f150359s1;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("blurView");
            throw null;
        }
        imageView.setVisibility(8);
        ImageView imageView2 = scanCodeProductMergeMaskView.f150359s1;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("blurView");
            throw null;
        }
        imageView2.setImageBitmap(null);
        ImageView imageView3 = scanCodeProductMergeMaskView.f150357q1;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("bottomBlurView");
            throw null;
        }
        imageView3.setVisibility(8);
        ImageView imageView4 = scanCodeProductMergeMaskView.f150357q1;
        if (imageView4 == null) {
            kotlin.jvm.internal.o.o("bottomBlurView");
            throw null;
        }
        imageView4.setImageBitmap(null);
        ImageView imageView5 = scanCodeProductMergeMaskView.f150358r1;
        if (imageView5 == null) {
            kotlin.jvm.internal.o.o(g6.NAME);
            throw null;
        }
        imageView5.setVisibility(8);
        ImageView imageView6 = scanCodeProductMergeMaskView.f150358r1;
        if (imageView6 == null) {
            kotlin.jvm.internal.o.o(g6.NAME);
            throw null;
        }
        imageView6.setImageBitmap(null);
        scanCodeProductMergeMaskView.t(!this.f232391e);
        View view = scanCodeProductMergeMaskView.f150356p1;
        if (view == null) {
            kotlin.jvm.internal.o.o("maskView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeProductMergeMaskView$onPreviewReady$callback$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeProductMergeMaskView$onPreviewReady$callback$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = scanCodeProductMergeMaskView.f150360t1;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("successMarkView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeProductMergeMaskView$onPreviewReady$callback$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeProductMergeMaskView$onPreviewReady$callback$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = scanCodeProductMergeMaskView.f150362v1;
        if (view3 != null) {
            view3.setTranslationY(0.0f);
        }
        ScanProductMaskDecorView scanProductMaskDecorView = scanCodeProductMergeMaskView.f150361u1;
        if (scanProductMaskDecorView == null) {
            kotlin.jvm.internal.o.o("scanProductListView");
            throw null;
        }
        scanProductMaskDecorView.setAlpha(1.0f);
        scanCodeProductMergeMaskView.f150365y1 = false;
        scanCodeProductMergeMaskView.f150366z1 = false;
        scanCodeProductMergeMaskView.A1 = false;
        scanCodeProductMergeMaskView.C1 = null;
        scanCodeProductMergeMaskView.D();
        return oh5.f0.f319900a;
    }
}
