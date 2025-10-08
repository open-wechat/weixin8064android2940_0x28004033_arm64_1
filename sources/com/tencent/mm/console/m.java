package com.tencent.mm.console;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f61740d;

    public m(n nVar) {
        this.f61740d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f61740d.f61741d.f61747g;
        tw4.e1.T(context, context.getString(R.string.blf), 1);
    }
}
