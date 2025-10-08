package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import wq4.ri6;
import wq4.si6;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/auth/entity/MMUserAvatarInfo;", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/auth/entity/t", "MMUserAvatarItem", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MMUserAvatarInfo implements Parcelable {
    public static final t CREATOR = new t(null);

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f74999d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f75000e;

    /* renamed from: f, reason: collision with root package name */
    public final int f75001f;

    /* renamed from: g, reason: collision with root package name */
    public final int f75002g;

    /* renamed from: h, reason: collision with root package name */
    public final String f75003h;

    /* renamed from: i, reason: collision with root package name */
    public final String f75004i;

    /* renamed from: m, reason: collision with root package name */
    public final String f75005m;

    /* renamed from: n, reason: collision with root package name */
    public final String f75006n;

    /* renamed from: o, reason: collision with root package name */
    public final String f75007o;

    /* renamed from: p, reason: collision with root package name */
    public final String f75008p;

    /* renamed from: q, reason: collision with root package name */
    public final String f75009q;

    public MMUserAvatarInfo(Parcel in6) {
        kotlin.jvm.internal.o.g(in6, "in");
        this.f74999d = new ArrayList();
        ArrayList arrayList = in6.readArrayList(MMUserAvatarItem.class.getClassLoader());
        this.f74999d = arrayList == null ? new ArrayList() : arrayList;
        this.f75000e = in6.readByte() != 0;
        this.f75001f = in6.readInt();
        this.f75002g = in6.readInt();
        this.f75003h = in6.readString();
        this.f75004i = in6.readString();
        this.f75005m = in6.readString();
        this.f75006n = in6.readString();
        this.f75007o = in6.readString();
        this.f75008p = in6.readString();
        this.f75009q = in6.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeList(this.f74999d);
        dest.writeByte(this.f75000e ? (byte) 1 : (byte) 0);
        dest.writeInt(this.f75001f);
        dest.writeInt(this.f75002g);
        dest.writeString(this.f75003h);
        dest.writeString(this.f75004i);
        dest.writeString(this.f75005m);
        dest.writeString(this.f75006n);
        dest.writeString(this.f75007o);
        dest.writeString(this.f75008p);
        dest.writeString(this.f75009q);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/auth/entity/MMUserAvatarInfo$MMUserAvatarItem;", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/auth/entity/u", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
    public static final class MMUserAvatarItem implements Parcelable {
        public static final u CREATOR = new u(null);

        /* renamed from: d, reason: collision with root package name */
        public final int f75010d;

        /* renamed from: e, reason: collision with root package name */
        public final String f75011e;

        /* renamed from: f, reason: collision with root package name */
        public final String f75012f;

        /* renamed from: g, reason: collision with root package name */
        public final String f75013g;

        public MMUserAvatarItem(Parcel in6) {
            kotlin.jvm.internal.o.g(in6, "in");
            this.f75011e = "";
            this.f75012f = "";
            this.f75010d = in6.readInt();
            this.f75011e = String.valueOf(in6.readString());
            this.f75012f = String.valueOf(in6.readString());
            this.f75013g = in6.readString();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int i16) {
            kotlin.jvm.internal.o.g(dest, "dest");
            dest.writeInt(this.f75010d);
            dest.writeString(this.f75011e);
            dest.writeString(this.f75012f);
            dest.writeString(this.f75013g);
        }

        public MMUserAvatarItem(si6 item) {
            kotlin.jvm.internal.o.g(item, "item");
            this.f75011e = "";
            this.f75012f = "";
            this.f75010d = item.f409891d;
            String nickname = item.f409892e;
            kotlin.jvm.internal.o.f(nickname, "nickname");
            this.f75011e = nickname;
            String avatarurl = item.f409893f;
            kotlin.jvm.internal.o.f(avatarurl, "avatarurl");
            this.f75012f = avatarurl;
            this.f75013g = item.f409894g;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MMUserAvatarInfo(ri6 avatar_info) {
        this(avatar_info, "", "", "");
        kotlin.jvm.internal.o.g(avatar_info, "avatar_info");
    }

    public MMUserAvatarInfo(ri6 avatar_info, String str, String str2, String str3) {
        kotlin.jvm.internal.o.g(avatar_info, "avatar_info");
        this.f74999d = new ArrayList();
        Iterator it = avatar_info.f409084d.iterator();
        while (it.hasNext()) {
            si6 si6Var = (si6) it.next();
            ArrayList arrayList = this.f74999d;
            kotlin.jvm.internal.o.d(arrayList);
            kotlin.jvm.internal.o.d(si6Var);
            arrayList.add(new MMUserAvatarItem(si6Var));
        }
        this.f75000e = avatar_info.f409085e;
        this.f75001f = avatar_info.f409086f;
        this.f75002g = avatar_info.f409087g;
        this.f75003h = avatar_info.f409088h;
        this.f75004i = avatar_info.f409089i;
        this.f75005m = avatar_info.f409090m;
        this.f75006n = avatar_info.f409091n;
        this.f75007o = str2 == null ? "" : str2;
        this.f75008p = str == null ? "" : str;
        this.f75009q = str3 == null ? "" : str3;
    }
}
