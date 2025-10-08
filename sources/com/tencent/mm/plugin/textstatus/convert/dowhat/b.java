package com.tencent.mm.plugin.textstatus.convert.dowhat;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes3.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f163319d;

    /* renamed from: e */
    public final /* synthetic */ Context f163320e;

    public b(i iVar, Context context) {
        this.f163319d = iVar;
        this.f163320e = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f163320e;
        kotlin.jvm.internal.o.f(context, "$context");
        i iVar = this.f163319d;
        iVar.getClass();
        Object systemService = context.getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(iVar.f163334i, 0);
    }
}
