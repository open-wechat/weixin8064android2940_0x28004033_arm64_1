package com.tencent.mm.plugin.game.ui.chat_tab;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.model.LocalHalfScreen;
import com.tencent.mm.plugin.game.model.LocalJumpInfo;
import com.tencent.mm.plugin.game.model.LocalTabCornerSetting;
import com.tencent.mm.plugin.game.model.WeAppJumpInfo;
import com.tencent.mm.plugin.game.ui.LiteAppGameTabUI;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import vv2.c6;
import vv2.f3;
import vv2.i3;
import vv2.l5;
import vv2.m5;
import vv2.n5;
import vv2.o5;
import vv2.p3;
import vv2.p5;
import vv2.q5;
import vv2.r5;

/* loaded from: classes6.dex */
public class GameTabData2 implements Parcelable {
    public static final Parcelable.Creator<GameTabData2> CREATOR = new j0();

    /* renamed from: i */
    public static final String f132711i = "{\n        \"TabList\": [\n            {\n                \"Key\": \"home\",\n                \"Title\": \"\u9996\u9875\",\n                \"IconUrl\": \"https://mmgame.qpic.cn/image/4f72b9a4850edcba7ff71688b17233b8224fcc357e2357c9c09f74efc5fbb32c\",\n                \"SelectedIconUrl\": \"https://mmgame.qpic.cn/image/783ef37d09913c102b1647db4eefdce9823ed1351b850fcaf30650eec844cf82\",\n                \"DarkModeIconUrl\": \"https://mmgame.qpic.cn/image/b18f15fb59987306a116b4c04929e10cfe08da24ba2d3467043ae3b0a68cc598\",\n                \"DarkModeSelectedIconUrl\": \"https://mmgame.qpic.cn/image/783ef37d09913c102b1647db4eefdce9823ed1351b850fcaf30650eec844cf82\",\n                \"Type\": 2,\n                \"JumpUrl\": \"https://" + w9.a(R.string.fxy) + "/cgi-bin/h5/static/contentcenter/feeds.html?wechat_pkgid=contentcenter_feeds&abt=59&ssid=901\"\n            },\n            {\n                \"Key\": \"gameindex\",\n                \"Title\": \"\u6e38\u620f\",\n                \"IconUrl\": \"https://mmgame.qpic.cn/image/3379a7e14dacfc6c9eea1cc3bce1abc681634348b2d10cb741402f0a7afe1b99\",\n                \"SelectedIconUrl\": \"https://mmgame.qpic.cn/image/d517ee0b80e2025c8e84c4247275ff9b52e8729c661b49556dc20cfbf717ef5a\",\n                \"DarkModeIconUrl\": \"https://mmgame.qpic.cn/image/e257a6c0d7dd13a2ec717ec5d370871f8624fed7fcf8bd0c9d3a29dee6d01d97\",\n                \"DarkModeSelectedIconUrl\": \"https://mmgame.qpic.cn/image/d517ee0b80e2025c8e84c4247275ff9b52e8729c661b49556dc20cfbf717ef5a\",\n                \"Type\": 2,\n                \"JumpUrl\": \"https://" + w9.a(R.string.fxy) + "/cgi-bin/h5/static/contentcenter/game.html?wechat_pkgid=contentcenter_game&ssid=901\"\n            },\n            {\n                \"Key\": \"community\",\n                \"Title\": \"\u6e38\u620f\u5708\",\n                \"IconUrl\": \"https://mmgame.qpic.cn/image/090cb63e719dd5dee494f493d4dc7c767293046c8c37c3d620f3c426a4292806\",\n                \"SelectedIconUrl\": \"https://mmgame.qpic.cn/image/d78d45d5a0ff85d3fa7ef3012301b21e899408c71c9039ed0b7f32884033e329\",\n                \"DarkModeIconUrl\": \"https://mmgame.qpic.cn/image/3eea6be7fecf862137602860126a710860466bcb39f19a51d89664147c71aa3d\",\n                \"DarkModeSelectedIconUrl\": \"https://mmgame.qpic.cn/image/d78d45d5a0ff85d3fa7ef3012301b21e899408c71c9039ed0b7f32884033e329\",\n                \"Type\": 2,\n                \"JumpUrl\": \"https://" + w9.a(R.string.fxy) + "/cgi-bin/h5/static/appcenter/community.html?wechat_pkgid=appcenter_community&ssid=901\"\n            },\n            {\n                \"Key\": \"chat\",\n                \"Title\": \"\u6d88\u606f\",\n                \"IconUrl\": \"https://mmgame.qpic.cn/image/70b7e084e27150c4e606618d72b3afd1c474039fead8dadabf5a3438159d3cd5\",\n                \"SelectedIconUrl\": \"https://mmgame.qpic.cn/image/52ed44d8619a56364c712245b5426e4aed54091754fc174503f9114fb98d3256\",\n                \"DarkModeIconUrl\": \"https://mmgame.qpic.cn/image/6c4e9abf2c66d9b10e7a8a446a7285c89d0e577a6183eb222708d0cb9fc33bf3\",\n                \"DarkModeSelectedIconUrl\": \"https://mmgame.qpic.cn/image/52ed44d8619a56364c712245b5426e4aed54091754fc174503f9114fb98d3256\",\n                \"Type\": 1\n            }\n        ],\n        \"DefaultTab\": {\n            \"Key\": \"home\"\n        }\n    }";

    /* renamed from: d */
    public k0 f132712d;

    /* renamed from: e */
    public String f132713e;

    /* renamed from: f */
    public String f132714f;

    /* renamed from: g */
    public String f132715g;

    /* renamed from: h */
    public i3 f132716h;

    public GameTabData2() {
        this.f132712d = new k0(this);
    }

    public static boolean c(GameTabData2 gameTabData2, l5 l5Var) {
        String str;
        if (l5Var != null) {
            LinkedList linkedList = l5Var.f386596d;
            if (!x8.L0(linkedList)) {
                gameTabData2.f132716h = l5Var.f386600h;
                gameTabData2.f132714f = l5Var.f386598f;
                gameTabData2.f132715g = l5Var.f386599g;
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    TabItem tabItem = new TabItem((r5) it.next());
                    if (!x8.K0(tabItem.f132717d)) {
                        gameTabData2.f132712d.put(tabItem.f132717d, tabItem);
                    }
                }
                if (gameTabData2.f132712d.size() == 0) {
                    return false;
                }
                n5 n5Var = l5Var.f386597e;
                String str2 = "";
                if (n5Var == null || (str = n5Var.f386643d) == null) {
                    str = "";
                }
                if (gameTabData2.f132712d.containsKey(str)) {
                    gameTabData2.f132713e = str;
                    return true;
                }
                try {
                    str2 = (String) ((Map.Entry) gameTabData2.f132712d.entrySet().iterator().next()).getKey();
                } catch (Exception unused) {
                }
                gameTabData2.f132713e = str2;
                return true;
            }
        }
        return false;
    }

    public static boolean d(GameTabData2 gameTabData2, JSONObject jSONObject) throws JSONException {
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("TabList");
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                TabItem tabItem = new TabItem(jSONArray.optJSONObject(i16));
                if (!x8.K0(tabItem.f132717d)) {
                    gameTabData2.f132712d.put(tabItem.f132717d, tabItem);
                }
            }
            if (gameTabData2.f132712d.size() != 0) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("DefaultTab");
                String str = "";
                String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("Key") : "";
                if (gameTabData2.f132712d.containsKey(strOptString)) {
                    gameTabData2.f132713e = strOptString;
                    return true;
                }
                try {
                    str = (String) ((Map.Entry) gameTabData2.f132712d.entrySet().iterator().next()).getKey();
                } catch (Exception unused) {
                }
                gameTabData2.f132713e = str;
                return true;
            }
        } catch (JSONException unused2) {
        }
        return false;
    }

    public List a() {
        ArrayList arrayList = new ArrayList();
        k0 k0Var = this.f132712d;
        if (k0Var != null) {
            arrayList.addAll(k0Var.values());
        }
        return arrayList;
    }

    public String b() {
        for (V v16 : this.f132712d.values()) {
            if (v16.f132727q == 1) {
                return v16.f132717d;
            }
        }
        return "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (V v16 : this.f132712d.values()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("Key", v16.f132717d);
                jSONObject.put("Title", v16.f132718e);
                jSONObject.put("JumpUrl", v16.f132728r);
                String str = this.f132713e;
                boolean z16 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                if (str.equalsIgnoreCase(v16.f132717d)) {
                    jSONObject.put("isDefaultTab", 1);
                } else {
                    jSONObject.put("isDefaultTab", 0);
                }
            } catch (JSONException unused) {
            }
            jSONArray.put(jSONObject);
        }
        return jSONArray.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        byte[] byteArray;
        parcel.writeInt(this.f132712d.size());
        Iterator it = this.f132712d.entrySet().iterator();
        while (it.hasNext()) {
            parcel.writeParcelable((Parcelable) ((Map.Entry) it.next()).getValue(), i16);
        }
        parcel.writeString(this.f132713e);
        parcel.writeString(this.f132714f);
        parcel.writeString(this.f132715g);
        try {
            i3 i3Var = this.f132716h;
            if (i3Var == null || (byteArray = i3Var.toByteArray()) == null || byteArray.length <= 0) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(byteArray.length);
                parcel.writeByteArray(byteArray);
            }
        } catch (Exception unused) {
        }
    }

    public static class TabItemWeapp implements Parcelable {
        public static final Parcelable.Creator<TabItemWeapp> CREATOR = new o0();

        /* renamed from: d */
        public String f132744d;

        /* renamed from: e */
        public String f132745e;

        public TabItemWeapp(p5 p5Var) {
            if (p5Var == null) {
                return;
            }
            this.f132744d = p5Var.f386680d;
            this.f132745e = p5Var.f386681e;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f132744d);
            parcel.writeString(this.f132745e);
        }

        public TabItemWeapp(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.f132744d = jSONObject.optString("AppId");
            this.f132745e = jSONObject.optString("Path");
        }

        public TabItemWeapp(Parcel parcel, j0 j0Var) {
            this.f132744d = parcel.readString();
            this.f132745e = parcel.readString();
        }
    }

    public GameTabData2(Parcel parcel, j0 j0Var) {
        int i16 = parcel.readInt();
        if (this.f132712d == null) {
            this.f132712d = new k0(this);
        }
        for (int i17 = 0; i17 < i16; i17++) {
            TabItem tabItem = (TabItem) parcel.readParcelable(TabItem.class.getClassLoader());
            if (tabItem != null) {
                this.f132712d.put(tabItem.f132717d, tabItem);
            }
        }
        this.f132713e = parcel.readString();
        this.f132714f = parcel.readString();
        this.f132715g = parcel.readString();
        try {
            int i18 = parcel.readInt();
            if (i18 > 0) {
                this.f132716h = new i3();
                byte[] bArr = new byte[i18];
                parcel.readByteArray(bArr);
                this.f132716h.parseFrom(bArr);
            }
        } catch (Exception e16) {
            this.f132716h = null;
            m2.n("MicroMsg.GameTabData2", e16, "parse jsApiResponse exception", new Object[0]);
        }
    }

    public static class TabItemReport implements Parcelable {
        public static final Parcelable.Creator<TabItemReport> CREATOR = new n0();

        /* renamed from: d */
        public int f132741d;

        /* renamed from: e */
        public int f132742e;

        /* renamed from: f */
        public String f132743f;

        public TabItemReport(q5 q5Var) {
            if (q5Var == null) {
                return;
            }
            this.f132741d = q5Var.f386704d;
            this.f132742e = q5Var.f386705e;
            this.f132743f = q5Var.f386706f;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeInt(this.f132741d);
            parcel.writeInt(this.f132742e);
            parcel.writeString(this.f132743f);
        }

        public TabItemReport(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.f132741d = jSONObject.optInt("AreaId");
            this.f132742e = jSONObject.optInt("PositionId");
            this.f132743f = jSONObject.optString("ExternInfo");
        }

        public TabItemReport(Parcel parcel, j0 j0Var) {
            this.f132741d = parcel.readInt();
            this.f132742e = parcel.readInt();
            this.f132743f = parcel.readString();
        }
    }

    public static class TabItemLiteApp implements Parcelable {
        public static final Parcelable.Creator<TabItemLiteApp> CREATOR = new m0();

        /* renamed from: d */
        public String f132737d;

        /* renamed from: e */
        public String f132738e;

        /* renamed from: f */
        public String f132739f;

        /* renamed from: g */
        public String f132740g;

        public TabItemLiteApp(o5 o5Var) {
            if (o5Var == null) {
                return;
            }
            this.f132737d = o5Var.f386659d;
            this.f132738e = o5Var.f386660e;
            this.f132739f = o5Var.f386661f;
            this.f132740g = o5Var.f386662g;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeString(this.f132737d);
            parcel.writeString(this.f132738e);
            parcel.writeString(this.f132739f);
            parcel.writeString(this.f132740g);
        }

        public TabItemLiteApp(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.f132737d = jSONObject.optString("AppId");
            this.f132738e = jSONObject.optString("Path");
            this.f132739f = jSONObject.optString("Query");
            this.f132740g = jSONObject.optString("PkgId");
        }

        public TabItemLiteApp(Parcel parcel, j0 j0Var) {
            this.f132737d = parcel.readString();
            this.f132738e = parcel.readString();
            this.f132739f = parcel.readString();
            this.f132740g = parcel.readString();
        }
    }

    public static class TabItem implements Parcelable {
        public static final Parcelable.Creator<TabItem> CREATOR = new l0();
        public int A;
        public int B;
        public boolean C;
        public int D;
        public boolean E;
        public List F;
        public boolean G;

        /* renamed from: d */
        public String f132717d;

        /* renamed from: e */
        public String f132718e;

        /* renamed from: f */
        public String f132719f;

        /* renamed from: g */
        public String f132720g;

        /* renamed from: h */
        public String f132721h;

        /* renamed from: i */
        public String f132722i;

        /* renamed from: m */
        public String f132723m;

        /* renamed from: n */
        public String f132724n;

        /* renamed from: o */
        public String f132725o;

        /* renamed from: p */
        public String f132726p;

        /* renamed from: q */
        public int f132727q;

        /* renamed from: r */
        public String f132728r;

        /* renamed from: s */
        public TabItemWeapp f132729s;

        /* renamed from: t */
        public TabItemReport f132730t;

        /* renamed from: u */
        public boolean f132731u;

        /* renamed from: v */
        public int f132732v;

        /* renamed from: w */
        public boolean f132733w;

        /* renamed from: x */
        public int f132734x;

        /* renamed from: y */
        public TabItemLiteApp f132735y;

        /* renamed from: z */
        public String f132736z;

        public TabItem(r5 r5Var) {
            LocalJumpInfo localJumpInfo;
            this.B = 0;
            this.C = false;
            this.D = 0;
            this.E = false;
            this.G = false;
            if (r5Var == null) {
                return;
            }
            this.f132717d = r5Var.f386727d;
            this.f132718e = r5Var.f386728e;
            this.f132719f = r5Var.f386729f;
            this.f132720g = r5Var.f386730g;
            this.f132721h = r5Var.f386731h;
            this.f132722i = r5Var.f386732i;
            this.f132723m = r5Var.f386733m;
            this.f132724n = r5Var.f386734n;
            this.f132725o = r5Var.f386735o;
            this.f132726p = r5Var.f386736p;
            this.f132727q = r5Var.f386737q;
            this.f132728r = r5Var.f386738r;
            this.f132729s = new TabItemWeapp(r5Var.f386739s);
            this.f132730t = new TabItemReport(r5Var.f386740t);
            this.f132731u = r5Var.f386741u;
            this.f132732v = r5Var.f386742v;
            this.f132733w = r5Var.f386745y;
            this.f132734x = r5Var.f386746z;
            this.f132735y = new TabItemLiteApp(r5Var.A);
            LinkedList linkedList = r5Var.f386744x;
            WeAppJumpInfo weAppJumpInfo = null;
            if (x8.L0(linkedList)) {
                this.F = null;
            } else {
                this.F = new ArrayList();
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    m5 m5Var = (m5) it.next();
                    List list = this.F;
                    kotlin.jvm.internal.o.g(m5Var, "<this>");
                    String str = m5Var.f386619d;
                    String str2 = m5Var.f386625m;
                    String str3 = m5Var.f386621f;
                    p3 p3Var = m5Var.f386624i;
                    if (p3Var != null) {
                        int i16 = p3Var.f386675d;
                        String str4 = p3Var.f386676e;
                        c6 c6Var = p3Var.f386677f;
                        WeAppJumpInfo weAppJumpInfo2 = c6Var != null ? new WeAppJumpInfo(c6Var.f386320d, c6Var.f386321e) : weAppJumpInfo;
                        f3 f3Var = p3Var.f386678g;
                        localJumpInfo = new LocalJumpInfo(i16, str4, weAppJumpInfo2, f3Var != null ? new LocalHalfScreen(f3Var.f386389d, f3Var.f386390e, f3Var.f386391f) : null);
                    } else {
                        localJumpInfo = null;
                    }
                    list.add(new LocalTabCornerSetting(str, str2, str3, localJumpInfo));
                    weAppJumpInfo = null;
                }
            }
            this.G = r5Var.B;
            a();
        }

        public final void a() {
            int i16 = this.f132727q;
            if (i16 == 1) {
                Long lValueOf = Long.valueOf(x8.r1((Long) rg0.j1.u().d().m(y2.USERINFO_GAME_CHAT_ROOM_ENABLE_LONG, 0L)));
                m2.j("MicroMsg.GameTabData2", "forceChatRoomEnable:%b", Boolean.valueOf(lValueOf.longValue() != 0 && Math.abs(x8.H1(lValueOf.longValue())) < 172800));
                this.f132736z = ChatRoomTabUI.class.getName();
                this.E = true;
                return;
            }
            if (i16 != 2) {
                if (i16 != 4) {
                    this.f132736z = "";
                    return;
                } else {
                    this.f132736z = LiteAppGameTabUI.class.getName();
                    return;
                }
            }
            if (t3.a()) {
                this.f132736z = MMGameWebTabUI.class.getName();
            } else {
                this.f132736z = GameWebTabUI.class.getName();
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            LocalTabCornerSetting[] localTabCornerSettingArr;
            parcel.writeString(this.f132717d);
            parcel.writeString(this.f132718e);
            parcel.writeString(this.f132719f);
            parcel.writeString(this.f132720g);
            parcel.writeString(this.f132721h);
            parcel.writeString(this.f132722i);
            parcel.writeString(this.f132723m);
            parcel.writeString(this.f132724n);
            parcel.writeString(this.f132725o);
            parcel.writeString(this.f132726p);
            parcel.writeInt(this.f132727q);
            parcel.writeString(this.f132728r);
            parcel.writeParcelable(this.f132729s, i16);
            parcel.writeParcelable(this.f132730t, i16);
            parcel.writeByte(this.f132731u ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.f132732v);
            parcel.writeByte(this.f132733w ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.f132734x);
            parcel.writeParcelable(this.f132735y, i16);
            parcel.writeString(this.f132736z);
            parcel.writeInt(this.A);
            parcel.writeByte(this.E ? (byte) 1 : (byte) 0);
            if (Build.VERSION.SDK_INT >= 29) {
                parcel.writeParcelableList(this.F, i16);
            } else {
                if (x8.L0(this.F)) {
                    localTabCornerSettingArr = null;
                } else {
                    localTabCornerSettingArr = new LocalTabCornerSetting[this.F.size()];
                    this.F.toArray(localTabCornerSettingArr);
                }
                parcel.writeParcelableArray(localTabCornerSettingArr, i16);
            }
            parcel.writeByte(this.G ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.C ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.D);
        }

        public TabItem(JSONObject jSONObject) {
            this.B = 0;
            this.C = false;
            this.D = 0;
            this.E = false;
            this.G = false;
            if (jSONObject == null) {
                return;
            }
            this.f132717d = jSONObject.optString("Key");
            this.f132718e = jSONObject.optString("Title");
            this.f132719f = jSONObject.optString("TitleColor");
            this.f132720g = jSONObject.optString("SelectedTitleColor");
            this.f132721h = jSONObject.optString("DarkModeTitleColor");
            this.f132722i = jSONObject.optString("DarkModeSelectedTitleColor");
            this.f132723m = jSONObject.optString("IconUrl");
            this.f132724n = jSONObject.optString("SelectedIconUrl");
            this.f132725o = jSONObject.optString("DarkModeIconUrl");
            this.f132726p = jSONObject.optString("DarkModeSelectedIconUrl");
            this.f132727q = jSONObject.optInt("Type");
            this.f132728r = jSONObject.optString("JumpUrl");
            this.f132729s = new TabItemWeapp(jSONObject.optJSONObject("JumpWeapp"));
            this.f132730t = new TabItemReport(jSONObject.optJSONObject("Report"));
            this.f132731u = false;
            this.f132732v = 2;
            this.f132733w = false;
            this.f132734x = 2;
            this.f132735y = new TabItemLiteApp(jSONObject.optJSONObject("JumpLiteapp"));
            this.G = jSONObject.optBoolean("downloadIconDisabled");
            a();
        }

        public TabItem(Parcel parcel, j0 j0Var) {
            this.B = 0;
            this.C = false;
            this.D = 0;
            this.E = false;
            this.G = false;
            this.f132717d = parcel.readString();
            this.f132718e = parcel.readString();
            this.f132719f = parcel.readString();
            this.f132720g = parcel.readString();
            this.f132721h = parcel.readString();
            this.f132722i = parcel.readString();
            this.f132723m = parcel.readString();
            this.f132724n = parcel.readString();
            this.f132725o = parcel.readString();
            this.f132726p = parcel.readString();
            this.f132727q = parcel.readInt();
            this.f132728r = parcel.readString();
            this.f132729s = (TabItemWeapp) parcel.readParcelable(TabItemWeapp.class.getClassLoader());
            this.f132730t = (TabItemReport) parcel.readParcelable(TabItemReport.class.getClassLoader());
            this.f132731u = parcel.readByte() != 0;
            this.f132732v = parcel.readInt();
            this.f132733w = parcel.readByte() != 0;
            this.f132734x = parcel.readInt();
            this.f132735y = (TabItemLiteApp) parcel.readParcelable(TabItemLiteApp.class.getClassLoader());
            this.f132736z = parcel.readString();
            this.A = parcel.readInt();
            this.E = parcel.readByte() != 0;
            ArrayList arrayList = new ArrayList();
            this.F = arrayList;
            if (Build.VERSION.SDK_INT >= 29) {
                parcel.readParcelableList(arrayList, LocalTabCornerSetting.class.getClassLoader());
            } else {
                Parcelable[] parcelableArray = parcel.readParcelableArray(LocalTabCornerSetting.class.getClassLoader());
                if (parcelableArray != null && parcelableArray.length > 0) {
                    for (LocalTabCornerSetting localTabCornerSetting : (LocalTabCornerSetting[]) Arrays.copyOf(parcelableArray, parcelableArray.length, LocalTabCornerSetting[].class)) {
                        this.F.add(localTabCornerSetting);
                    }
                }
            }
            this.G = parcel.readByte() != 0;
            this.C = parcel.readByte() != 0;
            this.D = parcel.readInt();
        }
    }
}
