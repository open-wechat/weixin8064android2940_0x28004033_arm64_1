package com.tencent.mm.ui.contact;

import android.content.DialogInterface;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes7.dex */
public class s6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f194229d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OnlyChatContactMgrUI f194230e;

    public s6(OnlyChatContactMgrUI onlyChatContactMgrUI, List list) {
        this.f194230e = onlyChatContactMgrUI;
        this.f194229d = list;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        OnlyChatContactMgrUI onlyChatContactMgrUI = this.f194230e;
        int i17 = onlyChatContactMgrUI.f193586q;
        dv0.j0 j0Var = new dv0.j0(this.f194229d, 8388608, 2, i17);
        rg0.j1.n().f345592b.g(j0Var);
        onlyChatContactMgrUI.f193590u.f52678e = r1.size();
        onlyChatContactMgrUI.f193590u.f52681h = onlyChatContactMgrUI.f193578f.t();
        onlyChatContactMgrUI.f193590u.f52686m = System.currentTimeMillis() - onlyChatContactMgrUI.f193590u.f52686m;
        onlyChatContactMgrUI.f193585p = tw4.e1.P(onlyChatContactMgrUI.getContext(), onlyChatContactMgrUI.getString(R.string.f46545yv), onlyChatContactMgrUI.getString(R.string.f45855ed), true, true, new r6(this, j0Var));
    }
}
