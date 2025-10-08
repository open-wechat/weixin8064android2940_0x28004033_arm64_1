package com.tencent.mm.plugin.location.ui.impl;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class l2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f136169d;

    public l2(m2 m2Var, Context context) {
        this.f136169d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f136169d;
        co.a.makeText(context, context.getString(R.string.jua), 0).show();
    }
}
