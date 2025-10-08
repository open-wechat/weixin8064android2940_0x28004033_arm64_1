package com.tencent.mm.plugin.finder.storage;

import android.os.Environment;

/* loaded from: classes6.dex */
public final class gy extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final gy f119739d = new gy();

    public gy() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        long j16 = 1024;
        return Long.valueOf(((Environment.getExternalStorageDirectory().getFreeSpace() / j16) / j16) / j16);
    }
}
