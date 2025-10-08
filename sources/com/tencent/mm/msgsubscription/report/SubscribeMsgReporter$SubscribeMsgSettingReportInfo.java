package com.tencent.mm.msgsubscription.report;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.n0;
import ph5.v;
import rw0.d;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/msgsubscription/report/SubscribeMsgReporter$SubscribeMsgSettingReportInfo", "Landroid/os/Parcelable;", "CREATOR", "rw0/d", "plugin-comm.api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SubscribeMsgReporter$SubscribeMsgSettingReportInfo implements Parcelable {
    public static final d CREATOR = new d(null);

    /* renamed from: d, reason: collision with root package name */
    public int f67719d;

    /* renamed from: e, reason: collision with root package name */
    public String f67720e;

    /* renamed from: f, reason: collision with root package name */
    public long f67721f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f67722g;

    /* renamed from: h, reason: collision with root package name */
    public int f67723h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f67724i;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f67725m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f67726n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f67727o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f67728p;

    public SubscribeMsgReporter$SubscribeMsgSettingReportInfo() {
        this.f67720e = "";
        this.f67724i = new ArrayList();
        this.f67725m = new ArrayList();
        this.f67726n = new ArrayList();
        this.f67727o = new ArrayList();
        this.f67728p = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        dest.writeInt(this.f67719d);
        dest.writeString(this.f67720e);
        dest.writeLong(this.f67721f);
        dest.writeBoolean(this.f67722g);
        dest.writeInt(this.f67723h);
        dest.writeStringList(this.f67724i);
        dest.writeIntArray(n0.P0(this.f67725m));
        dest.writeStringList(this.f67726n);
        dest.writeIntArray(n0.P0(this.f67727o));
        dest.writeIntArray(n0.P0(this.f67728p));
    }

    public SubscribeMsgReporter$SubscribeMsgSettingReportInfo(Parcel parcel) {
        o.g(parcel, "parcel");
        this.f67720e = "";
        this.f67724i = new ArrayList();
        this.f67725m = new ArrayList();
        this.f67726n = new ArrayList();
        this.f67727o = new ArrayList();
        this.f67728p = new ArrayList();
        this.f67719d = parcel.readInt();
        String string = parcel.readString();
        this.f67720e = string != null ? string : "";
        this.f67721f = parcel.readLong();
        this.f67722g = parcel.readBoolean();
        this.f67723h = parcel.readInt();
        this.f67724i = new ArrayList();
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        this.f67724i = arrayListCreateStringArrayList == null ? new ArrayList<>() : arrayListCreateStringArrayList;
        int[] iArrCreateIntArray = parcel.createIntArray();
        this.f67725m = iArrCreateIntArray != null ? new ArrayList(v.e(iArrCreateIntArray)) : new ArrayList();
        ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
        this.f67726n = arrayListCreateStringArrayList2 == null ? new ArrayList<>() : arrayListCreateStringArrayList2;
        int[] iArrCreateIntArray2 = parcel.createIntArray();
        this.f67727o = iArrCreateIntArray2 != null ? new ArrayList(v.e(iArrCreateIntArray2)) : new ArrayList();
        int[] iArrCreateIntArray3 = parcel.createIntArray();
        this.f67728p = iArrCreateIntArray3 != null ? new ArrayList(v.e(iArrCreateIntArray3)) : new ArrayList();
    }
}
