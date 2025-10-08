package com.tencent.mm.plugin.appbrand.jsapi.webview;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/jsapi/webview/EmojiFetcher$EmojiArgs", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final /* data */ class EmojiFetcher$EmojiArgs implements Parcelable {
    public static final Parcelable.Creator<EmojiFetcher$EmojiArgs> CREATOR = new d();

    /* renamed from: d */
    public final String f78937d;

    /* renamed from: e */
    public final String f78938e;

    /* renamed from: f */
    public final String f78939f;

    /* renamed from: g */
    public final String f78940g;

    /* renamed from: h */
    public final String f78941h;

    public EmojiFetcher$EmojiArgs(String md52, String str, String str2, String str3, String str4) {
        kotlin.jvm.internal.o.g(md52, "md5");
        this.f78937d = md52;
        this.f78938e = str;
        this.f78939f = str2;
        this.f78940g = str3;
        this.f78941h = str4;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EmojiFetcher$EmojiArgs)) {
            return false;
        }
        EmojiFetcher$EmojiArgs emojiFetcher$EmojiArgs = (EmojiFetcher$EmojiArgs) obj;
        return kotlin.jvm.internal.o.b(this.f78937d, emojiFetcher$EmojiArgs.f78937d) && kotlin.jvm.internal.o.b(this.f78938e, emojiFetcher$EmojiArgs.f78938e) && kotlin.jvm.internal.o.b(this.f78939f, emojiFetcher$EmojiArgs.f78939f) && kotlin.jvm.internal.o.b(this.f78940g, emojiFetcher$EmojiArgs.f78940g) && kotlin.jvm.internal.o.b(this.f78941h, emojiFetcher$EmojiArgs.f78941h);
    }

    public int hashCode() {
        int iHashCode = this.f78937d.hashCode() * 31;
        String str = this.f78938e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f78939f;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f78940g;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f78941h;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("EmojiArgs(md5='");
        sb6.append(this.f78937d);
        sb6.append("', encryptUrl=");
        String str = this.f78938e;
        if (str == null) {
            str = "";
        }
        sb6.append(str);
        sb6.append(", aesKey=");
        String str2 = this.f78939f;
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        sb6.append(", productId=");
        String str3 = this.f78940g;
        if (str3 == null) {
            str3 = "";
        }
        sb6.append(str3);
        sb6.append(", designerId=");
        String str4 = this.f78941h;
        sb6.append(str4 != null ? str4 : "");
        sb6.append(')');
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f78937d);
        out.writeString(this.f78938e);
        out.writeString(this.f78939f);
        out.writeString(this.f78940g);
        out.writeString(this.f78941h);
    }
}
