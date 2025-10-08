package com.tencent.mm.console;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f61734d;

    public l(n nVar) {
        this.f61734d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f61734d.f61741d.f61747g;
        tw4.e1.T(context, context.getString(R.string.blg), 1);
    }
}
