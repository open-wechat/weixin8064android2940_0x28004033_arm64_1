package com.tencent.mm.plugin.finder.live.plugin;

import java.util.Map;

/* loaded from: classes3.dex */
public final class im extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final im f107019d = new im();

    public im() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map.Entry it = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(((dm) it.getValue()).f106402d.get());
    }
}
