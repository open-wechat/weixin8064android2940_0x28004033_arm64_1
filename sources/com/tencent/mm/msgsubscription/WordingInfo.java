package com.tencent.mm.msgsubscription;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lw0.e;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/msgsubscription/WordingInfo;", "Landroid/os/Parcelable;", "wxbiz-msgsubscription-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class WordingInfo implements Parcelable {
    public static final Parcelable.Creator<WordingInfo> CREATOR = new e();

    /* renamed from: d */
    public final String f67701d;

    /* renamed from: e */
    public final String f67702e;

    /* renamed from: f */
    public final String f67703f;

    /* renamed from: g */
    public final String f67704g;

    /* renamed from: h */
    public final String f67705h;

    /* renamed from: i */
    public final String f67706i;

    /* renamed from: m */
    public final String f67707m;

    /* renamed from: n */
    public final String f67708n;

    /* renamed from: o */
    public final String f67709o;

    /* renamed from: p */
    public final String f67710p;

    /* renamed from: q */
    public final String f67711q;

    public WordingInfo(String PopupTitle, String PopupAllow, String PopupCancel, String PopupBottom, String ExampleTitle, String AlwaysReject, String PopupDesc, String SendWording, String MultiRemind, String WxaMultiRemind, String SendBelowMsg) {
        o.g(PopupTitle, "PopupTitle");
        o.g(PopupAllow, "PopupAllow");
        o.g(PopupCancel, "PopupCancel");
        o.g(PopupBottom, "PopupBottom");
        o.g(ExampleTitle, "ExampleTitle");
        o.g(AlwaysReject, "AlwaysReject");
        o.g(PopupDesc, "PopupDesc");
        o.g(SendWording, "SendWording");
        o.g(MultiRemind, "MultiRemind");
        o.g(WxaMultiRemind, "WxaMultiRemind");
        o.g(SendBelowMsg, "SendBelowMsg");
        this.f67701d = PopupTitle;
        this.f67702e = PopupAllow;
        this.f67703f = PopupCancel;
        this.f67704g = PopupBottom;
        this.f67705h = ExampleTitle;
        this.f67706i = AlwaysReject;
        this.f67707m = PopupDesc;
        this.f67708n = SendWording;
        this.f67709o = MultiRemind;
        this.f67710p = WxaMultiRemind;
        this.f67711q = SendBelowMsg;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "WordingInfo(PopupTitle='" + this.f67701d + "', PopupAllow='" + this.f67702e + "', PopupCancel='" + this.f67703f + "', PopupBottom='" + this.f67704g + "', ExampleTitle='" + this.f67705h + "', AlwaysReject='" + this.f67706i + "', PopupDesc='" + this.f67707m + "', SendWording='" + this.f67708n + "', MultiRemind='" + this.f67709o + "', WxaMultiRemind='" + this.f67710p + "')";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.f67701d);
        parcel.writeString(this.f67702e);
        parcel.writeString(this.f67703f);
        parcel.writeString(this.f67704g);
        parcel.writeString(this.f67705h);
        parcel.writeString(this.f67706i);
        parcel.writeString(this.f67707m);
        parcel.writeString(this.f67708n);
        parcel.writeString(this.f67709o);
        parcel.writeString(this.f67710p);
        parcel.writeString(this.f67711q);
    }

    public WordingInfo(Parcel parcel) {
        o.g(parcel, "parcel");
        String string = parcel.readString();
        this.f67701d = string == null ? "" : string;
        String string2 = parcel.readString();
        this.f67702e = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        this.f67703f = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        this.f67704g = string4 == null ? "" : string4;
        String string5 = parcel.readString();
        this.f67705h = string5 == null ? "" : string5;
        String string6 = parcel.readString();
        this.f67706i = string6 == null ? "" : string6;
        String string7 = parcel.readString();
        this.f67707m = string7 == null ? "" : string7;
        String string8 = parcel.readString();
        this.f67708n = string8 == null ? "" : string8;
        String string9 = parcel.readString();
        this.f67709o = string9 == null ? "" : string9;
        String string10 = parcel.readString();
        this.f67710p = string10 == null ? "" : string10;
        String string11 = parcel.readString();
        this.f67711q = string11 != null ? string11 : "";
    }
}
