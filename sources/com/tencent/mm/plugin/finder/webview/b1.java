package com.tencent.mm.plugin.finder.webview;

import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.bottomsheet.ViewTitleWithAnimation;
import java.util.ArrayList;
import tw4.g4;
import tw4.o4;
import vj.w6;
import w80.g2;

/* loaded from: classes6.dex */
public class b1 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ n1 f128651d;

    public b1(n1 n1Var) {
        this.f128651d = n1Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        boolean zDa;
        n1 n1Var = this.f128651d;
        n1Var.getClass();
        try {
            zDa = n1Var.f().getInvoke().da();
        } catch (Exception e16) {
            m2.e("MicroMsg.WebViewLongClickHelper", "get has setuin failed : %s", e16.getMessage());
            zDa = false;
        }
        boolean z16 = (n1Var.f().getPerm().b().f181712d & 16384) > 0;
        boolean z17 = (n1Var.f().getPerm().b().f181712d & 32768) > 0;
        m2.j("MicroMsg.WebViewLongClickHelper", "installMenuItems hasSetAcc = %b, canShareImage = %b, canFavImage = %b", Boolean.valueOf(zDa), Boolean.valueOf(z16), Boolean.valueOf(z17));
        ArrayList arrayList = new ArrayList();
        if (zDa && z16) {
            arrayList.add(new i1(1, n1Var.f().getContext().getString(R.string.hr_)));
        }
        arrayList.add(new i1(2, n1Var.c().getString(R.string.i8c)));
        if (zDa && z17) {
            arrayList.add(new i1(3, n1Var.c().getString(R.string.hjg)));
        }
        if (!((w6) rg0.j1.s(w6.class)).isTeenMode()) {
            arrayList.add(new i1(5, n1Var.c().getString(R.string.hku)));
            Bundle bundle = new Bundle();
            try {
                bundle.putString("web_search_data_ui_image_path", n1Var.f128699b);
                bundle.putString("web_search_data_ui_image_path_origin_url", n1Var.f128706i);
                n1Var.f().getInvoke().Qe(54, bundle, ((com.tencent.mm.plugin.webview.core.q0) n1Var.f().getWebViewController()).V());
            } catch (RemoteException e17) {
                m2.s("MicroMsg.WebViewLongClickHelper", "processImgSosoLogic exp:%s", e17.getLocalizedMessage());
            }
        }
        ArrayList arrayList2 = n1Var.f128698a;
        boolean zL0 = x8.L0(arrayList2);
        g2 g2Var = n1Var.f128704g;
        if (!zL0) {
            arrayList.add(new i1(4, ((ScanCodeSheetItemLogic) g2Var).m(arrayList2)));
        }
        n1Var.f128703f.o(null);
        g4Var.clear();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            i1 i1Var = (i1) arrayList.get(i16);
            int i17 = i1Var.f128675a;
            if (i17 == 4) {
                View viewC = ((ScanCodeSheetItemLogic) g2Var).c(new f1(n1Var), arrayList2, null, 7);
                n1Var.f128703f.o(viewC);
                if (viewC instanceof ViewTitleWithAnimation) {
                    if (arrayList.size() > 1) {
                        ((ViewTitleWithAnimation) viewC).setTopPaddingVisibility(0);
                    } else {
                        ((ViewTitleWithAnimation) viewC).setTopPaddingVisibility(8);
                    }
                }
            } else {
                g4Var.f(i17, i1Var.f128676b);
            }
        }
    }
}
