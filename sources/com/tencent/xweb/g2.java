package com.tencent.xweb;

import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class g2 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f204273a;

    public static synchronized boolean a() {
        boolean z16;
        if (f204273a) {
            z16 = true;
        } else {
            eg5.k kVar = XWalkEnvironment.f321767a;
            z16 = false;
        }
        return z16;
    }
}
