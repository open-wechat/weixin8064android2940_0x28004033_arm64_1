package com.tencent.mm.ui;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class h2 implements Runnable {
    public h2(i2 i2Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        co.a.makeText(context, context.getString(R.string.b93), 0).show();
    }
}
