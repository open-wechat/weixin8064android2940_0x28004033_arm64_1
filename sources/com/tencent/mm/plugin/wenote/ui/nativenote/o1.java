package com.tencent.mm.plugin.wenote.ui.nativenote;

import android.content.DialogInterface;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes13.dex */
public class o1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f178040d;

    public o1(m1 m1Var) {
        this.f178040d = m1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        m1 m1Var = this.f178040d;
        r3 r3Var = m1Var.f178028d.f178020d.O1;
        if (r3Var != null) {
            r3Var.dismiss();
            m1Var.f178028d.f178020d.O1 = null;
        }
    }
}
