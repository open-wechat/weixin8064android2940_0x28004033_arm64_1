package com.tencent.mm.plugin.scanner.model;

import java.util.HashMap;

/* loaded from: classes13.dex */
public final class j2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f149633d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f149634e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f149635f;

    public j2(int i16, String str, boolean z16) {
        this.f149633d = i16;
        this.f149634e = str;
        this.f149635f = z16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        l2 l2Var = l2.f149650a;
        String str = this.f149634e;
        if ((str == null || str.length() == 0) == true) {
            return;
        }
        HashMap map = l2.f149654e;
        int i16 = this.f149633d;
        String str2 = (String) map.get(Integer.valueOf(i16));
        String str3 = (String) l2.f149653d.get(Integer.valueOf(i16));
        if ((str2 == null || str2.length() == 0) == true) {
            return;
        }
        if (str3 == null || str3.length() == 0) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18731, str2, str3, Integer.valueOf(this.f149635f ? 1 : 0), str);
    }
}
