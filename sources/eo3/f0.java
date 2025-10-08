package eo3;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class f0 implements e65.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsMaskView f222498a;

    public f0(ScanGoodsMaskView scanGoodsMaskView) {
        this.f222498a = scanGoodsMaskView;
    }

    @Override // e65.f
    public void a(Object obj) {
        m2.j("MicroMsg.ScanGoodsMaskView", "showCustomView finish result: %b", (Boolean) obj);
        ScanGoodsMaskView scanGoodsMaskView = this.f222498a;
        scanGoodsMaskView.E = true;
        LinearLayout linearLayout = scanGoodsMaskView.I;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("customTipsImageContainer");
            throw null;
        }
        linearLayout.setVisibility(0);
        ImageView imageView = scanGoodsMaskView.F;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("customMaskView");
            throw null;
        }
        imageView.setVisibility(0);
        scanGoodsMaskView.Q = scanGoodsMaskView.getResources().getDimensionPixelSize(R.dimen.a9b);
        View view = scanGoodsMaskView.f150301x;
        if (view == null) {
            kotlin.jvm.internal.o.o("successMarkView");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView$onSetCustomBackgroundSuccess$5", "onTerminate", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/scangoods/widget/ScanGoodsMaskView$onSetCustomBackgroundSuccess$5", "onTerminate", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ImageView imageView2 = scanGoodsMaskView.G;
        if (imageView2 != null) {
            scanGoodsMaskView.f150301x = imageView2;
        } else {
            kotlin.jvm.internal.o.o("customSuccessView");
            throw null;
        }
    }
}
