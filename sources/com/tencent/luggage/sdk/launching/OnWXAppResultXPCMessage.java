package com.tencent.luggage.sdk.launching;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.tencent.mm.app.z;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/luggage/sdk/launching/OnWXAppResultXPCMessage;", "Landroid/os/Parcelable;", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class OnWXAppResultXPCMessage implements Parcelable {
    public static final Parcelable.Creator<OnWXAppResultXPCMessage> CREATOR = new l();

    /* renamed from: d, reason: collision with root package name */
    public final int f29117d;

    /* renamed from: e, reason: collision with root package name */
    public final int f29118e;

    /* renamed from: f, reason: collision with root package name */
    public final Parcelable f29119f;

    /* renamed from: g, reason: collision with root package name */
    public final String f29120g;

    /* renamed from: h, reason: collision with root package name */
    public final String f29121h;

    public OnWXAppResultXPCMessage(int i16, int i17, Parcelable parcelable, String str, String str2) {
        this.f29117d = i16;
        this.f29118e = i17;
        this.f29119f = parcelable;
        this.f29120g = str;
        this.f29121h = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnWXAppResultXPCMessage)) {
            return false;
        }
        OnWXAppResultXPCMessage onWXAppResultXPCMessage = (OnWXAppResultXPCMessage) obj;
        return this.f29117d == onWXAppResultXPCMessage.f29117d && this.f29118e == onWXAppResultXPCMessage.f29118e && kotlin.jvm.internal.o.b(this.f29119f, onWXAppResultXPCMessage.f29119f) && kotlin.jvm.internal.o.b(this.f29120g, onWXAppResultXPCMessage.f29120g) && kotlin.jvm.internal.o.b(this.f29121h, onWXAppResultXPCMessage.f29121h);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f29117d) * 31) + Integer.hashCode(this.f29118e)) * 31;
        Parcelable parcelable = this.f29119f;
        int iHashCode2 = (iHashCode + (parcelable == null ? 0 : parcelable.hashCode())) * 31;
        String str = this.f29120g;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f29121h;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "OnWXAppResultXPCMessage(instance=" + this.f29117d + ", action=" + this.f29118e + ", data=" + this.f29119f + ", stacktrace=" + this.f29120g + ", callProcess=" + this.f29121h + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f29117d);
        out.writeInt(this.f29118e);
        out.writeParcelable(this.f29119f, i16);
        out.writeString(this.f29120g);
        out.writeString(this.f29121h);
    }

    public OnWXAppResultXPCMessage(int i16, int i17, Parcelable parcelable, String str, String str2, int i18, kotlin.jvm.internal.i iVar) {
        this(i16, i17, parcelable, (i18 & 8) != 0 ? Log.getStackTraceString(new Throwable()) : str, (i18 & 16) != 0 ? z.f51272c : str2);
    }
}
