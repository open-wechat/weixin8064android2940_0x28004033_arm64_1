package com.tencent.mm.plugin.wallet_core.utils;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"com/tencent/mm/plugin/wallet_core/utils/WCPaySessionInfoRecorder$JsApiPayInfo", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/wallet_core/utils/n0", "wallet-api_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class WCPaySessionInfoRecorder$JsApiPayInfo implements Parcelable {
    public static final n0 CREATOR = new n0(null);

    /* renamed from: d, reason: collision with root package name */
    public m0 f170804d;

    /* renamed from: e, reason: collision with root package name */
    public r0 f170805e;

    /* renamed from: f, reason: collision with root package name */
    public final p0 f170806f;

    /* renamed from: g, reason: collision with root package name */
    public final String f170807g;

    /* renamed from: h, reason: collision with root package name */
    public final String f170808h;

    /* renamed from: i, reason: collision with root package name */
    public final String f170809i;

    /* renamed from: m, reason: collision with root package name */
    public final String f170810m;

    public WCPaySessionInfoRecorder$JsApiPayInfo(m0 chatType, r0 sendType, p0 sessionType, String sessionName, String timelineObjId, String msgSvrId, String msgSendUserName) {
        kotlin.jvm.internal.o.g(chatType, "chatType");
        kotlin.jvm.internal.o.g(sendType, "sendType");
        kotlin.jvm.internal.o.g(sessionType, "sessionType");
        kotlin.jvm.internal.o.g(sessionName, "sessionName");
        kotlin.jvm.internal.o.g(timelineObjId, "timelineObjId");
        kotlin.jvm.internal.o.g(msgSvrId, "msgSvrId");
        kotlin.jvm.internal.o.g(msgSendUserName, "msgSendUserName");
        this.f170804d = chatType;
        this.f170805e = sendType;
        this.f170806f = sessionType;
        this.f170807g = sessionName;
        this.f170808h = timelineObjId;
        this.f170809i = msgSvrId;
        this.f170810m = msgSendUserName;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WCPaySessionInfoRecorder$JsApiPayInfo)) {
            return false;
        }
        WCPaySessionInfoRecorder$JsApiPayInfo wCPaySessionInfoRecorder$JsApiPayInfo = (WCPaySessionInfoRecorder$JsApiPayInfo) obj;
        return this.f170804d == wCPaySessionInfoRecorder$JsApiPayInfo.f170804d && this.f170805e == wCPaySessionInfoRecorder$JsApiPayInfo.f170805e && this.f170806f == wCPaySessionInfoRecorder$JsApiPayInfo.f170806f && kotlin.jvm.internal.o.b(this.f170807g, wCPaySessionInfoRecorder$JsApiPayInfo.f170807g) && kotlin.jvm.internal.o.b(this.f170808h, wCPaySessionInfoRecorder$JsApiPayInfo.f170808h) && kotlin.jvm.internal.o.b(this.f170809i, wCPaySessionInfoRecorder$JsApiPayInfo.f170809i) && kotlin.jvm.internal.o.b(this.f170810m, wCPaySessionInfoRecorder$JsApiPayInfo.f170810m);
    }

    public int hashCode() {
        return (((((((((((this.f170804d.hashCode() * 31) + this.f170805e.hashCode()) * 31) + this.f170806f.hashCode()) * 31) + this.f170807g.hashCode()) * 31) + this.f170808h.hashCode()) * 31) + this.f170809i.hashCode()) * 31) + this.f170810m.hashCode();
    }

    public String toString() {
        return "JsApiPayInfo(chatType=" + this.f170804d + ", sendType=" + this.f170805e + ", sessionType=" + this.f170806f + ", sessionName=" + this.f170807g + ", timelineObjId=" + this.f170808h + ", msgSvrId=" + this.f170809i + ", msgSendUserName=" + this.f170810m + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeInt(this.f170804d.f170905d);
        dest.writeInt(this.f170805e.f170947d);
        dest.writeInt(this.f170806f.f170931d);
        dest.writeString(this.f170807g);
        dest.writeString(this.f170808h);
        dest.writeString(this.f170809i);
        dest.writeString(this.f170810m);
    }

    public WCPaySessionInfoRecorder$JsApiPayInfo(String str, String str2, int i16, String str3, String str4) {
        this(m0.f170895e.a(str), r0.f170942e.a(str2), p0.f170927e.a(i16), str3 == null ? "" : str3, "", str4 == null ? "" : str4, str2 == null ? "" : str2);
    }

    public WCPaySessionInfoRecorder$JsApiPayInfo(String str, String str2) {
        this(m0.f170895e.b(str), r0.f170942e.a(str), p0.f170928f, "", "", "", "");
    }
}
