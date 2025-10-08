package com.tencent.mm.plugin.sport.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;

/* loaded from: classes14.dex */
public final class x {

    /* renamed from: a */
    public long f161930a;

    /* renamed from: b */
    public long f161931b;

    /* renamed from: c */
    public long f161932c;

    /* renamed from: d */
    public long f161933d;

    /* renamed from: e */
    public long f161934e;

    /* renamed from: f */
    public long f161935f;

    /* renamed from: g */
    public long f161936g;

    public final void a(String detailInfoStr) {
        kotlin.jvm.internal.o.g(detailInfoStr, "detailInfoStr");
        String[] strArr = (String[]) new wk5.t(",").e(detailInfoStr, 0).toArray(new String[0]);
        try {
            if (!(!(strArr.length == 0)) || strArr.length < 7) {
                m2.j("MicroMsg.Sport.SportKvStorage", "invalid sport detail str %s", detailInfoStr);
            } else {
                this.f161930a = x8.U(strArr[0], 0L);
                this.f161931b = x8.U(strArr[1], 0L);
                this.f161932c = x8.U(strArr[2], 0L);
                this.f161933d = x8.U(strArr[3], 0L);
                this.f161934e = x8.U(strArr[4], 0L);
                this.f161935f = x8.U(strArr[5], 0L);
                this.f161936g = x8.U(strArr[6], 0L);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.Sport.SportKvStorage", e16, "fromStr:" + detailInfoStr + ' ', new Object[0]);
        }
    }

    public String toString() {
        String str = String.format("%d,%d,%d,%d,%d,%d,%d", Arrays.copyOf(new Object[]{Long.valueOf(this.f161930a), Long.valueOf(this.f161931b), Long.valueOf(this.f161932c), Long.valueOf(this.f161933d), Long.valueOf(this.f161934e), Long.valueOf(this.f161935f), Long.valueOf(this.f161936g)}, 7));
        kotlin.jvm.internal.o.f(str, "format(...)");
        return str;
    }
}
