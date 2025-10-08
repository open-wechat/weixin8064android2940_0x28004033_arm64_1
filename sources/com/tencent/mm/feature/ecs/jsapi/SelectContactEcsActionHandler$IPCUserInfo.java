package com.tencent.mm.feature.ecs.jsapi;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import zx.f0;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/feature/ecs/jsapi/SelectContactEcsActionHandler$IPCUserInfo", "Landroid/os/Parcelable;", "plugin-ecs_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final /* data */ class SelectContactEcsActionHandler$IPCUserInfo implements Parcelable {
    public static final Parcelable.Creator<SelectContactEcsActionHandler$IPCUserInfo> CREATOR = new f0();

    /* renamed from: d */
    public final String f62197d;

    /* renamed from: e */
    public final String f62198e;

    /* renamed from: f */
    public final Integer f62199f;

    /* renamed from: g */
    public final Integer f62200g;

    /* renamed from: h */
    public final String f62201h;

    public SelectContactEcsActionHandler$IPCUserInfo(String str, String str2, Integer num, Integer num2, String str3) {
        this.f62197d = str;
        this.f62198e = str2;
        this.f62199f = num;
        this.f62200g = num2;
        this.f62201h = str3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectContactEcsActionHandler$IPCUserInfo)) {
            return false;
        }
        SelectContactEcsActionHandler$IPCUserInfo selectContactEcsActionHandler$IPCUserInfo = (SelectContactEcsActionHandler$IPCUserInfo) obj;
        return o.b(this.f62197d, selectContactEcsActionHandler$IPCUserInfo.f62197d) && o.b(this.f62198e, selectContactEcsActionHandler$IPCUserInfo.f62198e) && o.b(this.f62199f, selectContactEcsActionHandler$IPCUserInfo.f62199f) && o.b(this.f62200g, selectContactEcsActionHandler$IPCUserInfo.f62200g) && o.b(this.f62201h, selectContactEcsActionHandler$IPCUserInfo.f62201h);
    }

    public int hashCode() {
        String str = this.f62197d;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f62198e;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f62199f;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f62200g;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.f62201h;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "IPCUserInfo(displayName=" + this.f62197d + ", avatarUrl=" + this.f62198e + ", recipientType=" + this.f62199f + ", chatroomCnt=" + this.f62200g + ", errorMsg=" + this.f62201h + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        o.g(out, "out");
        out.writeString(this.f62197d);
        out.writeString(this.f62198e);
        int iIntValue = 0;
        Integer num = this.f62199f;
        if (num == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num.intValue());
        }
        Integer num2 = this.f62200g;
        if (num2 != null) {
            out.writeInt(1);
            iIntValue = num2.intValue();
        }
        out.writeInt(iIntValue);
        out.writeString(this.f62201h);
    }
}
