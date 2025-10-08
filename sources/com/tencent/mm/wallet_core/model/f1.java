package com.tencent.mm.wallet_core.model;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public abstract class f1 {

    /* renamed from: a */
    public static String f200536a = "";

    /* renamed from: b */
    public static long f200537b = 0;

    /* renamed from: c */
    public static String f200538c = "";

    public static String a() {
        if (x8.K0(f200536a) || vs4.c.a()) {
            Object[] objArr = new Object[3];
            objArr[0] = f200538c;
            objArr[1] = Boolean.valueOf(x8.H1(f200537b) > 300);
            objArr[2] = Long.valueOf(f200537b);
            m2.j("MicroMsg.TimeStampHelper", "getTimeStamp is null from %s isOverdue %s update_time: %s", objArr);
        }
        return f200536a;
    }

    public static void b(String str) {
        f200536a = str;
        f200537b = System.currentTimeMillis() / 1000;
        boolean z16 = x8.f182599a;
        f200538c = c4.b(true);
    }
}
