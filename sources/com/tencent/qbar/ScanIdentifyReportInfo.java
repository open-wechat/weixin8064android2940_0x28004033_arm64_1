package com.tencent.qbar;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/qbar/ScanIdentifyReportInfo;", "Landroid/os/Parcelable;", "scan-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ScanIdentifyReportInfo implements Parcelable {

    /* renamed from: d */
    public final byte[] f201859d;

    /* renamed from: e */
    public final Point f201860e;

    /* renamed from: f */
    public final int f201861f;

    /* renamed from: g */
    public final int f201862g;

    /* renamed from: h */
    public final String f201863h;

    /* renamed from: i */
    public final byte[] f201864i;

    /* renamed from: m */
    public final boolean f201865m;

    public ScanIdentifyReportInfo(byte[] bArr, Point point, int i16, int i17, String str, byte[] bArr2, boolean z16) {
        this.f201859d = bArr;
        this.f201860e = point;
        this.f201861f = i16;
        this.f201862g = i17;
        this.f201863h = str;
        this.f201864i = bArr2;
        this.f201865m = z16;
    }

    public final boolean a() {
        Point point;
        if (this.f201859d != null && (point = this.f201860e) != null && point.x > 0 && point.y > 0) {
            return true;
        }
        String str = this.f201863h;
        return !(str == null || str.length() == 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        try {
            parcel.writeByteArray(this.f201859d);
            parcel.writeParcelable(this.f201860e, i16);
            parcel.writeInt(this.f201861f);
            parcel.writeInt(this.f201862g);
            parcel.writeString(this.f201863h);
        } catch (Exception e16) {
            m2.e("MicroMsg.ScanIdentifyReportInfo", "failed write reportinfo to parcel: " + e16, null);
        }
    }

    public /* synthetic */ ScanIdentifyReportInfo(byte[] bArr, Point point, int i16, int i17, String str, byte[] bArr2, boolean z16, int i18, i iVar) {
        this(bArr, point, i16, i17, str, (i18 & 32) != 0 ? null : bArr2, (i18 & 64) != 0 ? false : z16);
    }

    public ScanIdentifyReportInfo(String str, byte[] bArr, boolean z16) {
        this(null, null, 0, 0, str, bArr, z16);
    }
}
