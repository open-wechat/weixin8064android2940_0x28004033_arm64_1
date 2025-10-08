package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.Map;

/* loaded from: classes9.dex */
public final class x3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final x3 f100210d = new x3();

    public x3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map.Entry item = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(item, "item");
        return Integer.valueOf(((o3) item.getValue()).f99960c);
    }
}
