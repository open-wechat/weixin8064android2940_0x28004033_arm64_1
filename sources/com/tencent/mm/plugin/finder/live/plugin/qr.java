package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.widget.CheckBox;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class qr extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ks f108009a;

    public qr(ks ksVar) {
        this.f108009a = ksVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((yc2.p0) mVarC).Qb(22, null);
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            CheckBox checkBoxH = this.f108009a.h();
            int i16 = 0;
            if (checkBoxH != null && checkBoxH.isChecked()) {
                i16 = 1;
            }
            p0Var.Jd(1, 3, ph5.b1.d(new oh5.l("status", String.valueOf(i16))));
        }
    }
}
