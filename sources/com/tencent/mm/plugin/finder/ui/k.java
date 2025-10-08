package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.sw0;

/* loaded from: classes2.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderActivityDescUI f121736d;

    public k(FinderActivityDescUI finderActivityDescUI) {
        this.f121736d = finderActivityDescUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String username;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderActivityDescUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderActivityDescUI finderActivityDescUI = this.f121736d;
        sw0 sw0Var = finderActivityDescUI.I;
        finderActivityDescUI.getClass();
        if (sw0Var != null) {
            FinderJumpInfo finderJumpInfo = (FinderJumpInfo) sw0Var.getCustom(15);
            if (finderJumpInfo != null) {
                finderActivityDescUI.W6(sw0Var, finderJumpInfo);
            } else {
                finderJumpInfo = null;
            }
            if (finderJumpInfo == null) {
                StringBuilder sb6 = new StringBuilder();
                FinderContact finderContact = (FinderContact) sw0Var.getCustom(1);
                if (finderContact == null || (username = finderContact.getUsername()) == null) {
                    username = "";
                }
                sb6.append(username);
                sb6.append(':');
                sb6.append(com.tencent.mm.sdk.platformtools.x8.r0());
                String string = sb6.toString();
                com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                AppCompatActivity context = finderActivityDescUI.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                String string2 = sw0Var.getString(9);
                String str = string2 == null ? "" : string2;
                String string3 = sw0Var.getString(10);
                j0Var.rh(context, str, string3 == null ? "" : string3, com.tencent.mm.plugin.appbrand.jsapi.profile.l.CTRL_INDEX, string);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderActivityDescUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
