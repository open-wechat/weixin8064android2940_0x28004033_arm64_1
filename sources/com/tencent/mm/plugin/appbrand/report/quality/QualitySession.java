package com.tencent.mm.plugin.appbrand.report.quality;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.sdk.platformtools.m2;
import h21.b5;

/* loaded from: classes8.dex */
public class QualitySession implements Parcelable {
    public static final Parcelable.Creator<QualitySession> CREATOR = new m1();

    /* renamed from: d */
    public final String f83042d;

    /* renamed from: e */
    public final String f83043e;

    /* renamed from: f */
    public final int f83044f;

    /* renamed from: g */
    public final int f83045g;

    /* renamed from: h */
    public final int f83046h;

    /* renamed from: i */
    public final int f83047i;

    /* renamed from: m */
    public long f83048m;

    /* renamed from: n */
    public boolean f83049n;

    /* renamed from: o */
    public final long f83050o;

    public QualitySession(String str, AppBrandInitConfigLU appBrandInitConfigLU, AppBrandStatObject appBrandStatObject, long j16) {
        this.f83048m = 0L;
        this.f83049n = false;
        this.f83042d = str;
        this.f83043e = appBrandInitConfigLU.f72848d;
        int i16 = appBrandInitConfigLU.f72851g;
        if (i16 == 0) {
            this.f83044f = 1;
        } else if (i16 == 1) {
            this.f83044f = 2;
        } else if (i16 == 2) {
            this.f83044f = 3;
        }
        int i17 = appBrandInitConfigLU.f28816z + 1000;
        this.f83045g = i17;
        int i18 = appBrandStatObject.f82713f;
        this.f83046h = i18;
        int i19 = appBrandInitConfigLU.L;
        this.f83047i = i19;
        this.f83050o = j16;
        m2.j("MicroMsg.AppBrand.QualitySession", "primary <init> instanceId[%s] apptype[%d] scene[%d] appversion[%d] wxProcessColdStartTimestamp[%d]", str, Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19), Long.valueOf(j16));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f83042d);
        parcel.writeString(this.f83043e);
        parcel.writeInt(this.f83044f);
        parcel.writeInt(this.f83045g);
        parcel.writeInt(this.f83046h);
        parcel.writeInt(this.f83047i);
        parcel.writeLong(this.f83048m);
        parcel.writeByte(this.f83049n ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f83050o);
    }

    public QualitySession(String str, String str2, int i16, b5 b5Var, AppBrandStatObject appBrandStatObject, long j16) {
        this.f83048m = 0L;
        this.f83049n = false;
        this.f83042d = str;
        this.f83043e = str2;
        if (i16 == 0) {
            this.f83044f = 1;
            this.f83047i = b5Var.F0().f73023d;
        } else if (i16 == 1) {
            this.f83044f = 2;
            this.f83047i = 0;
        } else if (i16 == 2) {
            this.f83044f = 3;
            this.f83047i = 0;
        }
        int i17 = b5Var.D0().f258291d;
        this.f83045g = i17;
        int i18 = appBrandStatObject.f82713f;
        this.f83046h = i18;
        this.f83050o = j16;
        m2.j("MicroMsg.AppBrand.QualitySession", "primary <init> instanceId[%s] apptype[%d] scene[%d] appversion[%d] wxProcessColdStartTimestamp[%d]", str, Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(this.f83047i), Long.valueOf(j16));
    }

    public QualitySession(Parcel parcel) {
        this.f83048m = 0L;
        this.f83049n = false;
        String string = parcel.readString();
        this.f83042d = string;
        this.f83043e = parcel.readString();
        this.f83044f = parcel.readInt();
        int i16 = parcel.readInt();
        this.f83045g = i16;
        int i17 = parcel.readInt();
        this.f83046h = i17;
        int i18 = parcel.readInt();
        this.f83047i = i18;
        this.f83048m = parcel.readLong();
        this.f83049n = parcel.readByte() > 0;
        long j16 = parcel.readLong();
        this.f83050o = j16;
        m2.j("MicroMsg.AppBrand.QualitySession", "secondary <init> instanceId[%s] apptype[%d] scene[%d] appversion[%d] UIReadyT[%d] isNewUser[%b] wxProcessColdStartTimestamp[%d]", string, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Long.valueOf(this.f83048m), Boolean.valueOf(this.f83049n), Long.valueOf(j16));
    }
}
