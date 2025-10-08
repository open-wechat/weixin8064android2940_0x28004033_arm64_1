package com.tencent.mm.smiley;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class g1 implements z0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f182776a;

    /* renamed from: b, reason: collision with root package name */
    public final String f182777b;

    /* renamed from: c, reason: collision with root package name */
    public final String f182778c;

    /* renamed from: d, reason: collision with root package name */
    public final String f182779d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f182780e;

    public g1(int i16, String key, String text, String str) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(text, "text");
        this.f182776a = i16;
        this.f182777b = key;
        this.f182778c = text;
        this.f182779d = str;
        int length = text.length();
        LinkedList linkedList = new LinkedList();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = text.codePointAt(iCharCount);
            linkedList.add(Integer.valueOf(iCodePointAt));
            iCharCount += Character.charCount(iCodePointAt);
        }
        this.f182780e = ph5.n0.P0(linkedList);
    }

    @Override // com.tencent.mm.smiley.z0
    public int[] a() {
        return this.f182780e;
    }
}
