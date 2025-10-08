package com.tencent.mm.plugin.webview.luggage;

import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import java.util.ArrayList;
import tw4.g4;
import tw4.o4;

/* loaded from: classes6.dex */
public class n3 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w3 f172550d;

    public n3(w3 w3Var) {
        this.f172550d = w3Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        w3 w3Var = this.f172550d;
        w3Var.getClass();
        boolean zB = com.tencent.mm.plugin.webview.luggage.util.g.b();
        e0 e0Var = w3Var.f172637j;
        boolean z16 = (e0Var.f172144J.e(e0Var.u()).f181712d & 16384) > 0;
        e0 e0Var2 = w3Var.f172637j;
        boolean z17 = (e0Var2.f172144J.e(e0Var2.u()).f181712d & 32768) > 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageWebViewLongClickHelper", "installMenuItems hasSetAcc = %b, canShareImage = %b, canFavImage = %b", Boolean.valueOf(zB), Boolean.valueOf(z16), Boolean.valueOf(z17));
        ArrayList arrayList = new ArrayList();
        if (zB && z16) {
            arrayList.add(new r3(1, w3Var.f172637j.f443406d.getString(R.string.hr_)));
        }
        arrayList.add(new r3(2, w3Var.f172637j.f443406d.getString(R.string.i8c)));
        if (zB && z17) {
            arrayList.add(new r3(3, w3Var.f172637j.f443406d.getString(R.string.hjg)));
        }
        String str = w3Var.f172628a;
        w80.g2 g2Var = w3Var.f172636i;
        if (str != null) {
            arrayList.add(new r3(4, ((ScanCodeSheetItemLogic) g2Var).l(w3Var.f172630c, str)));
        }
        w3Var.f172635h.o(null);
        g4Var.clear();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            r3 r3Var = (r3) arrayList.get(i16);
            int i17 = r3Var.f172582a;
            if (i17 == 4) {
                w3Var.f172635h.o(((ScanCodeSheetItemLogic) g2Var).b(new b3(w3Var), w3Var.f172630c, w3Var.f172628a, 7));
            } else {
                g4Var.f(i17, r3Var.f172583b);
            }
        }
    }
}
