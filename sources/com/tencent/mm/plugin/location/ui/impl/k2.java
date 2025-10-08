package com.tencent.mm.plugin.location.ui.impl;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class k2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f136163d;

    public k2(m2 m2Var, Context context) {
        this.f136163d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f136163d;
        co.a.makeText(context, context.getString(R.string.ju9), 0).show();
    }
}
