package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class xc implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f79002d;

    public xc(yc ycVar, Context context) {
        this.f79002d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f79002d;
        com.tencent.mm.ui.widget.snackbar.j.b(context.getString(R.string.cbq), null, (Activity) context, null, null);
    }
}
