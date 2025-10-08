package com.tencent.mm.plugin.appbrand.jsapi.offlinevoice;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.i;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import g61.e;

/* loaded from: classes8.dex */
public class IPCSetCurrentPaySpeech implements i<IPCSetCurrentPaySpeechParam, Bundle> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        String str;
        IPCSetCurrentPaySpeechParam iPCSetCurrentPaySpeechParam = (IPCSetCurrentPaySpeechParam) obj;
        Bundle bundle = new Bundle();
        if (x8.K0(iPCSetCurrentPaySpeechParam.f77600d)) {
            m2.e("MicroMsg.OfflineVoice.IPCSetCurrentPaySpeech", "fail:dialectPackId is null", null);
            if (rVar != null) {
                bundle.putString("IPCResultInfo", "fail:dialectPackId is null");
                rVar.a(bundle);
                return;
            }
            return;
        }
        boolean z16 = iPCSetCurrentPaySpeechParam.f77603g;
        Boolean boolValueOf = Boolean.valueOf(z16);
        String str2 = iPCSetCurrentPaySpeechParam.f77600d;
        String str3 = iPCSetCurrentPaySpeechParam.f77604h;
        String str4 = iPCSetCurrentPaySpeechParam.f77602f;
        String str5 = iPCSetCurrentPaySpeechParam.f77605i;
        m2.j("MicroMsg.OfflineVoice.IPCSetCurrentPaySpeech", "data.dialectPackId: %s,data.md5Sum:%s ,data.tempFileAbsolutePath :%s ,data.isOnlyDownload:%s \uff0cdata.version: %s", str2, str3, str4, boolValueOf, str5);
        if (x8.K0(str4)) {
            m2.j("MicroMsg.OfflineVoice.IPCSetCurrentPaySpeech", "tempFileAbsolutePath == null", null);
        } else {
            if (x8.K0(str3) || !str3.equalsIgnoreCase(w6.q(str4))) {
                m2.e("MicroMsg.OfflineVoice.IPCSetCurrentPaySpeech", "fail:md5Sum:%s", Boolean.valueOf(x8.K0(str3)));
                if (rVar != null) {
                    bundle.putString("IPCResultInfo", "fail:md5Sum is null or md5Sum is not euqal tempFileAbsolutePath MD5");
                    rVar.a(bundle);
                    return;
                }
                return;
            }
            String str6 = e.f236186c;
            w6.v(str6);
            String str7 = str6 + str2 + ".pos";
            if (w6.k(str7)) {
                m2.j("MicroMsg.OfflineVoice.IPCSetCurrentPaySpeech", " has this voice resource file before \uff0cfirst delete exist file", null);
                w6.h(str7);
            }
            w6.c(str4, str7);
            e.b().e(str2, str7, str3, str5);
            m2.j("MicroMsg.OfflineVoice.IPCSetCurrentPaySpeech", "copyFile to %s %s", str7, str3);
        }
        boolean z17 = false;
        if (z16) {
            m2.j("MicroMsg.OfflineVoice.IPCSetCurrentPaySpeech", "isOnlyDownload:%s", Boolean.valueOf(z16));
            str = "isOnlyDownload is true, dont reset source";
        } else if (!x8.K0(iPCSetCurrentPaySpeechParam.f77601e)) {
            e.b();
            e.f(str2);
            str = "data.tempFilePath is not null\uff0cdata.dialectPackId is " + str2 + ", set source";
        } else if (x8.D0(str2, "0")) {
            e.b();
            String string = e.a().getString(str2, "");
            if (x8.K0(string) || !w6.k(string)) {
                str = "isOnlyDownload is false , data.tempFilePath is null\u3001data.dialectPackId = " + str2 + "\uff0cdont have this resource , set defaylt resource";
            } else {
                str = "isOnlyDownload is false , data.tempFilePath is null\u3001data.dialectPackId = " + str2 + "\uff0cset resource";
            }
            e.b();
            e.f(str2);
        } else {
            e.b();
            String string2 = e.a().getString(str2, "");
            if (x8.K0(string2) || !w6.k(string2)) {
                Object[] objArr = new Object[2];
                objArr[0] = string2 == null ? "null" : string2;
                z17 = true;
                objArr[1] = Boolean.valueOf(w6.k(string2));
                m2.e("MicroMsg.OfflineVoice.IPCSetCurrentPaySpeech", "resPath:%s %s", objArr);
                str = "isOnlyDownload is false , data.tempFilePath is null\u3001data.dialectPackId =" + str2 + "\uff0cdont have this resource";
            } else {
                e.b();
                e.f(str2);
                str = "isOnlyDownload is false , data.tempFilePath is null\u3001data.dialectPackId = " + str2 + "\uff0cset resource";
            }
        }
        if (rVar != null) {
            if (z17) {
                bundle.putString("IPCResultInfo", "fail:" + str);
                rVar.a(bundle);
                return;
            }
            bundle.putString("IPCResultInfo", "ok:" + str);
            rVar.a(bundle);
        }
    }

    public static final class IPCSetCurrentPaySpeechParam implements Parcelable {
        public static final Parcelable.Creator<IPCSetCurrentPaySpeechParam> CREATOR = new a();

        /* renamed from: d, reason: collision with root package name */
        public final String f77600d;

        /* renamed from: e, reason: collision with root package name */
        public final String f77601e;

        /* renamed from: f, reason: collision with root package name */
        public final String f77602f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean f77603g;

        /* renamed from: h, reason: collision with root package name */
        public final String f77604h;

        /* renamed from: i, reason: collision with root package name */
        public final String f77605i;

        public IPCSetCurrentPaySpeechParam(String str, String str2, String str3, boolean z16, String str4, String str5) {
            this.f77600d = str;
            this.f77601e = str2;
            this.f77602f = str3;
            this.f77603g = z16;
            this.f77604h = str4;
            this.f77605i = str5;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f77600d);
            parcel.writeString(this.f77601e);
            parcel.writeString(this.f77602f);
            parcel.writeByte(this.f77603g ? (byte) 1 : (byte) 0);
            parcel.writeString(this.f77604h);
            parcel.writeString(this.f77605i);
        }

        public IPCSetCurrentPaySpeechParam(Parcel parcel) {
            this.f77600d = parcel.readString();
            this.f77601e = parcel.readString();
            this.f77602f = parcel.readString();
            this.f77603g = parcel.readByte() != 0;
            this.f77604h = parcel.readString();
            this.f77605i = parcel.readString();
        }
    }
}
