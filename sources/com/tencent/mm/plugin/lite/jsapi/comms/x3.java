package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class x3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f135201d;

    public x3(b4 b4Var, Context context) {
        this.f135201d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f135201d;
        co.a.makeText(context, context.getString(R.string.fds, 3, -1), 0).show();
    }
}
