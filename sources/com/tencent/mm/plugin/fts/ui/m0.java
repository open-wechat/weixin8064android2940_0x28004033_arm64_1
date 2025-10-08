package com.tencent.mm.plugin.fts.ui;

import android.content.Intent;
import android.widget.Toast;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import vj.s6;
import wq4.sj5;
import wq4.uj5;

/* loaded from: classes9.dex */
public class m0 extends o0 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FTSBaseMainUI f129806e;

    public m0(FTSBaseMainUI fTSBaseMainUI) {
        this.f129806e = fTSBaseMainUI;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        au0.g gVar = (au0.g) obj;
        int i16 = gVar.f9197b;
        p53.q1 q1Var = (p53.q1) gVar.f9200e;
        FTSBaseMainUI fTSBaseMainUI = this.f129806e;
        int i17 = gVar.f9198c;
        if (i16 == 4 && i17 == -4) {
            int i18 = FTSBaseMainUI.I1;
            fTSBaseMainUI.getClass();
            x3.h(new e0(fTSBaseMainUI));
            tw4.e1.o(fTSBaseMainUI, R.string.icr, 0, true, null);
            return;
        }
        int i19 = FTSBaseMainUI.I1;
        fTSBaseMainUI.getClass();
        x3.h(new e0(fTSBaseMainUI));
        if (i16 != 0 || i17 != 0) {
            if (i17 == -24) {
                tl.a aVarB = tl.a.b(gVar.f9199d);
                if (aVarB != null) {
                    tw4.e1.F(fTSBaseMainUI, aVarB.f365352b, aVarB.f365354d, true, null);
                }
            } else if (i17 == -4) {
                Toast.makeText(fTSBaseMainUI, fTSBaseMainUI.getString(R.string.icn), 0).show();
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FTS.FTSMainUI", String.format("Search contact failed: %d, %d.", Integer.valueOf(i16), Integer.valueOf(i17)), null);
            return;
        }
        uj5 uj5VarK = q1Var.K();
        if (uj5VarK.D > 0) {
            LinkedList linkedList = uj5VarK.E;
            if (linkedList.isEmpty()) {
                tw4.e1.o(fTSBaseMainUI, R.string.icr, 0, true, null);
                return;
            }
            Intent intent = new Intent();
            ((nt0.h0) ((s6) bv4.n0.c(s6.class))).aa(intent, (sj5) linkedList.getFirst(), fTSBaseMainUI.F1);
            oq4.l.j(fTSBaseMainUI, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            return;
        }
        String strG = yy0.j1.g(uj5VarK.f411670d);
        boolean z16 = x8.f182599a;
        if (strG == null) {
            strG = "";
        }
        if (strG.length() > 0) {
            int i26 = uj5VarK.K;
            if (2 == i26) {
                fTSBaseMainUI.F1 = 15;
            } else if (1 == i26) {
                fTSBaseMainUI.F1 = 1;
            }
            Intent intent2 = new Intent();
            ((nt0.h0) ((s6) bv4.n0.c(s6.class))).da(intent2, uj5VarK, fTSBaseMainUI.F1);
            if (fTSBaseMainUI.F1 == 15) {
                intent2.putExtra("Contact_Search_Mobile", this.f129821d.trim());
            }
            intent2.putExtra("Contact_Scene", fTSBaseMainUI.F1);
            intent2.putExtra("add_more_friend_search_scene", 2);
            oq4.l.j(fTSBaseMainUI, Scopes.PROFILE, ".ui.ContactInfoUI", intent2, null);
        }
    }
}
