package com.tencent.mm.sdk.platformtools;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class o8 extends LinkedHashMap {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f182414d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o8(int i16) {
        super(i16);
        this.f182414d = i16;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry entry) {
        kotlin.jvm.internal.o.g(entry, "entry");
        return super.size() > this.f182414d;
    }
}
