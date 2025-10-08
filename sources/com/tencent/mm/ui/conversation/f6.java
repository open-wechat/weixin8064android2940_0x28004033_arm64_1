package com.tencent.mm.ui.conversation;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class f6 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q5 f194793d;

    public f6(q5 q5Var) {
        this.f194793d = q5Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        rg0.j1.e().j(new d6(this));
        q5 q5Var = this.f194793d;
        q5Var.f195127e.dismiss();
        tw4.e1.o(q5Var.f195134o, R.string.bn7, R.string.yv, false, new e6(this));
    }
}
