package fo3;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.app.p7;
import com.tencent.mm.plugin.scanner.model.l2;
import com.tencent.mm.plugin.scanner.ui.BaseScanUI;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeMaskView;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanCodeMaskView f232419d;

    public j(ScanCodeMaskView scanCodeMaskView) {
        this.f232419d = scanCodeMaskView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11264, 3);
        int i16 = ScanCodeMaskView.f150347l1;
        ScanCodeMaskView scanCodeMaskView = this.f232419d;
        com.tencent.mm.plugin.scanner.model.y scanUIModel = scanCodeMaskView.getScanUIModel();
        if (scanUIModel != null) {
            BaseScanUI baseScanUI = (BaseScanUI) scanUIModel;
            l2.z(baseScanUI.C, 11, baseScanUI.f149852x0);
        }
        boolean z16 = true;
        if (v55.c1.f378898a.i(v55.y.RepairerConfig_Global_ColorfulQRCode_Int, 0) != 1 && !(!kotlin.jvm.internal.o.b(rg0.j1.u().d().m(y2.USERINFO_QRCODE_OLD_STYLE_INT, -100), -100))) {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_colorful_qrcode_new_enable, 0) != 1) {
                z16 = false;
            }
        }
        if (z16) {
            Context context = scanCodeMaskView.getContext();
            Intent intent = new Intent();
            intent.setClassName(scanCodeMaskView.getContext(), "com.tencent.mm.plugin.setting.ui.setting.ColorfulSelfQRCodeUI");
            intent.addFlags(67108864);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView$initView$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView$initView$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            qo4.r1 r1VarA = com.tencent.mm.plugin.scanner.h1.a();
            Context context2 = scanCodeMaskView.getContext();
            ((p7) r1VarA).getClass();
            oq4.l.j(context2, "setting", ".ui.setting.SelfQRCodeUI", new Intent(), null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
