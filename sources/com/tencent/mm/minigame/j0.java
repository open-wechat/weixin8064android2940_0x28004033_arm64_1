package com.tencent.mm.minigame;

import java.util.zip.ZipEntry;

/* loaded from: classes6.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final j0 f65036d = new j0();

    public j0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ZipEntry it = (ZipEntry) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.isDirectory());
    }
}
