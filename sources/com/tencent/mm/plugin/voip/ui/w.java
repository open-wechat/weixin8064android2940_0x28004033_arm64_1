package com.tencent.mm.plugin.voip.ui;

/* loaded from: classes3.dex */
public final class w implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final int f166971d;

    /* renamed from: e, reason: collision with root package name */
    public final int f166972e;

    /* renamed from: f, reason: collision with root package name */
    public final int f166973f;

    /* renamed from: g, reason: collision with root package name */
    public final int f166974g;

    /* renamed from: h, reason: collision with root package name */
    public final int f166975h;

    /* renamed from: i, reason: collision with root package name */
    public final int f166976i;

    /* renamed from: m, reason: collision with root package name */
    public final int f166977m;

    public w(int i16, int i17, int i18, int i19, int i26, int i27, int i28) {
        this.f166971d = i16;
        this.f166972e = i17;
        this.f166973f = i18;
        this.f166974g = i19;
        this.f166975h = i26;
        this.f166976i = i27;
        this.f166977m = i28;
    }

    public final byte[] a() {
        int i16 = this.f166977m;
        return new byte[]{0, 0, (byte) this.f166971d, (byte) this.f166972e, (byte) this.f166973f, (byte) this.f166974g, (byte) this.f166975h, (byte) this.f166976i, (byte) (i16 & 65535), (byte) ((i16 >> 8) & 65535), (byte) ((i16 >> 16) & 65535), (byte) ((i16 >> 24) & 65535)};
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f166971d == wVar.f166971d && this.f166972e == wVar.f166972e && this.f166973f == wVar.f166973f && this.f166974g == wVar.f166974g && this.f166975h == wVar.f166975h && this.f166976i == wVar.f166976i && this.f166977m == wVar.f166977m;
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return 0;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.f166971d) * 31) + Integer.hashCode(this.f166972e)) * 31) + Integer.hashCode(this.f166973f)) * 31) + Integer.hashCode(this.f166974g)) * 31) + Integer.hashCode(this.f166975h)) * 31) + Integer.hashCode(this.f166976i)) * 31) + Integer.hashCode(this.f166977m);
    }

    public String toString() {
        return "QosParams(codec=" + this.f166971d + ", codecSize=" + this.f166972e + ", fps=" + this.f166973f + ", iPeriod=" + this.f166974g + ", interval=" + this.f166975h + ", rsLevel=" + this.f166976i + ", bitrate=" + this.f166977m + ')';
    }
}
