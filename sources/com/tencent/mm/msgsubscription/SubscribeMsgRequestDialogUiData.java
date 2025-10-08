package com.tencent.mm.msgsubscription;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/msgsubscription/SubscribeMsgRequestDialogUiData;", "Landroid/os/Parcelable;", "com/tencent/mm/msgsubscription/a", "ItemUiData", "wxbiz-msgsubscription-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class SubscribeMsgRequestDialogUiData implements Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public int f67654d;

    /* renamed from: e, reason: collision with root package name */
    public int f67655e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f67656f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f67653g = new a(null);
    public static final Parcelable.Creator<SubscribeMsgRequestDialogUiData> CREATOR = new lw0.b();

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/msgsubscription/SubscribeMsgRequestDialogUiData$ItemUiData;", "Landroid/os/Parcelable;", "wxbiz-msgsubscription-sdk_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes13.dex */
    public static final class ItemUiData implements Parcelable {
        public static final Parcelable.Creator<ItemUiData> CREATOR = new b();

        /* renamed from: d, reason: collision with root package name */
        public String f67657d = "";

        /* renamed from: e, reason: collision with root package name */
        public int f67658e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f67659f;

        /* renamed from: g, reason: collision with root package name */
        public boolean f67660g;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            o.g(parcel, "parcel");
            parcel.writeString(this.f67657d);
            parcel.writeInt(this.f67658e);
            parcel.writeInt(this.f67659f ? 1 : 0);
            parcel.writeInt(this.f67660g ? 1 : 0);
        }
    }

    public SubscribeMsgRequestDialogUiData() {
        this.f67654d = 0;
        this.f67656f = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeInt(this.f67654d);
        parcel.writeInt(this.f67655e);
        parcel.writeList(this.f67656f);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SubscribeMsgRequestDialogUiData(Parcel parcel) {
        this();
        o.g(parcel, "parcel");
        this.f67654d = parcel.readInt();
        this.f67655e = parcel.readInt();
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, ItemUiData.class.getClassLoader());
        this.f67656f = arrayList;
    }
}
