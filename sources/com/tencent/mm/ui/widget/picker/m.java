package com.tencent.mm.ui.widget.picker;

import android.content.DialogInterface;

/* loaded from: classes14.dex */
public class m implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ o f198888d;

    public m(o oVar) {
        this.f198888d = oVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        o oVar = this.f198888d;
        oVar.f198893d = null;
        n nVar = oVar.f198901o;
        if (nVar != null) {
            nVar.onResult(false, 0, 0, 0);
        }
    }
}
