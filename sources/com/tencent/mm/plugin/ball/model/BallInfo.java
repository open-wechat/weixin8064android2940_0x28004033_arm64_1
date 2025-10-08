package com.tencent.mm.plugin.ball.model;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.google.android.gms.stats.CodePackage;
import com.google.android.gms.stats.netstats.NetstatsParserPatterns;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import gi1.d;
import gi1.e;
import java.util.Iterator;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class BallInfo implements Parcelable {
    public static final Parcelable.Creator<BallInfo> CREATOR = new gi1.c();
    public long A;
    public long B;
    public long C;
    public long D;
    public long E;
    public boolean F;
    public Bundle G;
    public int H;
    public boolean I;

    /* renamed from: J */
    public boolean f87633J;
    public boolean K;
    public boolean L;
    public final BallReportInfo M;
    public d N;
    public boolean P;

    /* renamed from: d */
    public int f87634d;

    /* renamed from: e */
    public int f87635e;

    /* renamed from: f */
    public int f87636f;

    /* renamed from: g */
    public String f87637g;

    /* renamed from: h */
    public View f87638h;

    /* renamed from: i */
    public Point f87639i;

    /* renamed from: m */
    public View f87640m;

    /* renamed from: n */
    public int f87641n;

    /* renamed from: o */
    public final BallButtonInfo f87642o;

    /* renamed from: p */
    public final BallBlurInfo f87643p;

    /* renamed from: q */
    public final BallCollapseInfo f87644q;

    /* renamed from: r */
    public String f87645r;

    /* renamed from: s */
    public boolean f87646s;

    /* renamed from: t */
    public boolean f87647t;

    /* renamed from: u */
    public int f87648u;

    /* renamed from: v */
    public Drawable f87649v;

    /* renamed from: w */
    public Drawable f87650w;

    /* renamed from: x */
    public String f87651x;

    /* renamed from: y */
    public String f87652y;

    /* renamed from: z */
    public String f87653z;

    /* loaded from: classes8.dex */
    public static class BallBlurInfo implements Parcelable {
        public static final Parcelable.Creator<BallBlurInfo> CREATOR = new a();

        /* renamed from: d */
        public String f87654d;

        /* renamed from: e */
        public Bitmap f87655e;

        /* renamed from: f */
        public Integer f87656f;

        public BallBlurInfo(Parcel parcel) {
            this.f87654d = parcel.readString();
            this.f87655e = (Bitmap) parcel.readParcelable(Bitmap.class.getClassLoader());
            if (parcel.readByte() == 0) {
                this.f87656f = null;
            } else {
                this.f87656f = Integer.valueOf(parcel.readInt());
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof BallBlurInfo)) {
                return false;
            }
            BallBlurInfo ballBlurInfo = (BallBlurInfo) obj;
            return Objects.equals(ballBlurInfo.f87654d, this.f87654d) && this.f87655e == ballBlurInfo.f87655e;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f87654d);
            parcel.writeParcelable(this.f87655e, i16);
            if (this.f87656f == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.f87656f.intValue());
            }
        }
    }

    public BallInfo(int i16, String str, JSONObject jSONObject) {
        this.f87636f = 0;
        this.f87639i = null;
        this.f87642o = new BallButtonInfo();
        this.f87643p = new BallBlurInfo();
        this.f87644q = new BallCollapseInfo();
        this.f87646s = true;
        this.f87647t = true;
        this.f87648u = -1;
        this.f87649v = null;
        this.f87650w = null;
        this.A = -2147483648L;
        this.B = 0L;
        this.C = 0L;
        this.D = 0L;
        this.E = 0L;
        this.F = false;
        this.G = new Bundle();
        this.H = 0;
        this.I = false;
        this.f87633J = false;
        this.K = true;
        this.L = false;
        this.N = null;
        this.P = false;
        this.f87634d = i16;
        this.f87637g = str;
        this.M = jSONObject == null ? new BallReportInfo() : new BallReportInfo(jSONObject);
        this.f87635e = i16;
    }

    public static JSONObject a(BallInfo ballInfo) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", ballInfo.f87634d);
            jSONObject.put("groupType", ballInfo.f87636f);
            jSONObject.put(DownloadInfo.CONTENTTYPE, ballInfo.f87635e);
            jSONObject.put("key", ballInfo.f87637g);
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, ballInfo.f87651x);
            jSONObject.put("desc", ballInfo.f87652y);
            jSONObject.put("tag", ballInfo.f87653z);
            jSONObject.put("progress", ballInfo.A);
            jSONObject.put("icon", ballInfo.f87645r);
            jSONObject.put("iconResId", ballInfo.f87648u);
            jSONObject.put("state", ballInfo.H);
            jSONObject.put("activeTime", ballInfo.B);
            jSONObject.put("createTime", ballInfo.C);
            jSONObject.put("passive", ballInfo.I);
            jSONObject.put("hidden", ballInfo.f87633J);
            jSONObject.put("canClick", ballInfo.K);
            jSONObject.put("extra", b(ballInfo.G));
            BallReportInfo ballReportInfo = ballInfo.M;
            ballReportInfo.getClass();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("r_internal_sessionId", ballReportInfo.f87679o);
                jSONObject2.put("r_internal_aggregationSessionId", ballReportInfo.f87680p);
                jSONObject2.put("r_internal_taskOrder", ballReportInfo.f87681q);
            } catch (JSONException unused) {
            }
            jSONObject.put("reportInfo", jSONObject2);
            return jSONObject;
        } catch (Exception e16) {
            m2.n("MicroMsg.BallInfo", e16, "convertBallInfoToJSONObject fail, exception:%s", e16);
            return null;
        }
    }

    public static JSONObject b(Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (bundle != null) {
            try {
                if (!bundle.isEmpty()) {
                    for (String str : bundle.keySet()) {
                        jSONObject.put(str, new e(bundle.get(str)));
                    }
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.BallInfo", e16, "convertBallInfoToJSONObject fail, exception:%s", e16);
            }
        }
        return jSONObject;
    }

    public static BallInfo c(JSONObject jSONObject) {
        try {
            BallInfo ballInfo = new BallInfo(jSONObject.getInt("type"), jSONObject.getString("key"), jSONObject.optJSONObject("reportInfo"));
            ballInfo.f87636f = jSONObject.optInt("groupType");
            ballInfo.f87635e = jSONObject.optInt(DownloadInfo.CONTENTTYPE, 0);
            ballInfo.f87633J = jSONObject.optBoolean("hidden", false);
            ballInfo.K = jSONObject.optBoolean("canClick", true);
            ballInfo.I = jSONObject.optBoolean("passive", false);
            ballInfo.H = jSONObject.optInt("state", 0);
            ballInfo.f87645r = jSONObject.optString("icon");
            ballInfo.f87648u = jSONObject.optInt("iconResId", -1);
            ballInfo.f87651x = jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            ballInfo.f87652y = jSONObject.optString("desc");
            ballInfo.f87653z = jSONObject.optString("tag");
            ballInfo.A = jSONObject.optLong("progress");
            ballInfo.B = jSONObject.optLong("activeTime", 0L);
            ballInfo.C = jSONObject.optLong("createTime", 0L);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extra");
            Bundle bundle = new Bundle();
            if (jSONObjectOptJSONObject != null) {
                try {
                    if (jSONObjectOptJSONObject.length() > 0) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            e.a(bundle, next, jSONObjectOptJSONObject.getJSONObject(next));
                        }
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.BallInfo", e16, "convertJSONObjectToBundle fail, exception:%s", e16);
                }
            }
            ballInfo.G = bundle;
            return ballInfo;
        } catch (Exception e17) {
            m2.n("MicroMsg.BallInfo", e17, "convertJSONObjectToBallInfo fail, exception:%s", e17);
            return null;
        }
    }

    public final synchronized void d() {
        if (this.G == null) {
            this.G = new Bundle();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        return String.format("%s#%s", Integer.valueOf(this.f87634d), this.f87637g);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BallInfo)) {
            return false;
        }
        BallInfo ballInfo = (BallInfo) obj;
        return this.f87634d == ballInfo.f87634d && this.f87636f == ballInfo.f87636f && !x8.K0(this.f87637g) && !x8.K0(ballInfo.f87637g) && this.f87637g.equals(ballInfo.f87637g);
    }

    public synchronized int f(String str, int i16) {
        if (!i(str)) {
            return i16;
        }
        return this.G.getInt(str, i16);
    }

    public synchronized String g(String str, String str2) {
        if (!i(str)) {
            return str2;
        }
        return this.G.getString(str, str2);
    }

    public String h() {
        int i16 = this.f87634d;
        if (i16 == 57) {
            return "SEARCH";
        }
        switch (i16) {
            case 0:
                return NetstatsParserPatterns.TYPE_BOTH_PATTERN;
            case 1:
                return "APPBRAND";
            case 2:
                return "WEBPAGE";
            case 3:
                return "FAV";
            case 4:
                return "FILES";
            case 5:
                return "LUGGAGE";
            case 6:
                return "MUSIC";
            case 7:
                return CodePackage.LOCATION;
            case 8:
                return "TOPSTORY_VIDEO";
            case 9:
                return "VOIP";
            default:
                switch (i16) {
                    case 16:
                        return "GAME_DOWNLOAD";
                    case 17:
                        return "APPBRAND_VOIP";
                    case 18:
                        return "AUDIO_OF_VIDEO_BACKGROUND_PLAY";
                    case 19:
                        return "APPBRAND_VOIP_1V1";
                    case 20:
                        return "MESSAGE";
                    case 21:
                        return "LIVE";
                    case 22:
                        return "FINDER_MEGA_VIDEO";
                    case 23:
                        return "MUSIC_PLAYER";
                    case 24:
                        return "FESTIVAL_LIVE";
                    case 25:
                        return "REPAIRER";
                    default:
                        switch (i16) {
                            case 32:
                                return "FINDER_FEED";
                            case 33:
                                return "APPBRAND_BLUETOOTH";
                            case 34:
                                return "LIVE_REPLAY";
                            case 35:
                                return "LIVE_CHATTING";
                            case 36:
                                return "TING";
                            case 37:
                                return "REPAIRER_MONITOR";
                            default:
                                switch (i16) {
                                    case 39:
                                        return "TING_RADIO_CHANNEL";
                                    case 40:
                                        return "APPBRAND_VIDEO_BACKGROUND_PLAY";
                                    case 41:
                                        return "VOICE_BACK_PLAY";
                                    default:
                                        switch (i16) {
                                            case 50:
                                                return "MP_WEBPAGE";
                                            case 51:
                                                return "MSG_PIC";
                                            case 52:
                                                return "FINDER_AUDIO";
                                            case 53:
                                                return "TING_CHATROOM_CHANNEL";
                                            case 54:
                                                return "LITEAPP";
                                            case 55:
                                                return "ASK";
                                            default:
                                                switch (i16) {
                                                    case 64:
                                                        return "TING_MUSIC";
                                                    case 65:
                                                        return "BIZ_AUDIO";
                                                    case 66:
                                                        return "TING_QUICK_PLAYER";
                                                    case 67:
                                                        return "TING_BASIC_PLAYER";
                                                    case 68:
                                                        return "TING_STAND_ALONE";
                                                    default:
                                                        return "Unknown";
                                                }
                                        }
                                }
                        }
                }
        }
    }

    public synchronized boolean i(String str) {
        if (this.G == null || x8.K0(str)) {
            return false;
        }
        return this.G.containsKey(str);
    }

    public synchronized void l(String str, int i16) {
        if (!x8.K0(str)) {
            d();
            this.G.putInt(str, i16);
        }
    }

    public synchronized void m(String str, String str2) {
        if (!x8.K0(str)) {
            d();
            this.G.putString(str, str2);
        }
    }

    public synchronized void n(BallInfo ballInfo) {
        int i16;
        Point point;
        if (ballInfo != null) {
            this.f87645r = ballInfo.f87645r;
            this.f87648u = ballInfo.f87648u;
            this.f87651x = ballInfo.f87651x;
            this.f87652y = ballInfo.f87652y;
            this.f87653z = ballInfo.f87653z;
            this.A = ballInfo.A;
            this.G = ballInfo.G;
            this.H = ballInfo.H;
            this.I = ballInfo.I;
            this.f87649v = ballInfo.f87649v;
            this.f87650w = ballInfo.f87650w;
            this.f87635e = ballInfo.f87635e;
            if (this.f87634d == 40) {
                View view = ballInfo.f87638h;
                if (view != null) {
                    this.f87638h = view;
                }
                if (this.f87639i == null && (point = ballInfo.f87639i) != null) {
                    this.f87639i = point;
                }
                if (this.f87641n == 0 && (i16 = ballInfo.f87641n) != 0) {
                    this.f87641n = i16;
                }
            } else {
                this.f87638h = ballInfo.f87638h;
                this.f87639i = ballInfo.f87639i;
                this.f87641n = ballInfo.f87641n;
            }
            this.f87642o.a(ballInfo.f87642o);
            BallBlurInfo ballBlurInfo = this.f87643p;
            BallBlurInfo ballBlurInfo2 = ballInfo.f87643p;
            ballBlurInfo.getClass();
            ballBlurInfo.f87654d = ballBlurInfo2.f87654d;
            ballBlurInfo.f87655e = ballBlurInfo2.f87655e;
            ballBlurInfo.f87656f = ballBlurInfo2.f87656f;
            BallCollapseInfo ballCollapseInfo = this.f87644q;
            BallCollapseInfo ballCollapseInfo2 = ballInfo.f87644q;
            ballCollapseInfo.getClass();
            ballCollapseInfo.f87669d = ballCollapseInfo2.f87669d;
            ballCollapseInfo.f87670e = ballCollapseInfo2.f87670e;
            o(ballInfo.M);
        }
    }

    public final void o(BallReportInfo ballReportInfo) {
        String str = ballReportInfo.f87674g;
        BallReportInfo ballReportInfo2 = this.M;
        ballReportInfo2.f87674g = str;
        ballReportInfo2.f87676i = ballReportInfo.f87676i;
        ballReportInfo2.f87675h = ballReportInfo.f87675h;
        ballReportInfo2.f87673f = ballReportInfo.f87673f;
        ballReportInfo2.f87672e = ballReportInfo.f87672e;
        ballReportInfo2.f87671d = ballReportInfo.f87671d;
        ballReportInfo2.f87677m = ballReportInfo.f87677m;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("BallInfo{type=");
        sb6.append(this.f87634d);
        sb6.append(", groupType=");
        sb6.append(this.f87636f);
        sb6.append(", key='");
        sb6.append(this.f87637g);
        sb6.append("', contentType='");
        sb6.append(this.f87635e);
        sb6.append("', customView=");
        View view = this.f87638h;
        sb6.append(view != null ? view.getClass().getSimpleName() : null);
        sb6.append(", customViewSize=");
        sb6.append(this.f87639i);
        sb6.append(", passive=");
        sb6.append(this.I);
        sb6.append(", hidden=");
        sb6.append(this.f87633J);
        sb6.append(", isPlaying=");
        sb6.append(this.f87642o.f87657d);
        sb6.append(", name='");
        sb6.append(this.f87651x);
        sb6.append("', state=");
        sb6.append(this.H);
        sb6.append('}');
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        try {
            parcel.writeInt(this.f87634d);
            parcel.writeInt(this.f87636f);
            parcel.writeString(this.f87637g);
            parcel.writeString(this.f87645r);
            parcel.writeInt(this.f87648u);
            parcel.writeString(this.f87651x);
            parcel.writeString(this.f87652y);
            parcel.writeString(this.f87653z);
            parcel.writeLong(this.A);
            Bundle bundle = this.G;
            if (bundle == null) {
                bundle = new Bundle();
            }
            parcel.writeBundle(bundle);
            parcel.writeInt(this.H);
            int i17 = 1;
            parcel.writeInt(this.I ? 1 : 0);
            parcel.writeInt(this.f87633J ? 1 : 0);
            if (!this.K) {
                i17 = 0;
            }
            parcel.writeInt(i17);
            parcel.writeParcelable(this.M, i16);
            parcel.writeInt(this.f87635e);
            parcel.writeParcelable(this.f87642o, i16);
            parcel.writeParcelable(this.f87643p, i16);
            parcel.writeParcelable(this.f87644q, i16);
        } catch (Exception e16) {
            m2.n("MicroMsg.BallInfo", e16, "writeToParcel fail, exception:%s", e16);
        }
    }

    /* loaded from: classes9.dex */
    public static class BallCollapseInfo implements Parcelable {
        public static final Parcelable.Creator<BallCollapseInfo> CREATOR = new c();

        /* renamed from: d */
        public boolean f87669d;

        /* renamed from: e */
        public long f87670e;

        public BallCollapseInfo() {
            this.f87669d = false;
            this.f87670e = 0L;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeByte(this.f87669d ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f87670e);
        }

        public BallCollapseInfo(Parcel parcel) {
            this.f87669d = false;
            this.f87670e = 0L;
            this.f87669d = parcel.readByte() != 0;
            this.f87670e = parcel.readLong();
        }
    }

    /* loaded from: classes12.dex */
    public static class BallButtonInfo implements Parcelable {
        public static final Parcelable.Creator<BallButtonInfo> CREATOR = new b();

        /* renamed from: d */
        public boolean f87657d;

        /* renamed from: e */
        public boolean f87658e;

        /* renamed from: f */
        public boolean f87659f;

        /* renamed from: g */
        public int f87660g;

        /* renamed from: h */
        public boolean f87661h;

        /* renamed from: i */
        public boolean f87662i;

        /* renamed from: m */
        public int f87663m;

        /* renamed from: n */
        public boolean f87664n;

        /* renamed from: o */
        public boolean f87665o;

        /* renamed from: p */
        public boolean f87666p;

        /* renamed from: q */
        public boolean f87667q;

        /* renamed from: r */
        public boolean f87668r;

        public BallButtonInfo() {
            this.f87657d = true;
            this.f87658e = true;
            this.f87659f = true;
            this.f87660g = -1;
            this.f87661h = true;
            this.f87662i = true;
            this.f87663m = -1;
            this.f87664n = false;
            this.f87665o = true;
            this.f87666p = true;
            this.f87667q = true;
            this.f87668r = false;
        }

        public void a(BallButtonInfo ballButtonInfo) {
            this.f87657d = ballButtonInfo.f87657d;
            this.f87658e = ballButtonInfo.f87658e;
            this.f87659f = ballButtonInfo.f87659f;
            this.f87660g = ballButtonInfo.f87660g;
            this.f87661h = ballButtonInfo.f87661h;
            this.f87662i = ballButtonInfo.f87662i;
            this.f87663m = ballButtonInfo.f87663m;
            this.f87664n = ballButtonInfo.f87664n;
            this.f87665o = ballButtonInfo.f87665o;
            this.f87666p = ballButtonInfo.f87666p;
            this.f87667q = ballButtonInfo.f87667q;
            this.f87668r = ballButtonInfo.f87668r;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeByte(this.f87657d ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f87658e ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f87659f ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.f87660g);
            parcel.writeByte(this.f87661h ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f87662i ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.f87663m);
            parcel.writeByte(this.f87664n ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f87665o ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f87666p ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f87667q ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f87668r ? (byte) 1 : (byte) 0);
        }

        public BallButtonInfo(Parcel parcel) {
            this.f87657d = true;
            this.f87658e = true;
            this.f87659f = true;
            this.f87660g = -1;
            this.f87661h = true;
            this.f87662i = true;
            this.f87663m = -1;
            this.f87664n = false;
            this.f87665o = true;
            this.f87666p = true;
            this.f87667q = true;
            this.f87668r = false;
            this.f87657d = parcel.readByte() != 0;
            this.f87658e = parcel.readByte() != 0;
            this.f87659f = parcel.readByte() != 0;
            this.f87660g = parcel.readInt();
            this.f87661h = parcel.readByte() != 0;
            this.f87662i = parcel.readByte() != 0;
            this.f87663m = parcel.readInt();
            this.f87664n = parcel.readByte() != 0;
            this.f87665o = parcel.readByte() != 0;
            this.f87666p = parcel.readByte() != 0;
            this.f87667q = parcel.readByte() != 0;
            this.f87668r = parcel.readByte() != 0;
        }
    }

    public BallInfo(Parcel parcel) {
        this.f87636f = 0;
        this.f87639i = null;
        this.f87642o = new BallButtonInfo();
        this.f87643p = new BallBlurInfo();
        this.f87644q = new BallCollapseInfo();
        this.f87646s = true;
        this.f87647t = true;
        this.f87648u = -1;
        this.f87649v = null;
        this.f87650w = null;
        this.A = -2147483648L;
        this.B = 0L;
        this.C = 0L;
        this.D = 0L;
        this.E = 0L;
        this.F = false;
        this.G = new Bundle();
        this.H = 0;
        this.I = false;
        this.f87633J = false;
        this.K = true;
        this.L = false;
        this.N = null;
        this.P = false;
        try {
            this.f87634d = parcel.readInt();
            this.f87636f = parcel.readInt();
            this.f87637g = parcel.readString();
            this.f87645r = parcel.readString();
            this.f87648u = parcel.readInt();
            this.f87651x = parcel.readString();
            this.f87652y = parcel.readString();
            this.f87653z = parcel.readString();
            this.A = parcel.readLong();
            this.G = parcel.readBundle(getClass().getClassLoader());
            this.H = parcel.readInt();
            this.I = parcel.readInt() == 1;
            this.f87633J = parcel.readInt() == 1;
            this.K = parcel.readInt() == 1;
            BallReportInfo ballReportInfo = (BallReportInfo) parcel.readParcelable(getClass().getClassLoader());
            if (ballReportInfo == null) {
                ballReportInfo = new BallReportInfo();
            }
            this.M = ballReportInfo;
            this.f87635e = parcel.readInt();
            BallButtonInfo ballButtonInfo = (BallButtonInfo) parcel.readParcelable(getClass().getClassLoader());
            if (ballButtonInfo == null) {
                ballButtonInfo = new BallButtonInfo();
            }
            this.f87642o = ballButtonInfo;
            BallBlurInfo ballBlurInfo = (BallBlurInfo) parcel.readParcelable(getClass().getClassLoader());
            if (ballBlurInfo == null) {
                ballBlurInfo = new BallBlurInfo();
            }
            this.f87643p = ballBlurInfo;
            BallCollapseInfo ballCollapseInfo = (BallCollapseInfo) parcel.readParcelable(getClass().getClassLoader());
            if (ballCollapseInfo == null) {
                ballCollapseInfo = new BallCollapseInfo();
            }
            this.f87644q = ballCollapseInfo;
        } catch (Exception e16) {
            m2.n("MicroMsg.BallInfo", e16, "readFromParcel fail, exception:%s", e16);
        }
    }
}
