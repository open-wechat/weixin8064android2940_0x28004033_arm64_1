package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.Map;

/* loaded from: classes9.dex */
public final class h4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final h4 f99751d = new h4();

    public h4() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map.Entry item = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(item, "item");
        return Long.valueOf(((o3) item.getValue()).f99958a.field_time);
    }
}
