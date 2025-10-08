package com.tencent.mm.plugin.finder.storage;

import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class gq extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final gq f119731d = new gq();

    public gq() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(3000, "60s\u4ee5\u4e0a\u7684\u957f\u89c6\u9891 \u652f\u6301\u5feb\u8fdb\u5feb\u9000 N", null);
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < 11; i16++) {
            arrayList.add(Integer.valueOf((i16 * 100) + 30));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i17 = 0; i17 < 11; i17++) {
            arrayList2.add(String.valueOf((i17 * 100) + 30));
        }
        aVar.a("FINDER_SUPPORT_FAST_FORWARD_REWIND_N", arrayList, arrayList2);
        return aVar;
    }
}
