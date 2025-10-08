package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public abstract class c5 {
    public static boolean a(Context context) {
        if (!com.tencent.mm.sdk.platformtools.f3.a("network_doctor_shown")) {
            return false;
        }
        tw4.e1.n(context, R.string.h7u, R.string.f46545yv, new b5(context), null);
        return true;
    }
}
