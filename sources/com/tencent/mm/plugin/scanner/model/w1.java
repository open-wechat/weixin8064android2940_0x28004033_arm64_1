package com.tencent.mm.plugin.scanner.model;

import android.view.View;
import android.view.animation.Animation;
import android.widget.TextView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanInfoMaskView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView;
import com.tencent.mm.plugin.scanner.view.BaseScanMaskView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class w1 {

    /* renamed from: a, reason: collision with root package name */
    public y f149743a;

    /* renamed from: b, reason: collision with root package name */
    public BaseScanMaskView f149744b;

    /* renamed from: c, reason: collision with root package name */
    public ScanSharedMaskView f149745c;

    /* renamed from: d, reason: collision with root package name */
    public ScanInfoMaskView f149746d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f149747e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.plugin.scanner.view.r f149748f;

    /* renamed from: g, reason: collision with root package name */
    public int f149749g;

    /* renamed from: h, reason: collision with root package name */
    public String f149750h = "";

    public final void a(boolean z16, boolean z17) {
        if (this.f149747e != z16) {
            if (z16) {
                BaseScanMaskView baseScanMaskView = this.f149744b;
                View targetSuccessMarkView = baseScanMaskView != null ? baseScanMaskView.getTargetSuccessMarkView() : null;
                ScanInfoMaskView scanInfoMaskView = this.f149746d;
                if (scanInfoMaskView != null) {
                    scanInfoMaskView.setAnchorView(targetSuccessMarkView);
                }
            }
            this.f149747e = z16;
            ScanSharedMaskView scanSharedMaskView = this.f149745c;
            if (scanSharedMaskView != null) {
                scanSharedMaskView.b(!z16);
            }
            ScanInfoMaskView scanInfoMaskView2 = this.f149746d;
            if (scanInfoMaskView2 != null) {
                View view = scanInfoMaskView2.f150372h;
                if (view == null) {
                    kotlin.jvm.internal.o.o("infoLayout");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showLoadingView", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showLoadingView", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                TextView textView = scanInfoMaskView2.f150374m;
                if (textView == null) {
                    kotlin.jvm.internal.o.o("opButton");
                    throw null;
                }
                textView.setVisibility(8);
                if (!z16) {
                    scanInfoMaskView2.setVisibility(8);
                    scanInfoMaskView2.f150385x = false;
                    View view2 = scanInfoMaskView2.f150370f;
                    if (view2 == null) {
                        kotlin.jvm.internal.o.o("loadingLayout");
                        throw null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showLoadingView", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showLoadingView", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    Animation animation = scanInfoMaskView2.f150376o;
                    if (animation != null) {
                        animation.cancel();
                    }
                    View view3 = scanInfoMaskView2.f150371g;
                    if (view3 == null) {
                        kotlin.jvm.internal.o.o("loadingIcon");
                        throw null;
                    }
                    view3.clearAnimation();
                } else if (z17) {
                    scanInfoMaskView2.f150377p = false;
                    scanInfoMaskView2.f150383v = true;
                    scanInfoMaskView2.f150384w = z17;
                    View view4 = scanInfoMaskView2.f150370f;
                    if (view4 == null) {
                        kotlin.jvm.internal.o.o("loadingLayout");
                        throw null;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(0);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showLoadingView", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/scanner/ui/widget/ScanInfoMaskView", "showLoadingView", "(ZZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    scanInfoMaskView2.setVisibility(4);
                    scanInfoMaskView2.post(new fo3.t0(scanInfoMaskView2));
                } else {
                    scanInfoMaskView2.b(false);
                }
            }
            BaseScanMaskView baseScanMaskView2 = this.f149744b;
            if (baseScanMaskView2 != null) {
                baseScanMaskView2.q(z16);
            }
        }
    }
}
