package m04;

import android.view.View;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public final class o0 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ l1 f301799d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f301800e;

    /* renamed from: f */
    public final /* synthetic */ View f301801f;

    public o0(l1 l1Var, ArrayList arrayList, View view) {
        this.f301799d = l1Var;
        this.f301800e = arrayList;
        this.f301801f = view;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        SnsMethodCalculate.markStartTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt$addImageScanQRCode$1");
        g4Var.clear();
        l1 l1Var = this.f301799d;
        w80.g2 g2VarE = l1Var.e();
        ArrayList arrayList = this.f301800e;
        ((ScanCodeSheetItemLogic) g2VarE).e(arrayList, r0.b(l1Var, this.f301801f, arrayList), l1Var.d(), g4Var, 6);
        SnsMethodCalculate.markEndTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.sheet.ImageQRScanKt$addImageScanQRCode$1");
    }
}
