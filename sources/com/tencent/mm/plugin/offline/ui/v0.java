package com.tencent.mm.plugin.offline.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.wallet_core.ui.n8;

/* loaded from: classes10.dex */
public class v0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f143936d;

    public v0(a1 a1Var) {
        this.f143936d = a1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        a1 a1Var = this.f143936d;
        n8 n8Var = a1Var.f143783c;
        if (n8Var != null) {
            n8Var.dismiss();
            a1Var.f143783c = null;
        }
    }
}
