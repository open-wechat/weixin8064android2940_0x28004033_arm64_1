package com.tencent.mm.msgsubscription.presenter;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.msgsubscription.WordingInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import qw0.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/msgsubscription/presenter/SubscribeMsgSettingData;", "Landroid/os/Parcelable;", "CREATOR", "qw0/e", "biz-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class SubscribeMsgSettingData implements Parcelable {
    public static final e CREATOR = new e(null);

    /* renamed from: d, reason: collision with root package name */
    public boolean f67714d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f67715e;

    /* renamed from: f, reason: collision with root package name */
    public List f67716f;

    /* renamed from: g, reason: collision with root package name */
    public String f67717g;

    /* renamed from: h, reason: collision with root package name */
    public final SubscribeMsgRequestResult f67718h;

    public SubscribeMsgSettingData(SubscribeMsgRequestResult result, boolean z16, int i16, i iVar) {
        String str;
        o.g(result, "result");
        this.f67718h = result;
        this.f67714d = result.f67670p;
        this.f67715e = result.f67669o;
        WordingInfo wordingInfo = result.f67668n;
        this.f67717g = (wordingInfo == null || (str = wordingInfo.f67705h) == null) ? "" : str;
        ArrayList arrayList = new ArrayList();
        for (SubscribeMsgTmpItem subscribeMsgTmpItem : result.f67665h) {
            Parcel parcelObtain = Parcel.obtain();
            o.f(parcelObtain, "obtain(...)");
            subscribeMsgTmpItem.writeToParcel(parcelObtain, 0);
            parcelObtain.setDataPosition(0);
            arrayList.add(new SubscribeMsgTmpItem(parcelObtain));
            parcelObtain.recycle();
        }
        this.f67716f = arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeByte(this.f67714d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f67715e ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.f67716f);
        parcel.writeString(this.f67717g);
        parcel.writeParcelable(this.f67718h, i16);
    }

    public SubscribeMsgSettingData(Parcel parcel) {
        o.g(parcel, "parcel");
        this.f67714d = parcel.readByte() != 0;
        this.f67715e = parcel.readByte() != 0;
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(SubscribeMsgTmpItem.CREATOR);
        o.d(arrayListCreateTypedArrayList);
        this.f67716f = arrayListCreateTypedArrayList;
        this.f67717g = String.valueOf(parcel.readString());
        Parcelable parcelable = parcel.readParcelable(SubscribeMsgRequestResult.class.getClassLoader());
        o.d(parcelable);
        this.f67718h = (SubscribeMsgRequestResult) parcelable;
    }
}
