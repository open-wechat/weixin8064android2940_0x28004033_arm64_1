package com.tencent.tmsqmsp.oaid2;

import android.content.Context;

/* loaded from: classes11.dex */
public class m0 {
    public static boolean a() {
        if (l0.f202219a) {
            return l0.f202220b;
        }
        throw new RuntimeException("SDK Need Init First!");
    }

    public static void b(Context context) {
        l0.f202220b = p0.f202246f.a(l0.a(context));
        l0.f202219a = true;
    }

    public static String a(Context context) {
        if (l0.f202219a) {
            return p0.f202246f.a(l0.a(context), "OUID");
        }
        throw new RuntimeException("SDK Need Init First!");
    }
}
