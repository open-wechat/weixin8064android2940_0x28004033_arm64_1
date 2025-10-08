package com.tencent.mm.ui.widget.dialog;

import android.util.Pair;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final /* synthetic */ class MMFilterDialog$$d implements t2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMFilterDialog f198313a;

    public /* synthetic */ MMFilterDialog$$d(MMFilterDialog mMFilterDialog) {
        this.f198313a = mMFilterDialog;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t2
    public final void a(m2 m2Var) {
        MMFilterDialog mMFilterDialog = this.f198313a;
        int iIndexOf = ((ArrayList) mMFilterDialog.f198307q).indexOf(m2Var);
        if (iIndexOf >= 0) {
            mMFilterDialog.f198303m.notifyItemChanged(iIndexOf, new Pair(q2.UpdateTitle, m2Var.f198516b));
        }
    }
}
