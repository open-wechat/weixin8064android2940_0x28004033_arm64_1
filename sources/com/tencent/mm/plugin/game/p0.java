package com.tencent.mm.plugin.game;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.liteapp.storage.WxaLiteAppBaselibInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.LiteAppLifeCycleEvent;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.game.autogen.chatroom.HalfScreen;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.WeappJumpInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r7;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.w6;
import dl.si;
import gl.d4;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import nt0.b2;
import nt0.e2;
import org.json.JSONException;
import org.json.JSONObject;
import r53.i3;
import rv2.l4;
import vv2.c6;
import vv2.f3;
import vv2.p3;
import wq4.pw2;
import xb0.h4;
import yb0.m3;
import yt.u2;

@cv4.b
/* loaded from: classes9.dex */
public class p0 extends bv4.w implements vt2.l1 {

    /* renamed from: d */
    public final IListener f132168d;

    /* renamed from: e */
    public final s53.z f132169e;

    public p0() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f132168d = new IListener<LiteAppLifeCycleEvent>(b0Var) { // from class: com.tencent.mm.plugin.game.GameExternalService$9
            {
                this.__eventId = 1907495603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                LiteAppLifeCycleEvent liteAppLifeCycleEvent = (LiteAppLifeCycleEvent) iEvent;
                if (x8.K0(liteAppLifeCycleEvent.f51815g.f214098c)) {
                    return false;
                }
                si siVar = liteAppLifeCycleEvent.f51815g;
                if (!siVar.f214098c.equals("wxalite7f2b757eb3c356d7b3d4291ded2f7743")) {
                    return false;
                }
                int i16 = siVar.f214096a;
                p0 p0Var = this.f130282d;
                if (i16 == 0) {
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().s0(p0Var.f132169e, null);
                    return false;
                }
                if (i16 != 3) {
                    return false;
                }
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().d0("gh_25d9ac85a4bc");
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().cb(p0Var.f132169e);
                dead();
                return false;
            }
        };
        this.f132169e = new q0(this);
    }

    public void Ba() {
        HalfScreen halfScreen;
        p3 p3Var = ut2.c.f375635b;
        WeappJumpInfo weappJumpInfo = null;
        if (p3Var == null) {
            m2.e("MicroMsg.GameExternalService", "gamelog.account , manage , jumpAccountPage error ,JumpInfo is null", null);
            return;
        }
        Context context = a3.f181960a;
        JumpInfo jumpInfo = new JumpInfo();
        jumpInfo.jump_type = p3Var.f386675d;
        jumpInfo.jump_url = p3Var.f386676e;
        f3 f3Var = p3Var.f386678g;
        if (f3Var != null) {
            halfScreen = new HalfScreen();
            halfScreen.type = f3Var.f386389d;
            halfScreen.screen_height_dp = f3Var.f386390e;
            halfScreen.screen_height_percent = f3Var.f386391f;
        } else {
            halfScreen = null;
        }
        jumpInfo.half_screen = halfScreen;
        c6 c6Var = p3Var.f386677f;
        if (c6Var != null) {
            weappJumpInfo = new WeappJumpInfo();
            weappJumpInfo.appid = c6Var.f386320d;
            weappJumpInfo.path = c6Var.f386321e;
        }
        jumpInfo.weapp_jump_info = weappJumpInfo;
        bu2.y.h(context, jumpInfo);
    }

    public final void Ca(String str, String str2, String str3, String str4, String str5) {
        Intent intent = new Intent();
        intent.putExtra("start_time", System.currentTimeMillis());
        intent.putExtra("default_game_tab_key", str);
        intent.putExtra("key_game_url_ext_param", str2);
        Bundle bundle = new Bundle();
        bundle.putBoolean("key_open_by_sdk", true);
        bundle.putString("key_back_appid", str4);
        bundle.putString("key_open_business_type", str5);
        intent.putExtra("key_bundle_ext_data", bundle);
        intent.putExtra("key_game_profile_tab_type", "tab_type=" + str3 + "&game_tab_key=" + str4 + "&jump_from=game");
        oq4.l.j(a3.f181960a, "game", ".ui.GameCenterUI", intent, null);
    }

    public void Fa(long j16) {
        rg0.j1.u().d().w(147457, Long.valueOf(j16 & 8388608));
        pw2 pw2Var = new pw2();
        pw2Var.f407714d = 52;
        pw2Var.f407715e = 1;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new s53.h0(23, pw2Var));
    }

    public void Ia(Context context, String str, String str2, String str3, String str4, String str5, vt2.h1 h1Var) {
        x3.h(new w0(this, str, str2, str3, context, str4, str5, h1Var));
    }

    public void Ka(Context context, Intent intent) {
        String str;
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("Chat_User");
        int intExtra = intent.getIntExtra("chat_from_scene", 0);
        i40.d0 d0Var = new i40.d0();
        d0Var.f266620a = "wxalite7f2b757eb3c356d7b3d4291ded2f7743";
        d0Var.f266621b = "pages/index/index";
        d0Var.f266636q = true;
        if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Zb(d0Var.f266620a) == null) {
            d0Var.f266637r = true;
        }
        m2.j("MicroMsg.GameExternalService", "openWxGamePluginByLiteApp appId:" + d0Var.f266620a + " syncCheck:" + d0Var.f266637r, null);
        int iC = e2.c(1);
        int iD = e2.d("gh_25d9ac85a4bc", b2.f314098d);
        boolean zO = b2.O("gh_25d9ac85a4bc");
        boolean zI = qp4.m1.i();
        long longExtra = intent.getLongExtra("game_plugun_click_time", System.currentTimeMillis());
        ((xt.o) ((u2) bv4.n0.c(u2.class))).getClass();
        vj.o oVarB = bu0.z.b("gh_25d9ac85a4bc");
        String str2 = "{}";
        if (oVarB != null) {
            oVarB.J0();
            vj.n nVar = oVarB.f383250x0;
            if (nVar != null) {
                nVar.c();
                str2 = oVarB.f383250x0.E;
            }
        }
        i8[] i8VarArrZ6 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().z6("gh_25d9ac85a4bc", 8);
        ArrayList arrayList = new ArrayList();
        if (i8VarArrZ6 != null) {
            str = stringExtra;
            m2.j("MicroMsg.GameExternalService", "openWxGamePluginByLiteApp getLastMsgList size:%d", Integer.valueOf(i8VarArrZ6.length));
            for (int length = i8VarArrZ6.length - 1; length >= 0; length--) {
                if (length == 0) {
                    aw2.f.f10097f = i8VarArrZ6[length].getCreateTime();
                }
                arrayList.add(Ma(i8VarArrZ6[length]));
            }
        } else {
            str = stringExtra;
        }
        int size = arrayList.size();
        int iMin = Math.min(iD, size);
        int i16 = size - iMin;
        HashMap map = new HashMap();
        try {
            map.put("menuInfo", new JSONObject(str2));
        } catch (JSONException unused) {
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        String str3 = ((h4) ((m3) bv4.n0.c(m3.class))).da(com.tencent.mm.modelavatar.b1.da().f("gh_25d9ac85a4bc", false, false)).f172704e;
        map.put("totalUnreadCount", Integer.valueOf(iC));
        map.put("unreadCount", Integer.valueOf(iD));
        map.put("mute", Boolean.valueOf(zO));
        map.put("firstScreenUnread", Integer.valueOf(iMin));
        map.put("firstScreenHasRead", Integer.valueOf(i16));
        map.put("messageContent", arrayList);
        map.put("clickEnterTime", Long.valueOf(longExtra));
        map.put("headImgUrl", str3);
        map.put("is24HourFormat", Boolean.valueOf(zI));
        JSONObject jSONObject = new JSONObject(map);
        m2.j("MicroMsg.GameExternalService", "preInjectData:%s", jSONObject.toString());
        com.tencent.mm.plugin.lite.s sVar = new com.tencent.mm.plugin.lite.s();
        sVar.d(new x0(this, jSONObject));
        d0Var.f266642w = sVar;
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).de(context, d0Var, new y0(this, context, intExtra, str));
    }

    public Map Ma(i8 i8Var) {
        String str;
        String str2;
        HashMap map = new HashMap();
        map.put("createTime", Long.valueOf(i8Var.getCreateTime()));
        map.put(d4.COL_ID, Long.valueOf(i8Var.getMsgId()));
        if (i8Var.getType() == 1) {
            map.put("content", i8Var.j());
            return map;
        }
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null || (str = qVarU.F2) == null) {
            m2.e("MicroMsg.GameExternalService", "null == content", null);
            return map;
        }
        r7.a(str);
        Map mapC = da.c(qVarU.F2, "appmsg", null);
        if (mapC == null) {
            m2.e("MicroMsg.GameExternalService", "null == values", null);
            return map;
        }
        map.put("appid", ma(mapC, "", "appid"));
        map.put("sdkver", ma(mapC, "", "sdkver"));
        map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, ma(mapC, "", FFmpegMetadataRetriever.METADATA_KEY_TITLE));
        map.put("des", ma(mapC, "", "des"));
        map.put("url", ma(mapC, "", "url"));
        map.put("thumburl", ma(mapC, "", "thumburl"));
        map.put("sourceusername", ma(mapC, "", "sourceusername"));
        map.put("sourcedisplayname", ma(mapC, "", "sourcedisplayname"));
        map.put("showtype", Integer.valueOf(x8.O(ma(mapC, "", "showtype"), -1)));
        map.put("type", Integer.valueOf(x8.O(ma(mapC, "", "type"), -1)));
        HashMap map2 = new HashMap();
        map2.put("framesetname", ma(mapC, "wxgamecard", "framesetname"));
        map2.put("mbcarddata", ma(mapC, "wxgamecard", "mbcarddata"));
        map2.put("minpkgversion", ma(mapC, "wxgamecard", "minpkgversion"));
        map2.put("clientextinfo", ma(mapC, "wxgamecard", "clientextinfo"));
        map.put("wxgamecard", map2);
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        map4.put(d4.COL_USERNAME, ma(mapC, "mmreader.publisher", d4.COL_USERNAME));
        map4.put("nickname", ma(mapC, "mmreader.publisher", "nickname"));
        map3.put(FFmpegMetadataRetriever.METADATA_KEY_PUBLISHER, map4);
        HashMap map5 = new HashMap();
        map5.put("type", Integer.valueOf(x8.O(ma(mapC, "mmreader.category", "type"), -1)));
        map5.put("count", Integer.valueOf(x8.O(ma(mapC, "mmreader.category", "count"), -1)));
        HashMap map6 = new HashMap();
        map4.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, ma(mapC, "mmreader.category.topnew", FFmpegMetadataRetriever.METADATA_KEY_TITLE));
        map4.put("digest", ma(mapC, "mmreader.category.topnew", "digest"));
        map4.put("cover", ma(mapC, "mmreader.category.topnew", "cover"));
        map5.put("topnew", map6);
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        while (true) {
            StringBuilder sb6 = new StringBuilder("mmreader.category.item");
            if (i16 == 0) {
                str2 = "";
            } else {
                str2 = i16 + "";
            }
            sb6.append(str2);
            String string = sb6.toString();
            if (x8.K0((String) mapC.get(".appmsg." + string))) {
                map5.put("item", arrayList);
                map3.put("category", map5);
                map.put("mmreader", map3);
                return map;
            }
            HashMap map7 = new HashMap();
            map7.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, ma(mapC, string, FFmpegMetadataRetriever.METADATA_KEY_TITLE));
            map7.put("url", ma(mapC, string, "url"));
            map7.put("cover", ma(mapC, string, "cover"));
            map7.put("digest", ma(mapC, string, "digest"));
            map7.put("pub_time", ma(mapC, string, "pub_time"));
            map7.put("itemshowtype", Integer.valueOf(x8.O(ma(mapC, string, "itemshowtype"), -1)));
            arrayList.add(map7);
            i16++;
        }
    }

    public vt2.g1 Na(String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        yu2.a aVar;
        yu2.d dVar = (yu2.d) ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).fa();
        dVar.getClass();
        if (str == null) {
            aVar = null;
        } else {
            Cursor cursorA = dVar.f439784d.a("SELECT * FROM GameLocalVideoInfo WHERE fileId = " + xu4.a0.q(str), null, 2);
            try {
                if (cursorA.moveToFirst()) {
                    aVar = new yu2.a();
                    aVar.convertFrom(cursorA);
                } else {
                    aVar = null;
                }
                ai5.b.a(cursorA, null);
            } finally {
            }
        }
        if (aVar != null) {
            return Pa(aVar);
        }
        return null;
    }

    public final vt2.g1 Pa(yu2.a aVar) {
        vt2.g1 g1Var = new vt2.g1();
        g1Var.f386069b = aVar.field_appId;
        g1Var.f386068a = aVar.field_fileId;
        g1Var.f386071d = aVar.field_filePath;
        g1Var.f386072e = aVar.field_createTime;
        g1Var.f386070c = aVar.field_appName;
        g1Var.f386075h = aVar.field_title;
        g1Var.f386076i = aVar.field_desc;
        g1Var.f386073f = aVar.field_durationSec;
        g1Var.f386074g = aVar.field_coverPath;
        g1Var.f386077j = aVar.field_extJsonData;
        return g1Var;
    }

    public void aa() {
        l4 l4Var = new l4();
        String strJ = rg0.j1.b().j();
        yu2.b bVarFa = ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).fa();
        kotlin.jvm.internal.o.d(strJ);
        List listR0 = ((yu2.d) bVarFa).R0(strJ);
        ArrayList arrayList = (ArrayList) listR0;
        if (arrayList.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            yu2.a aVar = (yu2.a) it.next();
            if (jCurrentTimeMillis - aVar.field_createTime > 2592000000L) {
                arrayList2.add(aVar.field_fileId);
            }
        }
        if (arrayList2.isEmpty()) {
            l4Var.b(listR0, 3);
            return;
        }
        ((yu2.d) ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).fa()).G0(arrayList2);
        l4Var.b(((yu2.d) ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).fa()).R0(strJ), 3);
        m2.j("MicroMsg.MiniGameVideoProcessor", "gamelog.init , manage video , clearExpiredVideo, expiredVideoIdList size = " + arrayList2.size(), null);
    }

    public boolean da(Context context, long j16) {
        vt2.b1 b1VarA = vt2.a1.a();
        return !(b1VarA != null ? ((h0) b1VarA).Ba(context) : false) || (((j16 & 8388608) > 0L ? 1 : ((j16 & 8388608) == 0L ? 0 : -1)) != 0) || ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
    }

    public int fa(int i16) {
        int i17 = 1;
        if (i16 != 1) {
            i17 = 2;
            if (i16 != 2) {
                return 0;
            }
        }
        return ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().X1(i17);
    }

    public void ga(String str, vt2.f1 f1Var) {
        if (str == null || str.length() == 0) {
            if (f1Var != null) {
                f1Var.a(null);
                return;
            }
            return;
        }
        Uri uri = Uri.parse(str);
        String str2 = uri.getHost() + uri.getPath();
        if ((str2 == null || str2.length() == 0) && f1Var != null) {
            f1Var.a(null);
        }
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCString(str2), hv2.i.class, new hv2.l(f1Var));
    }

    public final String ma(Map map, String str, String str2) {
        if (x8.K0(str)) {
            String str3 = (String) map.get(".appmsg." + str2);
            return str3 == null ? "" : str3;
        }
        String str4 = (String) map.get(".appmsg." + str + "." + str2);
        return str4 == null ? "" : str4;
    }

    public final void sa(final Context context, final vt2.k1 k1Var, final int i16, final vt2.i1 i1Var) {
        if (i16 == 2) {
            wv2.b.b(k1Var.f386084a, 3L, 102, 2, 0, k1Var.f386087d, k1Var.f386091h, k1Var.f386090g);
        } else {
            wv2.b.b(k1Var.f386084a, 3L, 101, 2, 0, k1Var.f386087d, k1Var.f386091h, k1Var.f386090g);
        }
        if (!w6.k(k1Var.f386086c)) {
            if (i1Var != null) {
                i1Var.a("file not exist");
            }
        } else {
            final uv2.i iVar = new uv2.i(k1Var, i16);
            final r3 r3VarG = r3.g(context, context.getString(R.string.fnv), true, 3, new DialogInterface.OnCancelListener() { // from class: com.tencent.mm.plugin.game.p0$$c
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    iVar.a();
                }
            });
            ((rd5.t0) rd5.t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.plugin.game.p0$$d
                @Override // java.lang.Runnable
                public final void run() throws ClassNotFoundException {
                    r3 r3Var = r3VarG;
                    vt2.i1 i1Var2 = i1Var;
                    int i17 = i16;
                    vt2.k1 k1Var2 = k1Var;
                    p0 p0Var = this.f132177d;
                    p0Var.getClass();
                    iVar.b(context, new u0(p0Var, r3Var, i1Var2, i17, k1Var2));
                }
            });
        }
    }

    public boolean ya() {
        if (!((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_weixin_game_jump_liteapp_android, false)) {
            m2.j("MicroMsg.GameExternalService", "isWxGameJumpLiteApp expt is false", null);
            return false;
        }
        WxaLiteAppBaselibInfo wxaLiteAppBaselibInfoDb = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Db();
        if (wxaLiteAppBaselibInfoDb == null) {
            m2.s("MicroMsg.GameExternalService", "baseLibInfo is null!", null);
            return false;
        }
        String str = wxaLiteAppBaselibInfoDb.version;
        boolean z16 = aw2.f.f10092a;
        boolean zVersionGreaterEqual = LiteAppCenter.versionGreaterEqual(str, "1.14.0");
        m2.j("MicroMsg.GameExternalService", "isWxGameJumpLiteApp result:%b baselibversion:%s", Boolean.valueOf(zVersionGreaterEqual), wxaLiteAppBaselibInfoDb.version);
        return zVersionGreaterEqual;
    }
}
