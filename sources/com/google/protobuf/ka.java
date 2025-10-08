package com.google.protobuf;

/* loaded from: classes11.dex */
public class ka implements la {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ byte[] f26888a;

    public ka(byte[] bArr) {
        this.f26888a = bArr;
    }

    @Override // com.google.protobuf.la
    public byte a(int i16) {
        return this.f26888a[i16];
    }

    @Override // com.google.protobuf.la
    public int size() {
        return this.f26888a.length;
    }
}
