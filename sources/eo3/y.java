package eo3;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.plugin.appbrand.jsapi.media.g6;
import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsMaskView f222541d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f222542e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(ScanGoodsMaskView scanGoodsMaskView, boolean z16) {
        super(0);
        this.f222541d = scanGoodsMaskView;
        this.f222542e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = ScanGoodsMaskView.f150290v1;
        ScanGoodsMaskView scanGoodsMaskView = this.f222541d;
        scanGoodsMaskView.v(true);
        ImageView imageView = scanGoodsMaskView.C;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("blurView");
            throw null;
        }
        imageView.setVisibility(8);
        ImageView imageView2 = scanGoodsMaskView.C;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("blurView");
            throw null;
        }
        imageView2.setImageBitmap(null);
        ImageView imageView3 = scanGoodsMaskView.A;
        if (imageView3 == null) {
            kotlin.jvm.internal.o.o("bottomBlurView");
            throw null;
        }
        imageView3.setVisibility(8);
        ImageView imageView4 = scanGoodsMaskView.A;
        if (imageView4 == null) {
            kotlin.jvm.internal.o.o("bottomBlurView");
            throw null;
        }
        imageView4.setImageBitmap(null);
        ImageView imageView5 = scanGoodsMaskView.B;
        if (imageView5 == null) {
            kotlin.jvm.internal.o.o(g6.NAME);
            throw null;
        }
        imageView5.setVisibility(8);
        ImageView imageView6 = scanGoodsMaskView.B;
        if (imageView6 == null) {
            kotlin.jvm.internal.o.o(g6.NAME);
            throw null;
        }
        imageView6.setImageBitmap(null);
        scanGoodsMaskView.t(true ^ this.f222542e);
        View view = scanGoodsMaskView.f150305z;
        if (view == null) {
            kotlin.jvm.internal.o.o("maskView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView$onPreviewReady$callback$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView$onPreviewReady$callback$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = scanGoodsMaskView.f150301x;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("successMarkView");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView$onPreviewReady$callback$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView$onPreviewReady$callback$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = scanGoodsMaskView.D;
        if (view3 != null) {
            view3.setTranslationY(0.0f);
        }
        scanGoodsMaskView.S = false;
        scanGoodsMaskView.T = false;
        scanGoodsMaskView.U = false;
        scanGoodsMaskView.W = null;
        scanGoodsMaskView.z();
        return oh5.f0.f319900a;
    }
}
