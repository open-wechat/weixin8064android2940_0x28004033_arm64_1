package com.tencent.mm.pluginsdk.model.app;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class IPCInstallApp implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCInstallAppParam iPCInstallAppParam = (IPCInstallAppParam) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCInstallApp", "invoke()", null);
        int i16 = iPCInstallAppParam.f178574d;
        boolean z16 = iPCInstallAppParam.f178577g;
        if (i16 == 1) {
            o1.e(com.tencent.mm.sdk.platformtools.a3.f181960a, iPCInstallAppParam.f178575e, new g3(this, rVar), z16);
        } else if (i16 == 2) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            h3 h3Var = new h3(this, rVar);
            Intent intent = new Intent("android.intent.action.VIEW");
            com.tencent.mm.sdk.platformtools.i1.d(context, intent, iPCInstallAppParam.f178576f, "application/vnd.android.package-archive", false);
            intent.addFlags(268435456);
            o1.c(context, intent, h3Var, z16);
        }
    }

    public static final class IPCInstallAppParam implements Parcelable {
        public static final Parcelable.Creator<IPCInstallAppParam> CREATOR = new i3();

        /* renamed from: d, reason: collision with root package name */
        public final int f178574d;

        /* renamed from: e, reason: collision with root package name */
        public final String f178575e;

        /* renamed from: f, reason: collision with root package name */
        public final Uri f178576f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean f178577g;

        public IPCInstallAppParam(int i16, String str, Uri uri, boolean z16) {
            this.f178574d = i16;
            this.f178575e = str;
            this.f178576f = uri;
            this.f178577g = z16;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeInt(this.f178574d);
            parcel.writeString(this.f178575e);
            parcel.writeParcelable(this.f178576f, i16);
            parcel.writeByte(this.f178577g ? (byte) 1 : (byte) 0);
        }

        public IPCInstallAppParam(Parcel parcel) {
            this.f178574d = parcel.readInt();
            this.f178575e = parcel.readString();
            this.f178576f = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
            this.f178577g = parcel.readByte() != 0;
        }
    }
}
