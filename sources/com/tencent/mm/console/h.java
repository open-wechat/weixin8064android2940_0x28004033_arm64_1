package com.tencent.mm.console;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f61725d;

    public h(j jVar) {
        this.f61725d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f61725d.f61728d.f61732f;
        tw4.e1.T(context, context.getString(R.string.blg), 1);
    }
}
