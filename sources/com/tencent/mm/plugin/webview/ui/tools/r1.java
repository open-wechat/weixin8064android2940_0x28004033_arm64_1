package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import tq4.rf;

/* loaded from: classes9.dex */
public class r1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SDKOAuthGetA8KeyUI f176642d;

    public r1(SDKOAuthGetA8KeyUI sDKOAuthGetA8KeyUI) {
        this.f176642d = sDKOAuthGetA8KeyUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/SDKOAuthGetA8KeyUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SDKOAuthGetA8KeyUI.f173635o;
        SDKOAuthGetA8KeyUI sDKOAuthGetA8KeyUI = this.f176642d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = sDKOAuthGetA8KeyUI.f173641m;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        sDKOAuthGetA8KeyUI.f173641m = tw4.e1.P(sDKOAuthGetA8KeyUI, null, sDKOAuthGetA8KeyUI.getString(R.string.zq), true, true, new t1(sDKOAuthGetA8KeyUI));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDKOAuthGetA8KeyUI", "dealWithConfirm, start get a8 key, url = " + sDKOAuthGetA8KeyUI.f173636e, null);
        sDKOAuthGetA8KeyUI.f173640i = rf.a();
        rg0.j1.d().g((com.tencent.mm.modelbase.n1) ((p20.u) ((q20.j) bv4.n0.c(q20.j.class))).da(sDKOAuthGetA8KeyUI.f173636e, nt0.w1.s(), 106, 0, sDKOAuthGetA8KeyUI.f173640i, new byte[0]));
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/SDKOAuthGetA8KeyUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
