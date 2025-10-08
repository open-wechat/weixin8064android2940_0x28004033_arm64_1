package com.tencent.mm.plugin.appbrand.jsapi.chattool;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import v41.d;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/chattool/ChatToolParams;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final /* data */ class ChatToolParams implements Parcelable {
    public static final Parcelable.Creator<ChatToolParams> CREATOR = new d();

    /* renamed from: d */
    public final boolean f75752d;

    /* renamed from: e */
    public final String f75753e;

    /* renamed from: f */
    public final String f75754f;

    /* renamed from: g */
    public final int f75755g;

    /* renamed from: h */
    public final String f75756h;

    /* renamed from: i */
    public final String f75757i;

    /* renamed from: m */
    public final boolean f75758m;

    /* renamed from: n */
    public final String f75759n;

    /* renamed from: o */
    public final String f75760o;

    /* renamed from: p */
    public final int f75761p;

    public ChatToolParams(boolean z16, String str, String str2, int i16, String str3, String str4, boolean z17, String str5, String str6, int i17) {
        this.f75752d = z16;
        this.f75753e = str;
        this.f75754f = str2;
        this.f75755g = i16;
        this.f75756h = str3;
        this.f75757i = str4;
        this.f75758m = z17;
        this.f75759n = str5;
        this.f75760o = str6;
        this.f75761p = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatToolParams)) {
            return false;
        }
        ChatToolParams chatToolParams = (ChatToolParams) obj;
        return this.f75752d == chatToolParams.f75752d && o.b(this.f75753e, chatToolParams.f75753e) && o.b(this.f75754f, chatToolParams.f75754f) && this.f75755g == chatToolParams.f75755g && o.b(this.f75756h, chatToolParams.f75756h) && o.b(this.f75757i, chatToolParams.f75757i) && this.f75758m == chatToolParams.f75758m && o.b(this.f75759n, chatToolParams.f75759n) && o.b(this.f75760o, chatToolParams.f75760o) && this.f75761p == chatToolParams.f75761p;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f75752d) * 31;
        String str = this.f75753e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f75754f;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.f75755g)) * 31;
        String str3 = this.f75756h;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f75757i;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.f75758m)) * 31;
        String str5 = this.f75759n;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f75760o;
        return ((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + Integer.hashCode(this.f75761p);
    }

    public String toString() {
        return "ChatToolParams(needEntrance=" + this.f75752d + ", appId=" + this.f75753e + ", entrancePath=" + this.f75754f + ", showSourceView=" + this.f75755g + ", iconUrl=" + this.f75756h + ", nickName=" + this.f75757i + ", useForChatTool=" + this.f75758m + ", sendToUserName=" + this.f75759n + ", chatToolRoom=" + this.f75760o + ", versionType=" + this.f75761p + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeInt(this.f75752d ? 1 : 0);
        out.writeString(this.f75753e);
        out.writeString(this.f75754f);
        out.writeInt(this.f75755g);
        out.writeString(this.f75756h);
        out.writeString(this.f75757i);
        out.writeInt(this.f75758m ? 1 : 0);
        out.writeString(this.f75759n);
        out.writeString(this.f75760o);
        out.writeInt(this.f75761p);
    }
}
