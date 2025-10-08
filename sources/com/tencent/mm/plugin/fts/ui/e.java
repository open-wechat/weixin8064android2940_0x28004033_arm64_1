package com.tencent.mm.plugin.fts.ui;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public abstract class e {
    public static int a(String str, float f16) {
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        return ((is4.a.B(context) - is4.a.f(context, R.dimen.f36701i3)) - is4.a.f(context, R.dimen.f36720in)) - (((int) Math.min(d.f129728e.measureText(str), f16)) + 1);
    }
}
