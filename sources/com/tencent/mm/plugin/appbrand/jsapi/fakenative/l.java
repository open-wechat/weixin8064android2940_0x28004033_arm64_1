package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x3;
import tw4.e1;

/* loaded from: classes8.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f76201d;

    /* renamed from: e */
    public final /* synthetic */ DialogInterface.OnCancelListener f76202e;

    /* renamed from: f */
    public final /* synthetic */ h f76203f;

    public l(h hVar, Context context, DialogInterface.OnCancelListener onCancelListener) {
        this.f76203f = hVar;
        this.f76201d = context;
        this.f76202e = onCancelListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        h hVar = this.f76203f;
        hVar.getClass();
        x3.h(new m(hVar));
        Context context = this.f76201d;
        if (context != null) {
            hVar.f76176h = e1.P(context, context.getString(R.string.yv), context.getString(R.string.zq), true, true, this.f76202e);
        }
    }
}
