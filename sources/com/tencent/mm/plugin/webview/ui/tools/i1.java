package com.tencent.mm.plugin.webview.ui.tools;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.br3;
import wq4.fq3;
import wq4.kq5;
import wq4.xi6;
import wq4.xq3;

/* loaded from: classes8.dex */
public class i1 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ k1 f174774d;

    public i1(k1 k1Var, SDKOAuthAppDataUI sDKOAuthAppDataUI) {
        this.f174774d = k1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws Exception {
        k1 k1Var = this.f174774d;
        LinkedList linkedList = k1Var.f175529d;
        SDKOAuthAppDataUI sDKOAuthAppDataUI = k1Var.f175533h;
        fq3 fq3Var = (fq3) linkedList.get(sDKOAuthAppDataUI.f173611v.f174026i);
        br3 br3Var = (br3) fq3Var.f399297h.get(((Integer) obj).intValue());
        kq5 kq5Var = k1Var.f175532g;
        xi6 xi6Var = (xi6) kq5Var.f403366d.get(sDKOAuthAppDataUI.f173611v.f174026i);
        xi6Var.f414367d = fq3Var.f399293d;
        xi6Var.f414368e = br3Var.f395874d;
        k1Var.f175530e = new LinkedList();
        Iterator it = k1Var.f175529d.iterator();
        while (it.hasNext()) {
            fq3 fq3Var2 = (fq3) it.next();
            LinkedList linkedList2 = fq3Var2.f399296g;
            Iterator it5 = kq5Var.f403366d.iterator();
            boolean z16 = false;
            int i16 = 0;
            while (it5.hasNext()) {
                xi6 xi6Var2 = (xi6) it5.next();
                Iterator it6 = linkedList2.iterator();
                while (it6.hasNext()) {
                    xq3 xq3Var = (xq3) it6.next();
                    if (xi6Var2.f414367d == xq3Var.f414555d && xi6Var2.f414368e == xq3Var.f414556e) {
                        i16++;
                    }
                }
            }
            if (i16 == linkedList2.size() && i16 > 0) {
                z16 = true;
            }
            if (!z16) {
                k1Var.f175530e.add(fq3Var2);
            }
        }
        k1Var.notifyDataSetChanged();
        sDKOAuthAppDataUI.L6();
    }
}
