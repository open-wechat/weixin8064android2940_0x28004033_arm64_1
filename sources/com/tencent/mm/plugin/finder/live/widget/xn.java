package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.os.Bundle;
import android.widget.CheckBox;
import wq4.a72;
import wq4.mr1;

/* loaded from: classes3.dex */
public final class xn extends y92.t2 {

    /* renamed from: h */
    public final /* synthetic */ ao f113642h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xn(Context context, ao aoVar, String str, aj0.c cVar, com.tencent.mm.plugin.finder.live.plugin.i iVar, yn ynVar) {
        super(str, context, cVar, iVar, ynVar);
        this.f113642h = aoVar;
    }

    @Override // y92.t2
    public void a(Bundle bundle) {
        String string;
        kotlin.jvm.internal.o.g(bundle, "bundle");
        StringBuilder sb6 = new StringBuilder("appendRequestParams city: ");
        ao aoVar = this.f113642h;
        a72 a72Var = aoVar.L;
        sb6.append(a72Var != null ? a72Var.getString(2) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f433188a, sb6.toString(), null);
        CheckBox checkBox = aoVar.R;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("checkBox");
            throw null;
        }
        if (checkBox.isChecked()) {
            mr1 mr1Var = new mr1();
            a72 a72Var2 = aoVar.L;
            if (a72Var2 == null || (string = a72Var2.getString(2)) == null) {
                string = "";
            }
            mr1Var.set(0, string);
            bundle.putByteArray("PARAM_FINDER_LIVE_LINK_MIC_LBS_LOCATION", mr1Var.toByteArray());
        }
    }
}
