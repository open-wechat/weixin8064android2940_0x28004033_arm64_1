package com.tencent.mm.plugin.appbrand.ui;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.type.IPCVoid;

@ve0.a
/* loaded from: classes3.dex */
public class AppBrandUIDeclarePromptIPC implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        String[] strArrSplit;
        IPCDeclarePromptCallbackParam iPCDeclarePromptCallbackParam = (IPCDeclarePromptCallbackParam) obj;
        if (iPCDeclarePromptCallbackParam == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUIDeclarePromptIPC", "data == null", null);
            if (rVar != null) {
                rVar.a(new IPCVoid());
                return;
            }
            return;
        }
        Object[] objArr = new Object[3];
        int i16 = iPCDeclarePromptCallbackParam.f84205d;
        boolean z16 = false;
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Boolean.valueOf(iPCDeclarePromptCallbackParam.f84206e);
        boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String str = iPCDeclarePromptCallbackParam.f84207f;
        objArr[2] = str == null ? "" : str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandUIDeclarePromptIPC", "bizType:%s cancel:%s funcId:%s", objArr);
        if (i16 == 1) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_JD_ENTRANCE_DECLARE_CLICK_BOOLEAN_SYNC, Boolean.TRUE);
        } else if (i16 == 2 && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            rg0.j1.i();
            String str2 = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_MALL_THIRD_PARTY_DISCLAIMER_STRING, null);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str2) && (strArrSplit = str2.split(",")) != null && strArrSplit.length != 0) {
                int i17 = 0;
                while (true) {
                    if (i17 >= strArrSplit.length) {
                        break;
                    }
                    if (strArrSplit[i17].equals(str)) {
                        z16 = true;
                        break;
                    }
                    i17++;
                }
                if (z16) {
                    str = str2;
                } else {
                    str = str2 + "," + str;
                }
            }
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_MALL_THIRD_PARTY_DISCLAIMER_STRING, str);
        }
        if (rVar != null) {
            rVar.a(new IPCVoid());
        }
    }

    public static final class IPCDeclarePromptCallbackParam implements Parcelable {
        public static final Parcelable.Creator<IPCDeclarePromptCallbackParam> CREATOR = new w8();

        /* renamed from: d, reason: collision with root package name */
        public final int f84205d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f84206e;

        /* renamed from: f, reason: collision with root package name */
        public final String f84207f;

        public IPCDeclarePromptCallbackParam(int i16, boolean z16, String str) {
            this.f84205d = i16;
            this.f84206e = z16;
            this.f84207f = str;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeInt(this.f84205d);
            parcel.writeByte(this.f84206e ? (byte) 1 : (byte) 0);
            parcel.writeString(this.f84207f);
        }

        public IPCDeclarePromptCallbackParam(Parcel parcel) {
            this.f84205d = parcel.readInt();
            this.f84206e = parcel.readByte() != 0;
            this.f84207f = parcel.readString();
        }
    }
}
