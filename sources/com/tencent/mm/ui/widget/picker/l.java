package com.tencent.mm.ui.widget.picker;

import android.content.DialogInterface;

/* loaded from: classes14.dex */
public class l implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ o f198883d;

    public l(o oVar) {
        this.f198883d = oVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        o oVar = this.f198883d;
        n nVar = oVar.f198901o;
        if (nVar != null) {
            nVar.onResult(false, 0, 0, 0);
        }
        oVar.b();
    }
}
