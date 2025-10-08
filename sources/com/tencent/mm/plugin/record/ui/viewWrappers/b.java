package com.tencent.mm.plugin.record.ui.viewWrappers;

import com.tencent.mm.ui.widget.dialog.i1;
import w80.e2;

/* loaded from: classes7.dex */
public class b implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f146286a;

    public b(m mVar) {
        this.f146286a = mVar;
    }

    @Override // w80.e2
    public void a() {
        m mVar = this.f146286a;
        i1 i1Var = mVar.f146320c;
        if (i1Var == null || !i1Var.i()) {
            return;
        }
        ((i) mVar.f146327j).onLongClick(null);
    }
}
