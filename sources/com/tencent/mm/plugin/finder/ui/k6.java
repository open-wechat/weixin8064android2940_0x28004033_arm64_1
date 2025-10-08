package com.tencent.mm.plugin.finder.ui;

import android.os.Build;

/* loaded from: classes.dex */
public final class k6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final k6 f121743d = new k6();

    public k6() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(Build.VERSION.SDK_INT >= 31);
    }
}
