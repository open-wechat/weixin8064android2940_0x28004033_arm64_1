package com.tencent.mm.ui.tools;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class ua implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ va f197451d;

    public ua(va vaVar) {
        this.f197451d = vaVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f197451d.f197469b;
        tw4.u7.i(context, context.getString(R.string.nan), R.raw.icons_filled_done);
    }
}
