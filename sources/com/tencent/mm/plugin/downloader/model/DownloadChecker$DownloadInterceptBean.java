package com.tencent.mm.plugin.downloader.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;

/* loaded from: classes6.dex */
class DownloadChecker$DownloadInterceptBean implements Parcelable {
    public static final Parcelable.Creator<DownloadChecker$DownloadInterceptBean> CREATOR = new l();

    /* renamed from: d, reason: collision with root package name */
    public boolean f91574d;

    /* renamed from: e, reason: collision with root package name */
    public int f91575e;

    /* renamed from: f, reason: collision with root package name */
    public String f91576f;

    /* renamed from: g, reason: collision with root package name */
    public String f91577g;

    /* renamed from: h, reason: collision with root package name */
    public String f91578h;

    /* renamed from: i, reason: collision with root package name */
    public String f91579i;

    /* renamed from: m, reason: collision with root package name */
    public String f91580m;

    /* renamed from: n, reason: collision with root package name */
    public String f91581n;

    /* renamed from: o, reason: collision with root package name */
    public long f91582o;

    /* renamed from: p, reason: collision with root package name */
    public String f91583p;

    /* renamed from: q, reason: collision with root package name */
    public String f91584q;

    /* renamed from: r, reason: collision with root package name */
    public int f91585r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f91586s;

    /* renamed from: t, reason: collision with root package name */
    public int f91587t;

    /* renamed from: u, reason: collision with root package name */
    public ks1.q f91588u;

    public DownloadChecker$DownloadInterceptBean(Parcel parcel, j jVar) {
        this.f91574d = parcel.readByte() != 0;
        this.f91575e = parcel.readInt();
        this.f91576f = parcel.readString();
        this.f91577g = parcel.readString();
        this.f91578h = parcel.readString();
        this.f91579i = parcel.readString();
        this.f91580m = parcel.readString();
        this.f91581n = parcel.readString();
        this.f91582o = parcel.readLong();
        this.f91583p = parcel.readString();
        this.f91584q = parcel.readString();
        this.f91585r = parcel.readInt();
        this.f91586s = parcel.readInt() == 1;
        this.f91587t = parcel.readInt();
        this.f91588u = new ks1.q();
        try {
            byte[] bArr = new byte[this.f91587t];
            parcel.readByteArray(bArr);
            this.f91588u.parseFrom(bArr);
        } catch (IOException unused) {
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeByte(this.f91574d ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f91575e);
        parcel.writeString(this.f91576f);
        parcel.writeString(this.f91577g);
        parcel.writeString(this.f91578h);
        parcel.writeString(this.f91579i);
        parcel.writeString(this.f91580m);
        parcel.writeString(this.f91581n);
        parcel.writeLong(this.f91582o);
        parcel.writeString(this.f91583p);
        parcel.writeString(this.f91584q);
        parcel.writeInt(this.f91585r);
        parcel.writeInt(this.f91586s ? 1 : 0);
        try {
            ks1.q qVar = this.f91588u;
            if (qVar != null) {
                parcel.writeInt(qVar.toByteArray().length);
                parcel.writeByteArray(this.f91588u.toByteArray());
            }
        } catch (IOException unused) {
        }
    }
}
