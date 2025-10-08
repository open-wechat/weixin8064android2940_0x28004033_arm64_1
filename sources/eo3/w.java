package eo3;

import android.widget.LinearLayout;
import com.tencent.mm.plugin.scanner.ui.scangoods.widget.ScanGoodsMaskView;

/* loaded from: classes3.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanGoodsMaskView f222539d;

    public w(ScanGoodsMaskView scanGoodsMaskView) {
        this.f222539d = scanGoodsMaskView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ScanGoodsMaskView scanGoodsMaskView = this.f222539d;
        if (scanGoodsMaskView.E) {
            LinearLayout linearLayout = scanGoodsMaskView.I;
            if (linearLayout == null) {
                kotlin.jvm.internal.o.o("customTipsImageContainer");
                throw null;
            }
            if (linearLayout.getVisibility() == 0) {
                LinearLayout linearLayout2 = scanGoodsMaskView.I;
                if (linearLayout2 == null) {
                    kotlin.jvm.internal.o.o("customTipsImageContainer");
                    throw null;
                }
                n4.t tVar = new n4.t(linearLayout2, n4.r.f308615l);
                tVar.f308622a = 4000.0f;
                n4.u uVar = new n4.u(0.0f);
                uVar.b(3000.0f);
                uVar.a(0.05f);
                tVar.f308633s = uVar;
                tVar.f308623b = -10.0f;
                tVar.f308624c = true;
                tVar.d();
                scanGoodsMaskView.f150299u1 = tVar;
            }
        }
    }
}
