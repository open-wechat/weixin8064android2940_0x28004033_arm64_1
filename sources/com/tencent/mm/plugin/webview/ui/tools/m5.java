package com.tencent.mm.plugin.webview.ui.tools;

import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.ui.widget.bottomsheet.ViewTitleWithAnimation;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class m5 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ z4 f175626d;

    public m5(z4 z4Var) {
        this.f175626d = z4Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        boolean zDa;
        z4 z4Var = this.f175626d;
        boolean zP = z4Var.p();
        try {
            zDa = z4Var.f177527o.getController().A.da();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewLongClickHelper", "get has setuin failed : %s", e16.getMessage());
            zDa = false;
        }
        boolean z16 = (z4Var.f177527o.getController().Q.b().f181712d & 16384) > 0;
        boolean z17 = (z4Var.f177527o.getController().Q.b().f181712d & 32768) > 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLongClickHelper", "installMenuItems hasSetAcc = %b, canShareImage = %b, canFavImage = %b", Boolean.valueOf(zDa), Boolean.valueOf(z16), Boolean.valueOf(z17));
        ArrayList arrayList = new ArrayList();
        if (!zP) {
            if (zDa && z16) {
                arrayList.add(new v5(1, z4Var.l().getString(R.string.hr_)));
            }
            arrayList.add(new v5(2, z4Var.l().getString(R.string.i8c)));
            if (zDa && z17) {
                arrayList.add(new v5(3, z4Var.l().getString(R.string.hjg)));
            }
            if (!((vj.w6) rg0.j1.s(vj.w6.class)).isTeenMode()) {
                if (((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).ma(7, 8)) {
                    arrayList.add(new v5(6, ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).ga(7, 8)));
                    ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).sa(7, 8, tb0.o0.f362981d);
                } else {
                    arrayList.add(new v5(5, z4Var.l().getString(R.string.hku)));
                }
                Bundle bundle = new Bundle();
                try {
                    bundle.putString("web_search_data_ui_image_path", z4Var.f177514b);
                    bundle.putString("web_search_data_ui_image_path_origin_url", z4Var.f177521i);
                    z4Var.f177527o.getController().A.Qe(54, bundle, z4Var.f177527o.getController().V());
                } catch (RemoteException e17) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WebViewLongClickHelper", "processImgSosoLogic exp:%s", e17.getLocalizedMessage());
                }
            }
        }
        ArrayList arrayList2 = z4Var.f177513a;
        boolean zL0 = com.tencent.mm.sdk.platformtools.x8.L0(arrayList2);
        w80.g2 g2Var = z4Var.f177519g;
        if (!zL0) {
            arrayList.add(new v5(4, ((ScanCodeSheetItemLogic) g2Var).m(arrayList2)));
        }
        z4Var.f177518f.o(null);
        g4Var.clear();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            v5 v5Var = (v5) arrayList.get(i16);
            int i17 = v5Var.f176770a;
            if (i17 == 4) {
                View viewC = ((ScanCodeSheetItemLogic) g2Var).c(new q5(z4Var), arrayList2, null, 7);
                z4Var.f177518f.o(viewC);
                if (viewC instanceof ViewTitleWithAnimation) {
                    if (arrayList.size() > 1) {
                        ((ViewTitleWithAnimation) viewC).setTopPaddingVisibility(0);
                    } else {
                        ((ViewTitleWithAnimation) viewC).setTopPaddingVisibility(8);
                    }
                }
            } else {
                g4Var.f(i17, v5Var.f176771b);
            }
        }
    }
}
