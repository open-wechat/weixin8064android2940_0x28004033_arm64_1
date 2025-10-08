package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import org.json.JSONException;
import pp2.qa;

/* loaded from: classes3.dex */
public final class t7 implements com.tencent.mm.ui.widget.dialog.y0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w7 f110963d;

    public t7(w7 w7Var) {
        this.f110963d = w7Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() throws JSONException {
        ((yc2.h0) ((qa) bv4.n0.c(qa.class))).Ra(4);
        View view = this.f110963d.f111038u;
        if (view == null) {
            return;
        }
        view.setEnabled(true);
    }
}
