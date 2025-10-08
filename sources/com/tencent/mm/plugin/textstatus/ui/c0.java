package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;

/* loaded from: classes10.dex */
public final class c0 extends View {

    /* renamed from: d */
    public final /* synthetic */ e0 f163814d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(e0 e0Var, Context context) {
        super(context);
        this.f163814d = e0Var;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f163814d.dismiss();
    }
}
