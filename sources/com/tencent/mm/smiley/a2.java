package com.tencent.mm.smiley;

import java.util.List;

/* loaded from: classes10.dex */
public final class a2 implements z0 {

    /* renamed from: a */
    public final f1 f182730a;

    /* renamed from: b */
    public final boolean f182731b;

    /* renamed from: c */
    public final int[] f182732c;

    public a2(List codePointList, f1 picItem, boolean z16) {
        kotlin.jvm.internal.o.g(codePointList, "codePointList");
        kotlin.jvm.internal.o.g(picItem, "picItem");
        this.f182730a = picItem;
        this.f182731b = z16;
        this.f182732c = new int[codePointList.size()];
        int i16 = 0;
        for (Object obj : codePointList) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            this.f182732c[i16] = ((Number) obj).intValue();
            i16 = i17;
        }
    }

    @Override // com.tencent.mm.smiley.z0
    public int[] a() {
        return this.f182732c;
    }
}
