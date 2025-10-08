package com.tencent.mm.ui.transmit.recent;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/ui/transmit/recent/ForwardConversationInfo;", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/ui/transmit/recent/e", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final /* data */ class ForwardConversationInfo implements Parcelable {
    public static final e CREATOR = new e(null);

    /* renamed from: d */
    public final String f197681d;

    /* renamed from: e */
    public final String f197682e;

    /* renamed from: f */
    public final String f197683f;

    /* renamed from: g */
    public final String f197684g;

    public ForwardConversationInfo(String str, String nickName, String contactAlias, String contactConRemark) {
        o.g(nickName, "nickName");
        o.g(contactAlias, "contactAlias");
        o.g(contactConRemark, "contactConRemark");
        this.f197681d = str;
        this.f197682e = nickName;
        this.f197683f = contactAlias;
        this.f197684g = contactConRemark;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ForwardConversationInfo)) {
            return false;
        }
        ForwardConversationInfo forwardConversationInfo = (ForwardConversationInfo) obj;
        return o.b(this.f197681d, forwardConversationInfo.f197681d) && o.b(this.f197682e, forwardConversationInfo.f197682e) && o.b(this.f197683f, forwardConversationInfo.f197683f) && o.b(this.f197684g, forwardConversationInfo.f197684g);
    }

    public int hashCode() {
        String str = this.f197681d;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.f197682e.hashCode()) * 31) + this.f197683f.hashCode()) * 31) + this.f197684g.hashCode();
    }

    public String toString() {
        return "ForwardConversationInfo(userName=" + this.f197681d + ", nickName=" + this.f197682e + ", contactAlias=" + this.f197683f + ", contactConRemark=" + this.f197684g + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.f197681d);
        parcel.writeString(this.f197682e);
        parcel.writeString(this.f197683f);
        parcel.writeString(this.f197684g);
    }
}
