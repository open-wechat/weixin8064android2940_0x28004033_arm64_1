package com.tencent.mm.console;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f61727d;

    public i(j jVar) {
        this.f61727d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f61727d.f61728d.f61732f;
        tw4.e1.T(context, context.getString(R.string.blf), 1);
    }
}
