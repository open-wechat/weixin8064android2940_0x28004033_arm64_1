package pw3;

import android.view.View;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.bottomsheet.ViewTitleWithAnimation;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public class q implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f331544d;

    public q(a0 a0Var) {
        this.f331544d = a0Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        SnsMethodCalculate.markStartTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$1");
        try {
            a0 a0Var = this.f331544d;
            a0Var.getClass();
            SnsMethodCalculate.markStartTimeMs("createQRCodeMenuItem", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            View viewB = ((ScanCodeSheetItemLogic) a0Var.f331363c).b(new s(a0Var), a0Var.f331364d, a0Var.f331366f, 9);
            SnsMethodCalculate.markEndTimeMs("createQRCodeMenuItem", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            if (viewB instanceof ViewTitleWithAnimation) {
                ((ViewTitleWithAnimation) viewB).setTopPaddingVisibility(8);
            }
            a0.a(this.f331544d).o(viewB);
            View view = new View(a0.b(this.f331544d));
            view.setMinimumHeight(is4.a.b(a0.b(this.f331544d), 2));
            a0.a(this.f331544d).r(view, true);
        } catch (Exception e16) {
            m2.e("SnsAdQRHelper", "onCreateMMMenu exp=" + e16.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper$1");
    }
}
