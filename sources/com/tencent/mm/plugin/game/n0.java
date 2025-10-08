package com.tencent.mm.plugin.game;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.app.k2;
import com.tencent.mm.autogen.events.GameCenterOperationEvent;
import com.tencent.mm.autogen.events.GameCommOperationEvent;
import com.tencent.mm.autogen.events.GameDebugSettingEvent;
import com.tencent.mm.autogen.events.GameDownloadReport4WebViewEvent;
import com.tencent.mm.autogen.events.GameJsApiCommandEvent;
import com.tencent.mm.autogen.events.GameLifeStorageNotifyEvent;
import com.tencent.mm.autogen.events.GameMessageStorageNotifyEvent;
import com.tencent.mm.autogen.events.GameMsgDownloadImgEvent;
import com.tencent.mm.autogen.events.GamePBCacheEvent;
import com.tencent.mm.autogen.events.GameWatchReportEvent;
import com.tencent.mm.autogen.events.GetGameDebugDownloaderTypeEvent;
import com.tencent.mm.autogen.events.ManualAuthEvent;
import com.tencent.mm.autogen.events.NotifyGameWebviewOperationEvent;
import com.tencent.mm.autogen.events.OpenGameCenterEvent;
import com.tencent.mm.autogen.events.PostSyncTaskEvent;
import com.tencent.mm.autogen.events.QueryGameLifeMsgEvent;
import com.tencent.mm.autogen.events.QueryGameMessageEvent;
import com.tencent.mm.autogen.events.ReportGameCenterEvent;
import com.tencent.mm.autogen.events.ReportMsgClickEvent;
import com.tencent.mm.autogen.events.SetEntranceMsgExposureEvent;
import com.tencent.mm.autogen.events.ShowGameCenterEntranceEvent;
import com.tencent.mm.autogen.events.SwitcherEvent;
import com.tencent.mm.plugin.game.model.NotifyGameWebviewOperationListener;
import com.tencent.mm.plugin.game.model.i3;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import dl.cy;
import dl.dr;
import dl.ep;
import dl.je;
import dl.me;
import dl.ne;
import dl.oe;
import dl.pe;
import dl.sn;
import dl.te;
import dl.ue;
import dl.ve;
import dl.ye;
import gl.d4;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import vv2.f6;

/* loaded from: classes9.dex */
public class n0 extends com.tencent.mm.sdk.event.n {
    public static final sv2.i E = new sv2.i();
    public static final e4 F = new e4(new l0(), false);
    public static final k2 G = new m0();
    public final IListener A;
    public final IListener B;
    public final IListener C;
    public final IListener D;

    /* renamed from: d */
    public long f132139d;

    /* renamed from: e */
    public boolean f132140e;

    /* renamed from: f */
    public final NotifyGameWebviewOperationListener f132141f;

    /* renamed from: g */
    public final IListener f132142g;

    /* renamed from: h */
    public final IListener f132143h;

    /* renamed from: i */
    public final IListener f132144i;

    /* renamed from: m */
    public final IListener f132145m;

    /* renamed from: n */
    public final IListener f132146n;

    /* renamed from: o */
    public final IListener f132147o;

    /* renamed from: p */
    public final IListener f132148p;

    /* renamed from: q */
    public final IListener f132149q;

    /* renamed from: r */
    public final IListener f132150r;

    /* renamed from: s */
    public final IListener f132151s;

    /* renamed from: t */
    public final wo4.a f132152t;

    /* renamed from: u */
    public final wo4.a f132153u;

    /* renamed from: v */
    public final IListener f132154v;

    /* renamed from: w */
    public final IListener f132155w;

    /* renamed from: x */
    public final IListener f132156x;

    /* renamed from: y */
    public final IListener f132157y;

    /* renamed from: z */
    public final IListener f132158z;

    public n0() {
        super(0);
        this.f132139d = 0L;
        this.f132140e = false;
        this.f132141f = new NotifyGameWebviewOperationListener();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f132142g = new IListener<GameDownloadReport4WebViewEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.game.GameEventListener$1
            {
                this.__eventId = -130268553;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ne neVar = ((GameDownloadReport4WebViewEvent) iEvent).f51706g;
                int i16 = neVar.f213668e;
                if (i16 == 0) {
                    i16 = 1000;
                }
                int i17 = i16;
                String str = neVar.f213664a;
                String str2 = neVar.f213665b;
                String str3 = neVar.f213666c;
                String str4 = neVar.f213667d;
                com.tencent.mm.plugin.game.model.b0 b0Var2 = com.tencent.mm.plugin.game.model.b0.f131794a;
                if (x8.K0(str)) {
                    return false;
                }
                com.tencent.mm.plugin.game.model.a0 a0Var = new com.tencent.mm.plugin.game.model.a0(str2, i17, str3, "", str4);
                a0Var.f131767f = true;
                com.tencent.mm.plugin.game.model.b0.f131796c.put(str, a0Var);
                return false;
            }
        };
        this.f132143h = new IListener<QueryGameLifeMsgEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.game.GameEventListener$2
            {
                this.__eventId = 63085695;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                vv2.g0 g0Var;
                QueryGameLifeMsgEvent queryGameLifeMsgEvent = (QueryGameLifeMsgEvent) iEvent;
                int iSa = ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).sa();
                if (iSa == 0) {
                    queryGameLifeMsgEvent.f51983g.f212727a = false;
                } else {
                    long jR1 = x8.r1((Long) rg0.j1.u().d().m(y2.USERINFO_GAME_LIFE_LATEST_MSG_ID_LONG, 0L));
                    iw2.j jVarMa = ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).ma();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j16 = jVarMa.f274804e;
                    if (Boolean.valueOf(Math.abs(jCurrentTimeMillis - j16) > 86400000).booleanValue()) {
                        queryGameLifeMsgEvent.f51983g.f212727a = false;
                        m2.j("MicroMsg.GameEventListener", "isConverSationUpdateTimeMore1day now:%d, sessionUpdateTimeMillSec:%d", Long.valueOf(jCurrentTimeMillis), Long.valueOf(j16));
                    } else {
                        queryGameLifeMsgEvent.f51983g.f212727a = true;
                        String strReplace = a3.f181960a.getResources().getString(R.string.fm5).replace("{unread_msg_count}", String.valueOf(iSa));
                        ep epVar = queryGameLifeMsgEvent.f51983g;
                        epVar.f212728b = strReplace;
                        String str = ((iw2.q) ((dw2.a0) bv4.n0.c(dw2.a0.class))).ma().f274800a;
                        if (str == null) {
                            str = "";
                        }
                        epVar.f212729c = str;
                        epVar.f212730d = iSa;
                        long j17 = jVarMa.f274801b;
                        epVar.f212731e = j17;
                        epVar.f212732f = j16 / 1000;
                        vv2.l1 l1VarI = com.tencent.mm.plugin.game.commlib.i.i();
                        if (l1VarI != null && (g0Var = l1VarI.f386572d) != null) {
                            if (g0Var.f386403e && g0Var.f386404f) {
                                epVar.f212727a = false;
                            } else if (g0Var.f386404f) {
                                epVar.f212729c = "";
                            } else {
                                f6 f6Var = g0Var.f386402d;
                                if (f6Var != null && f6Var.f386398d == 1 && !x8.K0(f6Var.f386399e)) {
                                    epVar.f212728b = l1VarI.f386572d.f386402d.f386399e.replace("{unread_msg_count}", String.valueOf(iSa));
                                }
                            }
                        }
                        if (jR1 == j17) {
                            epVar.f212727a = false;
                        }
                    }
                }
                return false;
            }
        };
        this.f132144i = new IListener<SetEntranceMsgExposureEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.game.GameEventListener$3
            {
                this.__eventId = 368788730;
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x00a4  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r15) throws java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 272
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.GameEventListener$3.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f132145m = new IListener<QueryGameMessageEvent>(b0Var) { // from class: com.tencent.mm.plugin.game.GameEventListener$4
            {
                this.__eventId = -625127267;
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00bf  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x014b A[ADDED_TO_REGION] */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r19) throws java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 699
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.GameEventListener$4.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f132146n = new IListener<GameCenterOperationEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.game.GameEventListener$5
            {
                this.__eventId = -1149286806;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                je jeVar = ((GameCenterOperationEvent) iEvent).f51702g;
                int i16 = jeVar.f213270a;
                if (i16 == 1) {
                    com.tencent.mm.plugin.game.model.f.k(jeVar.f213271b, jeVar.f213272c, jeVar.f213273d, jeVar.f213274e, null);
                    Context context = jeVar.f213271b;
                    int i17 = jeVar.f213275f;
                    com.tencent.mm.game.report.l.f(context, i17, i17, 1, 3, jeVar.f213272c, 0, null);
                } else if (i16 == 2) {
                    int i18 = jeVar.f213275f;
                    String str = jeVar.f213276g;
                    m2.j("MicroMsg.GameEventListener", "scene = %d, extinfo = %s", Integer.valueOf(i18), str);
                    Bundle bundle = new Bundle();
                    bundle.putInt("game_report_from_scene", i18);
                    bundle.putCharSequence("game_app_id", jeVar.f213272c);
                    bundle.putCharSequence("game_report_extra_click_extinfo", str);
                    int iO = aw2.f.o(jeVar.f213271b, jeVar.f213272c, null, bundle, jeVar.f213275f);
                    Context context2 = jeVar.f213271b;
                    int i19 = jeVar.f213275f;
                    com.tencent.mm.game.report.l.f(context2, i19, i19, 1, iO, jeVar.f213272c, 0, null);
                } else if (i16 == 3) {
                    boolean z16 = com.tencent.mm.plugin.game.model.f0.f131870e;
                    if (!(System.currentTimeMillis() - ((Long) rg0.j1.u().d().m(y2.USERINFO_GAME_SEARCH_LIST_UPDATE_TIME_LONG, 0L)).longValue() > 86400000)) {
                        m2.j("MicroMsg.GameListUpdater", "No need to update", null);
                    } else if (com.tencent.mm.plugin.game.model.f0.f131870e) {
                        m2.e("MicroMsg.GameListUpdater", "Already running", null);
                    } else {
                        com.tencent.mm.plugin.game.model.f0.f131872g = new q3("GameListUpdate");
                        com.tencent.mm.plugin.game.model.f0.f131871f.clear();
                        com.tencent.mm.plugin.game.model.f0 f0Var = new com.tencent.mm.plugin.game.model.f0();
                        rg0.j1.d().a(1215, f0Var);
                        rg0.j1.d().g(new i3(f0Var.f131873d, 20));
                        com.tencent.mm.plugin.game.model.f0.f131870e = true;
                    }
                } else if (i16 == 5) {
                    com.tencent.mm.plugin.game.model.d0.f(((m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().k(), jeVar.f213275f, 2);
                }
                return false;
            }
        };
        this.f132147o = new IListener<GameJsApiCommandEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.game.GameEventListener$6
            {
                this.__eventId = -1855576386;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                String str;
                com.tencent.mm.plugin.game.model.e1 e1VarG1;
                String str2;
                GameJsApiCommandEvent gameJsApiCommandEvent = (GameJsApiCommandEvent) iEvent;
                oe oeVar = gameJsApiCommandEvent.f51707g;
                int i16 = oeVar.f213762a;
                pe peVar = gameJsApiCommandEvent.f51708h;
                if (i16 == 1) {
                    String str3 = oeVar.f213763b;
                    LinkedList linkedList = new LinkedList();
                    if (str3 != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(str3);
                            int iO = x8.O(jSONObject.optString("type"), 0);
                            int iO2 = x8.O(jSONObject.optString("subMsgType"), -1);
                            String strOptString = jSONObject.optString(DownloadInfo.CONTENTTYPE, ShareConstants.DEXMODE_RAW);
                            int iO3 = x8.O(jSONObject.optString("limit"), 0);
                            long jU = x8.U(jSONObject.optString("lastLocalId"), -1L);
                            String strOptString2 = jSONObject.optString("gameMsgId");
                            int iO4 = x8.O(jSONObject.optString("isUnread"), -1);
                            if (iO3 > 0 && iO3 <= 10000 && jU >= 0 && iO4 >= 0) {
                                if (x8.K0(strOptString2)) {
                                    linkedList = ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().J1(iO, iO2, jU, iO4, iO3);
                                } else {
                                    com.tencent.mm.plugin.game.model.e1 e1VarG12 = ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().g1(strOptString2);
                                    if (e1VarG12 != null) {
                                        linkedList.add(e1VarG12);
                                    }
                                }
                                if (!x8.L0(linkedList)) {
                                    JSONArray jSONArray = new JSONArray();
                                    Iterator it = linkedList.iterator();
                                    while (it.hasNext()) {
                                        com.tencent.mm.plugin.game.model.e1 e1Var = (com.tencent.mm.plugin.game.model.e1) it.next();
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put(d4.COL_LOCALID, e1Var.field_msgId);
                                        if (!strOptString.equals("json") || (str = e1Var.field_rawXML) == null) {
                                            jSONObject2.put(DownloadInfo.CONTENTTYPE, ShareConstants.DEXMODE_RAW);
                                            jSONObject2.put("content", e1Var.field_rawXML);
                                        } else {
                                            JSONObject jSONObjectA = ta5.m.f362898a.a(str);
                                            if (jSONObjectA == null) {
                                                jSONObject2.put(DownloadInfo.CONTENTTYPE, ShareConstants.DEXMODE_RAW);
                                                jSONObject2.put("content", e1Var.field_rawXML);
                                            } else {
                                                jSONObject2.put(DownloadInfo.CONTENTTYPE, "json");
                                                jSONObject2.put("content", jSONObjectA);
                                            }
                                        }
                                        jSONArray.put(jSONObject2);
                                    }
                                    peVar.f213832a = jSONArray.toString();
                                }
                            }
                        } catch (JSONException e16) {
                            m2.s("MicroMsg.GameJsapiProcessor", "JSONException : %s", e16.getMessage());
                        }
                        return false;
                    }
                } else if (i16 == 2) {
                    String str4 = oeVar.f213763b;
                    if (str4 != null) {
                        try {
                            JSONObject jSONObject3 = new JSONObject(str4);
                            if (jSONObject3.isNull("type") || x8.O(jSONObject3.optString("type"), 0) == 0) {
                                new JSONArray();
                                JSONArray jSONArray2 = jSONObject3.getJSONArray("localIdList");
                                int length = jSONArray2.length();
                                long[] jArr = new long[length];
                                for (int i17 = 0; i17 < length; i17++) {
                                    jArr[i17] = jSONArray2.getLong(i17);
                                }
                                ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().D2(jArr);
                            } else if (x8.O(jSONObject3.optString("type"), 0) == 65536) {
                                ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().execSQL("GameRawMessage", "update GameRawMessage set isRead=1 where 1=1");
                            }
                        } catch (JSONException e17) {
                            m2.s("MicroMsg.GameJsapiProcessor", "JSONException : %s", e17.getMessage());
                        }
                    }
                } else if (i16 == 3) {
                    com.tencent.mm.plugin.game.model.e1 e1VarI = ((m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().i();
                    if (e1VarI != null) {
                        peVar.f213832a = e1VarI.field_rawXML;
                    }
                } else if (i16 == 4) {
                    ((m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().e();
                } else if (i16 == 9) {
                    ((m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().getClass();
                    com.tencent.mm.plugin.game.model.e1 e1VarS0 = ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().S0(((Long) rg0.j1.u().d().m(y2.GAME_GIFT_ENTRANCE_MSGID_LONG_SYNC, 0L)).longValue());
                    if (e1VarS0 != null) {
                        peVar.f213832a = e1VarS0.field_rawXML;
                    }
                } else if (i16 == 10) {
                    ((m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da().getClass();
                    r2 r2VarD = rg0.j1.u().d();
                    y2 y2Var = y2.GAME_GIFT_ENTRANCE_MSGID_LONG_SYNC;
                    if (((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().S0(((Long) r2VarD.m(y2Var, 0L)).longValue()) != null) {
                        rg0.j1.u().d().x(y2Var, 0L);
                    }
                } else if (i16 == 12) {
                    String str5 = oeVar.f213763b;
                    if (str5 != null) {
                        try {
                            JSONObject jSONObject4 = new JSONObject(str5);
                            if (jSONObject4.optBoolean("deleteAll", false)) {
                                ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().execSQL("GameRawMessage", "delete from GameRawMessage");
                            } else {
                                JSONArray jSONArrayOptJSONArray = jSONObject4.optJSONArray("localIdList");
                                if (jSONArrayOptJSONArray != null) {
                                    int length2 = jSONArrayOptJSONArray.length();
                                    long[] jArr2 = new long[length2];
                                    for (int i18 = 0; i18 < length2; i18++) {
                                        jArr2[i18] = jSONArrayOptJSONArray.getLong(i18);
                                    }
                                    ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().G0(jArr2);
                                }
                            }
                        } catch (JSONException e18) {
                            m2.s("MicroMsg.GameJsapiProcessor", "JSONException : %s", e18.getMessage());
                        }
                    }
                } else if (i16 == 13) {
                    String str6 = oeVar.f213763b;
                    if (str6 != null) {
                        try {
                            JSONArray jSONArrayOptJSONArray2 = new JSONObject(str6).optJSONArray("msgIdList");
                            if (jSONArrayOptJSONArray2 != null) {
                                JSONObject jSONObject5 = new JSONObject();
                                int length3 = jSONArrayOptJSONArray2.length();
                                for (int i19 = 0; i19 < length3; i19++) {
                                    String string = jSONArrayOptJSONArray2.getString(i19);
                                    if (!x8.K0(string) && (e1VarG1 = ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().g1(string)) != null) {
                                        e1VarG1.y0();
                                        jSONObject5.put(string, aw2.f.n(e1VarG1.D2.f132125s));
                                    }
                                }
                                peVar.f213832a = jSONObject5.toString();
                            }
                        } catch (JSONException e19) {
                            m2.s("MicroMsg.GameJsapiProcessor", "JSONException : %s", e19.getMessage());
                        }
                    }
                } else if (i16 == 15 && (str2 = oeVar.f213763b) != null) {
                    try {
                        int iOptInt = new JSONObject(str2).optInt("operationType");
                        JSONObject jSONObject6 = new JSONObject();
                        if (iOptInt == 0) {
                            ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().i2();
                            jSONObject6.put("mockMessage", oa.b.SUCCESS);
                        } else if (iOptInt == 2) {
                            com.tencent.mm.plugin.game.model.i1 i1VarDa = ((m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).da();
                            i1VarDa.getClass();
                            ((rd5.t0) rd5.t0.f344539d).g(new com.tencent.mm.plugin.game.model.m1(i1VarDa));
                        }
                        jSONObject6.put("RedDotCount", ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().d1(0));
                        jSONObject6.put("interactiveCount", ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().d1(1));
                        jSONObject6.put("notifyMsgCount", ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).ga().d1(2));
                        peVar.f213832a = jSONObject6.toString();
                    } catch (JSONException e26) {
                        m2.s("MicroMsg.GameJsapiProcessor", "JSONException : %s", e26.getMessage());
                    }
                }
                return false;
            }
        };
        this.f132148p = new IListener<OpenGameCenterEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.game.GameEventListener$7
            {
                this.__eventId = 2000383001;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                OpenGameCenterEvent openGameCenterEvent = (OpenGameCenterEvent) iEvent;
                JSONObject jSONObject = openGameCenterEvent.f51945g.f214104a;
                String strOptString = jSONObject.optString("viewName");
                if (strOptString.length() == 0) {
                    strOptString = jSONObject.optString("jumpView");
                    if (strOptString.length() == 0) {
                        strOptString = null;
                    } else if (strOptString.compareTo("0") == 0) {
                        strOptString = "MAIN_PAGE";
                    } else if (strOptString.compareTo("1") == 0) {
                        strOptString = "GAME_LIB";
                    } else if (strOptString.compareTo("2") == 0) {
                        strOptString = "GAME_DETAIL";
                    } else if (strOptString.compareTo("3") == 0) {
                        strOptString = "MSG_CENTER";
                    }
                }
                String strOptString2 = jSONObject.optString("openType");
                if (strOptString2.length() == 0) {
                    strOptString2 = jSONObject.optString("jumpType");
                }
                boolean z16 = (strOptString2.length() == 0 || strOptString2.compareTo("0") == 0 || strOptString2.compareTo("OPEN_DEFAULT") == 0 || (strOptString2.compareTo("1") != 0 && strOptString2.compareTo("OPEN_JUMP") != 0)) ? false : true;
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extInfo");
                if (jSONObjectOptJSONObject == null) {
                    String strOptString3 = jSONObject.optString("extInfo");
                    if (strOptString3.length() > 0) {
                        try {
                            jSONObjectOptJSONObject = new JSONObject(strOptString3);
                        } catch (JSONException unused) {
                            m2.j("MicroMsg.OpenGameJsapiProcessor", "extInfo parse error: %s", strOptString3);
                        }
                    }
                }
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                if (strOptString.compareTo("MSG_CENTER") == 0) {
                    try {
                        jSONObjectOptJSONObject.put("msgId", jSONObject.optString("msgId"));
                        jSONObjectOptJSONObject.put("msgTabType", jSONObject.optString("msgTabType"));
                    } catch (JSONException unused2) {
                    }
                }
                int iO = x8.O(jSONObjectOptJSONObject.optString(TPDownloadProxyEnum.USER_SSID), 0);
                int iCompareTo = strOptString.compareTo("MAIN_PAGE");
                sn snVar = openGameCenterEvent.f51945g;
                if (iCompareTo == 0) {
                    Intent intent = new Intent();
                    if (z16) {
                        intent.putExtra("jump_find_more_friends", "jump_find_more_friends");
                    }
                    intent.putExtra("game_report_from_scene", 5);
                    oq4.l.j(snVar.f214105b, "game", ".ui.GameCenterUI", intent, null);
                    com.tencent.mm.game.report.l.c(snVar.f214105b, 5, 5, 1, 6, iO, null);
                    return false;
                }
                if (strOptString.compareTo("GAME_LIB") == 0) {
                    Intent intent2 = new Intent();
                    if (z16) {
                        intent2.putExtra("jump_game_center", "jump_game_center");
                    }
                    intent2.putExtra("game_report_from_scene", 5);
                    oq4.l.j(snVar.f214105b, "game", ".ui.GameLibraryUI", intent2, null);
                    com.tencent.mm.game.report.l.c(snVar.f214105b, 5, 5, 1, 6, iO, null);
                    return false;
                }
                if (strOptString.compareTo("GAME_DETAIL") == 0) {
                    Intent intent3 = new Intent();
                    String strOptString4 = jSONObjectOptJSONObject.optString("appId");
                    if (x8.K0(strOptString4)) {
                        return false;
                    }
                    intent3.putExtra("game_app_id", strOptString4);
                    if (z16) {
                        intent3.putExtra("jump_game_center", "jump_game_center");
                    }
                    intent3.putExtra("game_report_from_scene", 5);
                    oq4.l.j(snVar.f214105b, "game", ".ui.GameDetailUI", intent3, null);
                    com.tencent.mm.game.report.l.c(snVar.f214105b, 5, 5, 1, 6, iO, null);
                    return false;
                }
                if (strOptString.compareTo("MSG_CENTER") != 0) {
                    strOptString.compareTo("GAME_DOWNLOADER");
                    return false;
                }
                Intent intent4 = new Intent();
                boolean z17 = ((ud0.i) ((ud0.l) bv4.n0.c(ud0.l.class))).aa(iw1.d0.clicfg_game_open_message_center_v2, 1) == 1;
                String strOptString5 = jSONObjectOptJSONObject.optString("msgId");
                int iOptInt = jSONObjectOptJSONObject.optInt("msgTabType", 0);
                if (iOptInt == 1) {
                    rg0.j1.u().d().x(y2.GAME_ENTRANCE_MSG_TAB_TYPE_INT_SYNC, 1);
                }
                intent4.putExtra("game_report_from_scene", iO);
                intent4.putExtra("game_msg_ui_from_msgid", strOptString5);
                intent4.putExtra("game_msg_center_tab_type", iOptInt);
                if (!z17) {
                    oq4.l.j(snVar.f214105b, "game", ".ui.GameMessageUI", intent4, null);
                } else if (iOptInt == 2) {
                    oq4.l.j(snVar.f214105b, "game", ".ui.message.GameMsgCenterUI", intent4, null);
                } else {
                    oq4.l.j(snVar.f214105b, "game", ".ui.chat_tab.ChatRoomTabUI", intent4, null);
                }
                com.tencent.mm.game.report.l.c(snVar.f214105b, 5, 5, 1, 6, iO, null);
                return false;
            }
        };
        this.f132149q = new IListener<ReportGameCenterEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.game.GameEventListener$8
            {
                this.__eventId = 944019439;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ReportGameCenterEvent reportGameCenterEvent = (ReportGameCenterEvent) iEvent;
                Context context = a3.f181960a;
                reportGameCenterEvent.f52033g.getClass();
                reportGameCenterEvent.f52033g.getClass();
                com.tencent.mm.game.report.l.d(context, 0, 0, 1, 0, 0, null, 0, 0, null, null, null);
                return false;
            }
        };
        this.f132150r = new IListener<ReportMsgClickEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.game.GameEventListener$9
            {
                this.__eventId = -1494271153;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ReportMsgClickEvent reportMsgClickEvent = (ReportMsgClickEvent) iEvent;
                int i16 = reportMsgClickEvent.f52034g.f212644h;
                td0.a aVarA = td0.a.a();
                dr drVar = reportMsgClickEvent.f52034g;
                aVarA.d(drVar.f212637a, drVar.f212638b, drVar.f212639c, drVar.f212640d, drVar.f212641e, drVar.f212643g, i16, drVar.f212642f, drVar.f212645i, drVar.f212646j, drVar.f212647k, drVar.f212648l);
                return false;
            }
        };
        this.f132151s = new IListener<GameCommOperationEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.game.GameEventListener$10
            {
                this.__eventId = 1471153505;
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Removed duplicated region for block: B:88:0x02df A[Catch: JSONException -> 0x02f4, TryCatch #7 {JSONException -> 0x02f4, blocks: (B:58:0x0250, B:59:0x0258, B:61:0x025e, B:63:0x026c, B:65:0x0274, B:67:0x027c, B:69:0x0284, B:70:0x0288, B:72:0x028e, B:74:0x02af, B:76:0x02b3, B:78:0x02b9, B:80:0x02c1, B:82:0x02c9, B:83:0x02cd, B:85:0x02d3, B:87:0x02db, B:88:0x02df, B:89:0x02e3, B:91:0x02e9, B:92:0x02ed), top: B:219:0x0250 }] */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r13) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1510
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.GameEventListener$10.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.f132152t = new j0(this);
        this.f132153u = new k0(this);
        this.f132154v = new IListener<SwitcherEvent>(b0Var) { // from class: com.tencent.mm.plugin.game.GameEventListener$13
            {
                this.__eventId = -173637623;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                SwitcherEvent switcherEvent = (SwitcherEvent) iEvent;
                boolean zEquals = switcherEvent.f52213g.f212524b.equals(GameMessageStorageNotifyEvent.class.getName());
                n0 n0Var = this.f130280d;
                cy cyVar = switcherEvent.f52213g;
                if (zEquals) {
                    if (cyVar.f212523a == 1) {
                        n0Var.f132152t.c();
                        return false;
                    }
                    n0Var.f132152t.d();
                    return false;
                }
                if (!cyVar.f212524b.equals(GameLifeStorageNotifyEvent.class.getName())) {
                    return false;
                }
                if (cyVar.f212523a == 1) {
                    n0Var.f132153u.c();
                    return false;
                }
                n0Var.f132153u.d();
                return false;
            }
        };
        this.f132155w = new IListener<GameDebugSettingEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.game.GameEventListener$14
            {
                this.__eventId = 591188507;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                me meVar = ((GameDebugSettingEvent) iEvent).f51705g;
                int i16 = meVar.f213586a;
                com.tencent.mm.plugin.game.model.v.f132054a = meVar.f213587b;
                return false;
            }
        };
        this.f132156x = new IListener<GetGameDebugDownloaderTypeEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.game.GameEventListener$15
            {
                this.__eventId = -528556336;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ((GetGameDebugDownloaderTypeEvent) iEvent).f51743g.getClass();
                return false;
            }
        };
        this.f132157y = new IListener<GameWatchReportEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.game.GameEventListener$16
            {
                this.__eventId = 1648872377;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                GameWatchReportEvent gameWatchReportEvent = (GameWatchReportEvent) iEvent;
                Integer numValueOf = Integer.valueOf(gameWatchReportEvent.f51717g.f214641b);
                ye yeVar = gameWatchReportEvent.f51717g;
                m2.j("MicroMsg.GameEventListener", "opType = %d, opStatus = %d, appId = %s", numValueOf, Integer.valueOf(yeVar.f214642c), yeVar.f214640a);
                int i16 = yeVar.f214641b;
                if (i16 != 0) {
                    if (i16 == 2) {
                        com.tencent.mm.plugin.game.model.b0.b().e(yeVar.f214640a, yeVar.f214642c, false, yeVar.f214643d);
                    } else if (i16 != 6) {
                        td0.a.a().c(yeVar.f214640a, yeVar.f214641b, yeVar.f214642c, null, yeVar.f214643d);
                    } else {
                        com.tencent.mm.plugin.game.model.b0 b0VarB = com.tencent.mm.plugin.game.model.b0.b();
                        String str = yeVar.f214640a;
                        String str2 = yeVar.f214643d;
                        b0VarB.getClass();
                        td0.a.a().c(str, 6, 0, null, str2);
                    }
                }
                return false;
            }
        };
        this.f132158z = new IListener<PostSyncTaskEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.game.GameEventListener$17
            {
                this.__eventId = -790196534;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                com.tencent.mm.plugin.game.commlib.j.a().b(false, 2);
                return false;
            }
        };
        this.A = new IListener<ManualAuthEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.game.GameEventListener$18
            {
                this.__eventId = -199921540;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public /* bridge */ /* synthetic */ boolean callback(IEvent iEvent) {
                return false;
            }
        };
        this.B = new IListener<GameMsgDownloadImgEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.game.GameEventListener$19
            {
                this.__eventId = 110532958;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                GameMsgDownloadImgEvent gameMsgDownloadImgEvent = (GameMsgDownloadImgEvent) iEvent;
                te teVar = gameMsgDownloadImgEvent.f51712g;
                String str = teVar.f214157b;
                ue ueVar = gameMsgDownloadImgEvent.f51713h;
                ueVar.f214239a = g0.f131040b;
                int i16 = teVar.f214156a;
                boolean z16 = true;
                if (i16 == 1) {
                    aw2.d dVar = aw2.b.f10079a;
                    synchronized (dVar) {
                        if (!x8.K0(str)) {
                            if (!((ConcurrentHashMap) dVar.f10089d).containsKey(str) || !((Boolean) ((ConcurrentHashMap) dVar.f10089d).get(str)).booleanValue()) {
                                m2.j("MicroMsg.GameCacheUtil", "download entrance image start : %s", str);
                                ((ConcurrentHashMap) dVar.f10089d).put(str, Boolean.TRUE);
                            }
                        }
                        z16 = false;
                    }
                    ueVar.f214240b = z16;
                } else if (i16 == 2) {
                    aw2.d dVar2 = aw2.b.f10079a;
                    synchronized (dVar2) {
                        if (!x8.K0(str) && ((ConcurrentHashMap) dVar2.f10089d).containsKey(str)) {
                            m2.j("MicroMsg.GameCacheUtil", "download entrance image finish : %s", str);
                            ((ConcurrentHashMap) dVar2.f10089d).remove(str);
                        }
                    }
                }
                return false;
            }
        };
        this.C = new IListener<ShowGameCenterEntranceEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.game.GameEventListener$20
            {
                this.__eventId = 1446704624;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                synchronized (this) {
                    aw2.d dVar = aw2.b.f10079a;
                    aw2.c cVar = dVar.f10088c;
                    if (cVar.f10081a > 0 && cVar.f10084d > 0) {
                        cVar.f10082b = System.currentTimeMillis();
                        aw2.c cVar2 = dVar.f10088c;
                        long j16 = cVar2.f10083c;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        aw2.c cVar3 = dVar.f10088c;
                        cVar2.f10083c = j16 + (jCurrentTimeMillis - cVar3.f10084d);
                        m2.j("MicroMsg.GameEventListener", "enter game center, startTime:%d(ms), endTime:%d(ms), stayTime:%d(ms)", Long.valueOf(cVar3.f10081a), Long.valueOf(dVar.f10088c.f10082b), Long.valueOf(dVar.f10088c.f10083c));
                        aw2.c cVar4 = dVar.f10088c;
                        com.tencent.mm.game.report.l.e(a3.f181960a, 35, 0, 0, 91, 0, "", 901, 0, "", "", "", cVar4.f10081a / 1000, cVar4.f10082b / 1000, cVar4.f10083c / 1000);
                    }
                    aw2.c cVar5 = dVar.f10088c;
                    cVar5.f10081a = 0L;
                    cVar5.f10082b = 0L;
                    cVar5.f10083c = 0L;
                    cVar5.f10084d = 0L;
                }
                return false;
            }
        };
        this.D = new IListener<GamePBCacheEvent>(this, b0Var) { // from class: com.tencent.mm.plugin.game.GameEventListener$21
            {
                this.__eventId = 738480876;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ve veVar = ((GamePBCacheEvent) iEvent).f51714g;
                int i16 = veVar.f214351a;
                if (i16 == 1) {
                    if (x8.K0(veVar.f214352b)) {
                        return false;
                    }
                    veVar.f214353c = ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).sa().O0(veVar.f214352b);
                    m2.j("MicroMsg.GameEventListener", "get game cache, key:[%s]", veVar.f214352b);
                    return false;
                }
                if (i16 != 2) {
                    if (i16 != 3 || x8.K0(veVar.f214352b)) {
                        return false;
                    }
                    ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).sa().G0(veVar.f214352b);
                    m2.j("MicroMsg.GameEventListener", "delete game cache, key:[%s]", veVar.f214352b);
                    return false;
                }
                if (x8.K0(veVar.f214352b) || veVar.f214353c == null) {
                    return false;
                }
                ((p1) ((vt2.s1) bv4.n0.c(vt2.s1.class))).sa().S0(veVar.f214352b, veVar.f214353c);
                m2.j("MicroMsg.GameEventListener", "save game cache, key:[%s]", veVar.f214352b);
                return false;
            }
        };
    }

    public static void b(n0 n0Var, boolean z16) {
        if (n0Var.f132140e && !z16) {
            long jI1 = x8.i1();
            rg0.j1.u().d().x(y2.USERINFO_GAME_HIDE_ENTRANCE_RED_DOT_TIME_LONG, Long.valueOf(jI1));
            m2.j("MicroMsg.GameEventListener", "reset backup msg startTime:%d", Long.valueOf(jI1));
        }
        n0Var.f132140e = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f(com.tencent.mm.plugin.game.n0 r11) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.n0.f(com.tencent.mm.plugin.game.n0):void");
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (iEvent instanceof NotifyGameWebviewOperationEvent) {
            this.f132141f.e((NotifyGameWebviewOperationEvent) iEvent);
            return false;
        }
        if (iEvent instanceof GameDownloadReport4WebViewEvent) {
            return this.f132142g.callback((GameDownloadReport4WebViewEvent) iEvent);
        }
        if (iEvent instanceof QueryGameMessageEvent) {
            return this.f132145m.callback((QueryGameMessageEvent) iEvent);
        }
        if (iEvent instanceof SwitcherEvent) {
            return this.f132154v.callback((SwitcherEvent) iEvent);
        }
        if (iEvent instanceof GameCenterOperationEvent) {
            return this.f132146n.callback((GameCenterOperationEvent) iEvent);
        }
        if (iEvent instanceof GameJsApiCommandEvent) {
            return this.f132147o.callback((GameJsApiCommandEvent) iEvent);
        }
        if (iEvent instanceof OpenGameCenterEvent) {
            return this.f132148p.callback((OpenGameCenterEvent) iEvent);
        }
        if (iEvent instanceof ReportGameCenterEvent) {
            return this.f132149q.callback((ReportGameCenterEvent) iEvent);
        }
        if (iEvent instanceof ReportMsgClickEvent) {
            return this.f132150r.callback((ReportMsgClickEvent) iEvent);
        }
        if (iEvent instanceof GameDebugSettingEvent) {
            return this.f132155w.callback((GameDebugSettingEvent) iEvent);
        }
        if (iEvent instanceof GetGameDebugDownloaderTypeEvent) {
            return this.f132156x.callback((GetGameDebugDownloaderTypeEvent) iEvent);
        }
        if (iEvent instanceof GameCommOperationEvent) {
            return this.f132151s.callback((GameCommOperationEvent) iEvent);
        }
        if (iEvent instanceof GameWatchReportEvent) {
            return this.f132157y.callback((GameWatchReportEvent) iEvent);
        }
        if (iEvent instanceof PostSyncTaskEvent) {
            return this.f132158z.callback((PostSyncTaskEvent) iEvent);
        }
        if (iEvent instanceof ManualAuthEvent) {
            ((GameEventListener$18) this.A).getClass();
            return false;
        }
        if (iEvent instanceof GameMsgDownloadImgEvent) {
            return this.B.callback((GameMsgDownloadImgEvent) iEvent);
        }
        if (iEvent instanceof QueryGameLifeMsgEvent) {
            return this.f132143h.callback((QueryGameLifeMsgEvent) iEvent);
        }
        if (iEvent instanceof ShowGameCenterEntranceEvent) {
            return this.C.callback((ShowGameCenterEntranceEvent) iEvent);
        }
        if (iEvent instanceof GamePBCacheEvent) {
            return this.D.callback((GamePBCacheEvent) iEvent);
        }
        if (iEvent instanceof SetEntranceMsgExposureEvent) {
            return this.f132144i.callback((SetEntranceMsgExposureEvent) iEvent);
        }
        return false;
    }
}
