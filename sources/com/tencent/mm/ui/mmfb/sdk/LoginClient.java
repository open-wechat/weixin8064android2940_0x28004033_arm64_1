package com.tencent.mm.ui.mmfb.sdk;

import android.app.Activity;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes10.dex */
public class LoginClient implements Parcelable {
    public static final Parcelable.Creator<LoginClient> CREATOR = new u();

    /* renamed from: d */
    public final LoginMethodHandler[] f196026d;

    /* renamed from: e */
    public final int f196027e;

    /* renamed from: f */
    public final Activity f196028f;

    /* renamed from: g */
    public final Request f196029g;

    /* renamed from: h */
    public final Map f196030h;

    /* renamed from: i */
    public final Map f196031i;

    public static class Result implements Parcelable {
        public static final Parcelable.Creator<Result> CREATOR = new w();

        /* renamed from: d */
        public final x f196041d;

        /* renamed from: e */
        public final AccessToken f196042e;

        /* renamed from: f */
        public final String f196043f;

        /* renamed from: g */
        public final String f196044g;

        /* renamed from: h */
        public final Request f196045h;

        /* renamed from: i */
        public final Map f196046i;

        /* renamed from: m */
        public final Map f196047m;

        public Result(Parcel parcel, u uVar) {
            this.f196041d = x.valueOf(parcel.readString());
            this.f196042e = (AccessToken) parcel.readParcelable(AccessToken.class.getClassLoader());
            this.f196043f = parcel.readString();
            this.f196044g = parcel.readString();
            this.f196045h = (Request) parcel.readParcelable(Request.class.getClassLoader());
            this.f196046i = CustomTabLoginMethodHandler.b(parcel);
            this.f196047m = CustomTabLoginMethodHandler.b(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f196041d.name());
            parcel.writeParcelable(this.f196042e, i16);
            parcel.writeString(this.f196043f);
            parcel.writeString(this.f196044g);
            parcel.writeParcelable(this.f196045h, i16);
            LoginMethodHandler.a(parcel, this.f196046i);
            LoginMethodHandler.a(parcel, this.f196047m);
        }
    }

    public LoginClient(Activity activity) {
        this.f196027e = -1;
        this.f196028f = activity;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeParcelableArray(this.f196026d, i16);
        parcel.writeInt(this.f196027e);
        parcel.writeParcelable(this.f196029g, i16);
        LoginMethodHandler.a(parcel, this.f196030h);
        LoginMethodHandler.a(parcel, this.f196031i);
    }

    public LoginClient(Parcel parcel) {
        this.f196027e = -1;
        Parcelable[] parcelableArray = parcel.readParcelableArray(LoginMethodHandler.class.getClassLoader());
        this.f196026d = new LoginMethodHandler[parcelableArray.length];
        for (int i16 = 0; i16 < parcelableArray.length; i16++) {
            LoginMethodHandler[] loginMethodHandlerArr = this.f196026d;
            LoginMethodHandler loginMethodHandler = (LoginMethodHandler) parcelableArray[i16];
            loginMethodHandlerArr[i16] = loginMethodHandler;
            if (loginMethodHandler.f196049e == null) {
                loginMethodHandler.f196049e = this;
            } else {
                throw new RuntimeException("Can't set LoginClient if it is already set.");
            }
        }
        this.f196027e = parcel.readInt();
        this.f196029g = (Request) parcel.readParcelable(Request.class.getClassLoader());
        this.f196030h = CustomTabLoginMethodHandler.b(parcel);
        this.f196031i = CustomTabLoginMethodHandler.b(parcel);
    }

    public static class Request implements Parcelable {
        public static final Parcelable.Creator<Request> CREATOR = new v();

        /* renamed from: d */
        public final t f196032d;

        /* renamed from: e */
        public final Set f196033e;

        /* renamed from: f */
        public final g f196034f;

        /* renamed from: g */
        public final String f196035g;

        /* renamed from: h */
        public final String f196036h;

        /* renamed from: i */
        public boolean f196037i;

        /* renamed from: m */
        public final String f196038m;

        /* renamed from: n */
        public final String f196039n;

        /* renamed from: o */
        public final String f196040o;

        public Request(t tVar, Set set, g gVar, String str, String str2, String str3) {
            this.f196037i = false;
            this.f196032d = tVar;
            this.f196033e = set == null ? new HashSet() : set;
            this.f196034f = gVar;
            this.f196039n = str;
            this.f196035g = str2;
            this.f196036h = str3;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            t tVar = this.f196032d;
            parcel.writeString(tVar != null ? tVar.name() : null);
            parcel.writeStringList(new ArrayList(this.f196033e));
            g gVar = this.f196034f;
            parcel.writeString(gVar != null ? gVar.name() : null);
            parcel.writeString(this.f196035g);
            parcel.writeString(this.f196036h);
            parcel.writeByte(this.f196037i ? (byte) 1 : (byte) 0);
            parcel.writeString(this.f196038m);
            parcel.writeString(this.f196039n);
            parcel.writeString(this.f196040o);
        }

        public Request(Parcel parcel, u uVar) {
            this.f196037i = false;
            String string = parcel.readString();
            this.f196032d = string != null ? t.valueOf(string) : null;
            ArrayList arrayList = new ArrayList();
            parcel.readStringList(arrayList);
            this.f196033e = new HashSet(arrayList);
            String string2 = parcel.readString();
            this.f196034f = string2 != null ? g.valueOf(string2) : null;
            this.f196035g = parcel.readString();
            this.f196036h = parcel.readString();
            this.f196037i = parcel.readByte() != 0;
            this.f196038m = parcel.readString();
            this.f196039n = parcel.readString();
            this.f196040o = parcel.readString();
        }
    }
}
