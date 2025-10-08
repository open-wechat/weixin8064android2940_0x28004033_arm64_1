package com.tencent.mm.booter;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class o2 {

    /* renamed from: a */
    public int f60631a;

    /* renamed from: b */
    public int f60632b = 1;

    /* renamed from: c */
    public int f60633c;

    /* renamed from: d */
    public int f60634d;

    /* renamed from: e */
    public int f60635e;

    public boolean a(String str) {
        String[] strArrSplit = str.split(",");
        if (strArrSplit == null || strArrSplit.length != 5) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ProcessReport", "error format", null);
            return false;
        }
        try {
            this.f60631a = x8.O(strArrSplit[0], 0);
            this.f60632b = x8.O(strArrSplit[1], 0);
            this.f60633c = x8.O(strArrSplit[2], 0);
            this.f60634d = x8.O(strArrSplit[3], 0);
            this.f60635e = x8.O(strArrSplit[4], 0);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ProcessReport", "ParseFrom parse failed", null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ProcessReport", e16, "", new Object[0]);
            return false;
        }
    }

    public String toString() {
        return String.format("%d,%d,%d,%d,%d", Integer.valueOf(this.f60631a), Integer.valueOf(this.f60632b), Integer.valueOf(this.f60633c), Integer.valueOf(this.f60634d), Integer.valueOf(this.f60635e));
    }
}
