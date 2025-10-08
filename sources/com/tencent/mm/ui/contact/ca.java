package com.tencent.mm.ui.contact;

import android.util.Pair;
import android.view.View;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class ca implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f193711d;

    public ca(SelectContactUI selectContactUI) {
        this.f193711d = selectContactUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/SelectContactUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "click warn to retry", null);
        SelectContactUI selectContactUI = this.f193711d;
        selectContactUI.C1 = null;
        selectContactUI.G1 = null;
        selectContactUI.A1 = false;
        selectContactUI.E1 = false;
        selectContactUI.f193632z1 = true;
        selectContactUI.D1 = true;
        selectContactUI.B7();
        selectContactUI.F1 = new ArrayList(com.tencent.mm.ui.chatting.t3.f190173a.f190124a);
        Pair pairI = com.tencent.mm.ui.chatting.t3.i(selectContactUI, "msginfo@fakeuser", true, "msginfo@fakeuser");
        selectContactUI.B1 = pairI;
        if (((Boolean) pairI.second).booleanValue()) {
            selectContactUI.F7();
        } else {
            selectContactUI.U1.alive();
        }
        cp3.a.a().f205216h++;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectContactUI", "click warn to retry, msgId:%s direct:%s", Long.valueOf(((g73.a) selectContactUI.B1.first).f236580a), selectContactUI.B1.second);
        ie0.a.h(this, "com/tencent/mm/ui/contact/SelectContactUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
