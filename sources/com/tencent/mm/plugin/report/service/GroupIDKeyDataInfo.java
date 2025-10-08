package com.tencent.mm.plugin.report.service;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mars.smc.IDKey;
import java.util.ArrayList;

/* loaded from: classes11.dex */
class GroupIDKeyDataInfo implements Parcelable {
    public static final Parcelable.Creator<GroupIDKeyDataInfo> CREATOR = new g();

    /* renamed from: d */
    public final ArrayList f148789d;

    /* renamed from: e */
    public final boolean f148790e;

    /* renamed from: f */
    public final boolean f148791f;

    public GroupIDKeyDataInfo(ArrayList arrayList, boolean z16, boolean z17) {
        this.f148789d = new ArrayList();
        this.f148789d = arrayList;
        this.f148790e = z16;
        this.f148791f = z17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeTypedList(this.f148789d);
        parcel.writeInt(this.f148790e ? 1 : 0);
        parcel.writeInt(this.f148791f ? 1 : 0);
    }

    public GroupIDKeyDataInfo(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        this.f148789d = arrayList;
        parcel.readTypedList(arrayList, IDKey.CREATOR);
        this.f148790e = parcel.readInt() == 1;
        this.f148791f = parcel.readInt() == 1;
    }
}
