package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class n3 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ FinderCreateContactUI f121844a;

    public n3(FinderCreateContactUI finderCreateContactUI) {
        this.f121844a = finderCreateContactUI;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            FinderCreateContactUI.T6(this.f121844a, 0);
        }
    }
}
