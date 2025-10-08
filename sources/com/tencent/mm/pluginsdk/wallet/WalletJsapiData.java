package com.tencent.mm.pluginsdk.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.os.ResultReceiver;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import java.util.Map;
import mq4.y;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class WalletJsapiData implements Parcelable {
    public static final Parcelable.Creator<WalletJsapiData> CREATOR = new y();
    public int A;
    public final String B;
    public final int C;
    public final String D;
    public final String E;
    public String F;
    public boolean G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public int f181668J;
    public int K;
    public int L;
    public String M;
    public String N;
    public String P;
    public String Q;
    public String R;
    public final String S;
    public Map T;
    public String U;
    public ResultReceiver V;

    /* renamed from: d, reason: collision with root package name */
    public String f181669d;

    /* renamed from: e, reason: collision with root package name */
    public final String f181670e;

    /* renamed from: f, reason: collision with root package name */
    public String f181671f;

    /* renamed from: g, reason: collision with root package name */
    public String f181672g;

    /* renamed from: h, reason: collision with root package name */
    public String f181673h;

    /* renamed from: i, reason: collision with root package name */
    public String f181674i;

    /* renamed from: m, reason: collision with root package name */
    public final String f181675m;

    /* renamed from: n, reason: collision with root package name */
    public final int f181676n;

    /* renamed from: o, reason: collision with root package name */
    public final int f181677o;

    /* renamed from: p, reason: collision with root package name */
    public String f181678p;

    /* renamed from: q, reason: collision with root package name */
    public String f181679q;

    /* renamed from: r, reason: collision with root package name */
    public final String f181680r;

    /* renamed from: s, reason: collision with root package name */
    public final String f181681s;

    /* renamed from: t, reason: collision with root package name */
    public int f181682t;

    /* renamed from: u, reason: collision with root package name */
    public int f181683u;

    /* renamed from: v, reason: collision with root package name */
    public int f181684v;

    /* renamed from: w, reason: collision with root package name */
    public int f181685w;

    /* renamed from: x, reason: collision with root package name */
    public int f181686x;

    /* renamed from: y, reason: collision with root package name */
    public String f181687y;

    /* renamed from: z, reason: collision with root package name */
    public int f181688z;

    public WalletJsapiData() {
        this.A = 0;
        this.C = 0;
        this.P = "";
        this.S = "";
    }

    public static int a(int i16, int i17) {
        int i18 = (i16 == 1000 || i16 == 1018 || i16 == 1017 || i16 == 1033) ? 0 : i16 == 1019 ? 1 : i16 == 1010 ? 5 : (i16 == 1007 || i16 == 1008) ? 6 : i16 == 1009 ? 7 : (i16 == 1035 || i16 == 1020) ? 8 : (i16 == 1011 || i16 == 1047 || i16 == 1025) ? 12 : (i16 == 1012 || i16 == 1032 || i16 == 1048 || i16 == 1050) ? 13 : (i16 == 1005 || i16 == 1027 || i16 == 1042 || i16 == 1006) ? 15 : (i16 == 1024 || i16 == 1021) ? 16 : (i16 == 1029 || i16 == 1028) ? 23 : (i16 == 1013 || i16 == 1031 || i16 == 1049) ? 24 : (i16 == 1001 || i16 == 1003) ? 25 : (i16 == 1045 || i16 == 1046) ? 26 : i16 == 1022 ? 27 : i16 == 1023 ? 28 : i16 == 1026 ? 29 : i16 == 1039 ? 30 : (i16 == 1034 || i16 == 1060) ? 31 : (i16 == 1014 || i16 == 1043 || i16 == 1044 || i16 == 1036 || i16 == 1346) ? 32 : i16;
        m2.j("MicroMsg.WalletJsapiData", "parsePayChannelByScene, scene: %s, rawScene: %s, resultChannel: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        return i18;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f181669d);
        parcel.writeString(this.f181670e);
        parcel.writeString(this.f181671f);
        parcel.writeString(this.f181672g);
        parcel.writeString(this.f181673h);
        parcel.writeString(this.f181674i);
        parcel.writeString(this.f181675m);
        parcel.writeInt(this.f181676n);
        parcel.writeInt(this.f181677o);
        parcel.writeString(this.f181678p);
        parcel.writeString(this.f181679q);
        parcel.writeString(this.f181680r);
        parcel.writeString(this.f181681s);
        parcel.writeInt(this.f181682t);
        parcel.writeInt(this.f181683u);
        parcel.writeInt(this.f181684v);
        parcel.writeInt(this.f181685w);
        parcel.writeInt(this.f181686x);
        parcel.writeString(this.f181687y);
        parcel.writeInt(this.A);
        parcel.writeString(this.B);
        parcel.writeInt(this.C);
        parcel.writeString(this.D);
        parcel.writeString(this.E);
        parcel.writeString(this.F);
        parcel.writeInt(this.f181688z);
        parcel.writeInt(this.G ? 1 : 0);
        parcel.writeString(this.U);
        Map map = this.T;
        if (map != null) {
            parcel.writeInt(map.size());
            for (Map.Entry entry : this.T.entrySet()) {
                parcel.writeString((String) entry.getKey());
                parcel.writeString((String) entry.getValue());
            }
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.H);
        parcel.writeString(this.I);
        parcel.writeInt(this.f181668J);
        if (this.V != null) {
            parcel.writeString("PAY_SUCCESS_AHEAD_CALLBACK_RESULT_RECEIVER_MAGIC_WORD");
            this.V.writeToParcel(parcel, i16);
        } else {
            parcel.writeString(null);
        }
        parcel.writeInt(this.K);
        parcel.writeInt(this.L);
        parcel.writeString(this.M);
        parcel.writeString(this.N);
        parcel.writeString(this.P);
        parcel.writeString(this.Q);
        parcel.writeString(this.R);
        parcel.writeString(this.S);
    }

    public WalletJsapiData(Map map) {
        this.A = 0;
        this.C = 0;
        this.P = "";
        this.S = "";
        this.f181669d = (String) map.get("appId");
        this.f181670e = (String) map.get("partnerId");
        this.f181671f = (String) map.get("signType");
        this.f181672g = (String) map.get("nonceStr");
        this.f181673h = (String) map.get("timeStamp");
        this.f181674i = (String) map.get("package");
        this.f181675m = (String) map.get("reqKey");
        this.f181676n = x8.O((String) map.get("payScene"), 1);
        this.f181677o = x8.O((String) map.get("businessScene"), 1);
        this.f181678p = (String) map.get("paySign");
        this.f181680r = (String) map.get("url");
        this.f181681s = (String) map.get("src_username");
        int iO = x8.O((String) map.get(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 0);
        this.f181682t = iO;
        if (iO == 0) {
            this.f181682t = x8.O((String) map.get("pay_scene"), 0);
        }
        this.f181684v = x8.O((String) map.get("pay_channel"), 0);
        this.f181685w = x8.O((String) map.get("pay_code_scene"), 0);
        String str = (String) map.get("ext_info");
        this.f181687y = str == null ? "" : str;
        String str2 = (String) map.get("token");
        this.B = str2 == null ? "" : str2;
        String str3 = (String) map.get("result_jump_mode");
        this.C = x8.O(str3 == null ? "0" : str3, 0);
        String str4 = (String) map.get("key_appbrand_from_path");
        this.D = str4 == null ? "" : str4;
        String str5 = (String) map.get("key_appbrand_from_username");
        this.E = str5 == null ? "" : str5;
        String str6 = (String) map.get("key_appbrand_from_scene");
        this.F = str6 == null ? "" : str6;
        this.f181668J = x8.O((String) map.get("key_chat_type"), 0);
        this.K = x8.O((String) map.get("key_send_type"), 0);
        this.L = x8.O((String) map.get("key_qrcode_session_type"), 0);
        String str7 = (String) map.get("key_qrcode_session_name");
        this.M = str7 == null ? "" : str7;
        String str8 = (String) map.get("key_qrcode_timeline_objid");
        this.N = str8 == null ? "" : str8;
        String str9 = (String) map.get("is_select_payment");
        this.S = str9 != null ? str9 : "";
    }

    public WalletJsapiData(JSONObject jSONObject) {
        this.A = 0;
        this.C = 0;
        this.P = "";
        this.S = "";
        this.f181669d = jSONObject.optString("appId");
        this.f181670e = jSONObject.optString("partnerId");
        this.f181671f = jSONObject.optString("signType");
        this.f181672g = jSONObject.optString("nonceStr");
        this.f181673h = jSONObject.optString("timeStamp");
        this.f181674i = jSONObject.optString("package");
        this.f181675m = jSONObject.optString("reqKey");
        this.f181676n = jSONObject.optInt("payScene", 1);
        this.f181677o = jSONObject.optInt("businessScene", 1);
        this.f181678p = jSONObject.optString("paySign");
        this.f181679q = jSONObject.optString("cookie");
        this.f181680r = jSONObject.optString("url");
        this.f181681s = jSONObject.optString("src_username");
        int iOptInt = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        this.f181682t = iOptInt;
        if (iOptInt == 0) {
            this.f181682t = jSONObject.optInt("pay_scene", 0);
        }
        this.f181684v = jSONObject.optInt("pay_channel", 0);
        this.f181685w = jSONObject.optInt("pay_code_scene", 0);
        this.f181687y = jSONObject.optString("ext_info", "");
        this.B = jSONObject.optString("token", "");
        this.C = x8.O(jSONObject.optString("result_jump_mode", "0"), 0);
        this.A = jSONObject.optInt("pay_for_wallet_type", 0);
        String strOptString = jSONObject.optString("key_appbrand_from_path");
        this.D = strOptString == null ? "" : strOptString;
        String strOptString2 = jSONObject.optString("key_appbrand_from_username");
        this.E = strOptString2 == null ? "" : strOptString2;
        String strOptString3 = jSONObject.optString("key_appbrand_from_scene");
        this.F = strOptString3 == null ? "" : strOptString3;
        this.G = jSONObject.optBoolean("key_joint_pay", false);
        this.f181668J = jSONObject.optInt("key_chat_type", 0);
        this.K = jSONObject.optInt("key_send_type", 0);
        this.L = jSONObject.optInt("key_qrcode_session_type", 0);
        this.M = jSONObject.optString("key_qrcode_session_name", "");
        this.N = jSONObject.optString("key_qrcode_timeline_objid", "");
        this.Q = jSONObject.optString("key_qrcode_msg_send_user", "");
        this.R = jSONObject.optString("key_qrcode_msg_svrid", "");
        this.S = jSONObject.optString("is_select_payment");
    }

    public WalletJsapiData(Parcel parcel) {
        this.A = 0;
        this.C = 0;
        this.P = "";
        this.S = "";
        this.f181669d = parcel.readString();
        this.f181670e = parcel.readString();
        this.f181671f = parcel.readString();
        this.f181672g = parcel.readString();
        this.f181673h = parcel.readString();
        this.f181674i = parcel.readString();
        this.f181675m = parcel.readString();
        this.f181676n = parcel.readInt();
        this.f181677o = parcel.readInt();
        this.f181678p = parcel.readString();
        this.f181679q = parcel.readString();
        this.f181680r = parcel.readString();
        this.f181681s = parcel.readString();
        this.f181682t = parcel.readInt();
        this.f181683u = parcel.readInt();
        this.f181684v = parcel.readInt();
        this.f181685w = parcel.readInt();
        this.f181686x = parcel.readInt();
        this.f181687y = parcel.readString();
        this.A = parcel.readInt();
        this.B = parcel.readString();
        this.C = parcel.readInt();
        this.D = parcel.readString();
        this.E = parcel.readString();
        this.F = parcel.readString();
        this.f181688z = parcel.readInt();
        this.G = parcel.readInt() == 1;
        this.U = parcel.readString();
        int i16 = parcel.readInt();
        if (i16 > 0) {
            this.T = new HashMap();
            for (int i17 = 0; i17 < i16; i17++) {
                this.T.put(parcel.readString(), parcel.readString());
            }
        }
        this.H = parcel.readString();
        this.I = parcel.readString();
        this.f181668J = parcel.readInt();
        if ("PAY_SUCCESS_AHEAD_CALLBACK_RESULT_RECEIVER_MAGIC_WORD".equals(parcel.readString())) {
            this.V = ResultReceiver.CREATOR.createFromParcel(parcel);
        }
        this.K = parcel.readInt();
        this.L = parcel.readInt();
        this.M = parcel.readString();
        this.N = parcel.readString();
        this.P = parcel.readString();
        this.Q = parcel.readString();
        this.R = parcel.readString();
        this.S = parcel.readString();
    }
}
