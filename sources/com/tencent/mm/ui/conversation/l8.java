package com.tencent.mm.ui.conversation;

import com.tencent.mm.R;
import java.util.LinkedList;
import wq4.aa4;
import wq4.z94;

/* loaded from: classes7.dex */
public class l8 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n8 f194948d;

    public l8(n8 n8Var) {
        this.f194948d = n8Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        g4Var.a(1, R.string.alj);
        n8 n8Var = this.f194948d;
        String strT = n8Var.f195004f.f194465u.t("PaySubscribeEntryUrl", "");
        if (n8Var.f195003e == 1 && !com.tencent.mm.sdk.platformtools.x8.K0(strT)) {
            n8Var.getClass();
            g4Var.u(2, n8Var.f195004f.getString(R.string.f46715aj2), n8Var.f195004f.f194465u.i("NeedShowPayRedDot", true), false);
        }
        aa4 aa4VarK6 = NewBizConversationUI.K6(n8Var.f195004f);
        if (aa4VarK6 != null) {
            LinkedList linkedList = aa4VarK6.f394566d;
            if (!com.tencent.mm.sdk.platformtools.x8.L0(linkedList)) {
                for (int i16 = 0; i16 < linkedList.size(); i16++) {
                    z94 z94Var = (z94) linkedList.get(i16);
                    if (z94Var != null && z94Var.f415856f == 3 && !com.tencent.mm.sdk.platformtools.x8.K0(z94Var.f415855e) && !com.tencent.mm.sdk.platformtools.x8.K0(z94Var.f415854d)) {
                        g4Var.f(i16 + 100, z94Var.f415855e);
                    }
                }
            }
        }
        if (NewBizConversationUI.L6(n8Var.f195004f)) {
            g4Var.u(3, n8Var.f195004f.getString(R.string.f46527ye), false, false);
        }
    }
}
