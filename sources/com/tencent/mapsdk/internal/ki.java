package com.tencent.mapsdk.internal;

/* loaded from: classes10.dex */
public final class ki extends jz {

    /* renamed from: a, reason: collision with root package name */
    public String f31524a;

    public ki() {
    }

    @Override // com.tencent.mapsdk.internal.jz
    public final int a() {
        return b().length;
    }

    @Override // com.tencent.mapsdk.internal.jz
    public final byte[] b() {
        String str = this.f31524a;
        return str != null ? str.getBytes() : new byte[0];
    }

    public final String toString() {
        return "StringData{strData='" + this.f31524a + "'}";
    }

    private ki(String str) {
        this.f31524a = str;
    }

    @Override // com.tencent.mapsdk.internal.jz
    public final void a(byte[] bArr) {
        this.f31524a = new String(bArr);
    }
}
