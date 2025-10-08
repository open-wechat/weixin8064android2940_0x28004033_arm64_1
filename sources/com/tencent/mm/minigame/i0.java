package com.tencent.mm.minigame;

import java.util.zip.ZipInputStream;

/* loaded from: classes8.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ZipInputStream f65028d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(ZipInputStream zipInputStream) {
        super(0);
        this.f65028d = zipInputStream;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f65028d.getNextEntry();
    }
}
