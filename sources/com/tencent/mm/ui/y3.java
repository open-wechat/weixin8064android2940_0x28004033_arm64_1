package com.tencent.mm.ui;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class y3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f199206d;

    /* renamed from: e */
    public final /* synthetic */ Intent f199207e;

    public y3(Context context, Intent intent) {
        this.f199206d = context;
        this.f199207e = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
            Context context = this.f199206d;
            Intent intent = this.f199207e;
            String string = context.getString(R.string.c1n);
            ((cs.c) i0Var).getClass();
            com.tencent.mm.pluginsdk.model.app.w.u(context, intent, string, null, null);
        } catch (Throwable unused) {
        }
    }
}
