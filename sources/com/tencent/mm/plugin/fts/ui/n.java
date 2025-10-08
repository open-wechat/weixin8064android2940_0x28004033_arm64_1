package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FTSAddFriendUI f129810d;

    public n(FTSAddFriendUI fTSAddFriendUI) {
        this.f129810d = fTSAddFriendUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/FTSAddFriendUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FTSAddFriendUI.Y;
        FTSAddFriendUI fTSAddFriendUI = this.f129810d;
        String str = fTSAddFriendUI.f129597n;
        if (str != null && !x8.K0(str.trim()) && System.currentTimeMillis() - fTSAddFriendUI.X > 1000) {
            fTSAddFriendUI.X = System.currentTimeMillis();
            if (com.tencent.mm.plugin.websearch.o1.g(0)) {
                if (!x8.K0(fTSAddFriendUI.f129597n)) {
                    fTSAddFriendUI.f129554J = true;
                    mh4.e3.c(fTSAddFriendUI.f129597n, 2, 2, 16);
                }
                String strF = mh4.l2.f(16);
                ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).sa(fTSAddFriendUI.getContext(), 16, str, strF, true, null, false, Integer.MAX_VALUE, "", 0);
                ql3.f.INSTANCE.c(12041, 16, Integer.valueOf(com.tencent.mm.plugin.websearch.o1.a(0)));
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FTS.FTSAddFriendUI", "fts h5 template not avail", null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
