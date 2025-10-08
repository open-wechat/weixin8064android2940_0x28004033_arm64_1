package com.tencent.mm.plugin.recordvideo.jumper;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class CaptureDataManager$CaptureVideoNormalModel implements Parcelable {
    public static final Parcelable.Creator<CaptureDataManager$CaptureVideoNormalModel> CREATOR = new gi3.a();

    /* renamed from: d, reason: collision with root package name */
    public final Boolean f146446d;

    /* renamed from: e, reason: collision with root package name */
    public String f146447e;

    /* renamed from: f, reason: collision with root package name */
    public String f146448f;

    /* renamed from: g, reason: collision with root package name */
    public final Long f146449g;

    /* renamed from: h, reason: collision with root package name */
    public final Boolean f146450h;

    /* renamed from: i, reason: collision with root package name */
    public final RecordMediaReportInfo f146451i;

    /* renamed from: m, reason: collision with root package name */
    public final List f146452m;

    /* renamed from: n, reason: collision with root package name */
    public Boolean f146453n;

    public CaptureDataManager$CaptureVideoNormalModel(Boolean bool, String str, String str2, Long l16, Boolean bool2, RecordMediaReportInfo recordMediaReportInfo) {
        this.f146452m = new ArrayList();
        this.f146446d = bool;
        this.f146447e = str;
        this.f146448f = str2;
        this.f146449g = l16;
        this.f146450h = bool2;
        this.f146451i = recordMediaReportInfo;
    }

    public RecordMediaReportInfo a() {
        RecordMediaReportInfo recordMediaReportInfo = this.f146451i;
        return recordMediaReportInfo == null ? new RecordMediaReportInfo() : recordMediaReportInfo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeValue(this.f146446d);
        parcel.writeString(this.f146447e);
        parcel.writeString(this.f146448f);
        parcel.writeValue(this.f146449g);
        parcel.writeValue(this.f146450h);
        parcel.writeParcelable(this.f146451i, i16);
        parcel.writeList(this.f146452m);
        parcel.writeValue(this.f146453n);
    }

    public CaptureDataManager$CaptureVideoNormalModel(Parcel parcel) {
        this.f146452m = new ArrayList();
        this.f146446d = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
        this.f146447e = parcel.readString();
        this.f146448f = parcel.readString();
        this.f146449g = (Long) parcel.readValue(Long.class.getClassLoader());
        this.f146450h = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
        this.f146451i = (RecordMediaReportInfo) parcel.readParcelable(RecordMediaReportInfo.class.getClassLoader());
        this.f146452m = parcel.readArrayList(ArrayList.class.getClassLoader());
        this.f146453n = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
    }
}
