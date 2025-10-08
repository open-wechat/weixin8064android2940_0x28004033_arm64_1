package com.tencent.mm.plugin.finder.storage;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class u20 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final u20 f120481d = new u20();

    public u20() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return new ConcurrentHashMap(512);
    }
}
