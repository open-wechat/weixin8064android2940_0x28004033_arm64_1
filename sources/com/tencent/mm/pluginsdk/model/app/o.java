package com.tencent.mm.pluginsdk.model.app;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f178756d;

    public o(Context context) {
        this.f178756d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f178756d;
        tw4.e1.S(context, context.getString(R.string.b5z));
    }
}
