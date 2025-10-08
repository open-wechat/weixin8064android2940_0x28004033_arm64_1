package com.tencent.mm.plugin.finder.viewmodel.component;

import android.util.LruCache;

/* loaded from: classes2.dex */
public final class x7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final x7 f128264d = new x7();

    public x7() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return new LruCache(100);
    }
}
