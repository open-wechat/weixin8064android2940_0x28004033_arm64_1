package com.tencent.mm.plugin.ball.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import gi1.f;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class BallReportInfo implements Parcelable {
    public static final Parcelable.Creator<BallReportInfo> CREATOR = new f();

    /* renamed from: d */
    public int f87671d;

    /* renamed from: e */
    public int f87672e;

    /* renamed from: f */
    public int f87673f;

    /* renamed from: g */
    public String f87674g;

    /* renamed from: h */
    public String f87675h;

    /* renamed from: i */
    public String f87676i;

    /* renamed from: m */
    public int f87677m;

    /* renamed from: n */
    public int f87678n;

    /* renamed from: o */
    public String f87679o;

    /* renamed from: p */
    public String f87680p;

    /* renamed from: q */
    public int f87681q;

    public BallReportInfo(Parcel parcel) {
        this.f87671d = parcel.readInt();
        this.f87672e = parcel.readInt();
        this.f87673f = parcel.readInt();
        this.f87674g = parcel.readString();
        this.f87675h = parcel.readString();
        this.f87676i = parcel.readString();
        this.f87677m = parcel.readInt();
        this.f87679o = parcel.readString();
        this.f87680p = parcel.readString();
        this.f87681q = parcel.readInt();
        this.f87678n = parcel.readInt();
    }

    public static String a(int i16) {
        if (i16 == 1) {
            return "weapp";
        }
        if (i16 == 2) {
            return "webview";
        }
        if (i16 == 3) {
            return "wenote";
        }
        if (i16 == 4) {
            return "file";
        }
        if (i16 == 7) {
            return "weapp";
        }
        if (i16 == 8) {
            return "k1kVideo";
        }
        if (i16 == 9) {
            return "voip";
        }
        if (i16 == 17 || i16 == 19) {
            return "weapp";
        }
        if (i16 == 36) {
            return "ting";
        }
        if (i16 == 32) {
            return "finder";
        }
        if (i16 == 33) {
            return "weapp";
        }
        if (i16 == 39) {
            return "tingRadioChannel";
        }
        if (i16 == 40) {
            return "wxaBgAudio";
        }
        switch (i16) {
            case 21:
                return "live";
            case 22:
                return "finder";
            case 23:
                return "music";
            default:
                switch (i16) {
                    case 48:
                        return "live";
                    case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                    case 52:
                        return "finder";
                    case 50:
                        return "article";
                    case 51:
                        return "sessionImage";
                    case 53:
                        return "tingChatRoom";
                    default:
                        switch (i16) {
                            case 64:
                                return "tingMusic";
                            case 65:
                                return "bizAudio";
                            case 66:
                                return "quickPlayer";
                            case 67:
                                return "basicPlayer";
                            case 68:
                                return "standAlone";
                            default:
                                return "" + i16;
                        }
                }
        }
    }

    public static int b(int i16) {
        if (i16 == 1) {
            return 2;
        }
        if (i16 == 2) {
            return 1;
        }
        if (i16 == 16) {
            return 4;
        }
        if (i16 == 32) {
            return 5;
        }
        if (i16 == 64) {
            return 6;
        }
        if (i16 != 4096) {
            return (i16 == 32768 || i16 == 65536) ? 8 : 0;
        }
        return 3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "BallReportInfo{generateType=" + this.f87671d + ", generateScene=" + this.f87672e + ", bizScene=" + this.f87673f + ", bizId='" + this.f87674g + "', bizSubId='" + this.f87675h + "', bizName='" + this.f87676i + "', opType=" + this.f87677m + ", internal_sessionId='" + this.f87679o + "', internal_aggregationSessionId='" + this.f87680p + "', internal_taskOrder=" + this.f87681q + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f87671d);
        parcel.writeInt(this.f87672e);
        parcel.writeInt(this.f87673f);
        parcel.writeString(this.f87674g);
        parcel.writeString(this.f87675h);
        parcel.writeString(this.f87676i);
        parcel.writeInt(this.f87677m);
        parcel.writeString(this.f87679o);
        parcel.writeString(this.f87680p);
        parcel.writeInt(this.f87681q);
        parcel.writeInt(this.f87678n);
    }

    public BallReportInfo(JSONObject jSONObject) {
        this.f87679o = jSONObject.optString("r_internal_sessionId", null);
        this.f87680p = jSONObject.optString("r_internal_aggregationSessionId", null);
        this.f87681q = jSONObject.optInt("r_internal_taskOrder", 1);
    }
}
