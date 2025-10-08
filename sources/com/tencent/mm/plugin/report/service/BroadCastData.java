package com.tencent.mm.plugin.report.service;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes11.dex */
class BroadCastData implements Parcelable {
    public static final Parcelable.Creator<BroadCastData> CREATOR = new a();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f148785d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f148786e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f148787f;

    /* renamed from: g, reason: collision with root package name */
    public final long[] f148788g;

    public BroadCastData() {
        this.f148785d = new ArrayList();
        this.f148786e = new ArrayList();
        this.f148787f = new ArrayList();
        long[] jArr = new long[1];
        this.f148788g = jArr;
        synchronized (jArr) {
            jArr[0] = 12;
        }
    }

    public final void a(int i16) {
        synchronized (this.f148788g) {
            long[] jArr = this.f148788g;
            jArr[0] = jArr[0] + i16;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeTypedList(this.f148785d);
        parcel.writeTypedList(this.f148786e);
        parcel.writeTypedList(this.f148787f);
    }

    public BroadCastData(BroadCastData broadCastData) {
        long j16;
        this.f148785d = new ArrayList();
        this.f148786e = new ArrayList();
        this.f148787f = new ArrayList();
        long[] jArr = new long[1];
        this.f148788g = jArr;
        if (broadCastData == null) {
            return;
        }
        this.f148785d = new ArrayList(broadCastData.f148785d);
        this.f148786e = new ArrayList(broadCastData.f148786e);
        this.f148787f = new ArrayList(broadCastData.f148787f);
        synchronized (broadCastData.f148788g) {
            j16 = broadCastData.f148788g[0];
        }
        jArr[0] = j16;
    }

    public BroadCastData(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        this.f148785d = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f148786e = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.f148787f = arrayList3;
        this.f148788g = new long[1];
        parcel.readTypedList(arrayList, KVReportDataInfo.CREATOR);
        parcel.readTypedList(arrayList2, StIDKeyDataInfo.CREATOR);
        parcel.readTypedList(arrayList3, GroupIDKeyDataInfo.CREATOR);
    }
}
