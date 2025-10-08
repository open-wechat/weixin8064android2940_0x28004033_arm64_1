package hq3;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.autogen.events.ShakeCardMsgNotifyEvent;
import com.tencent.mm.plugin.shake.ui.ShakeReportUI;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import nt0.n8;

/* loaded from: classes9.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    public List f264381a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final String f264382b;

    public i() {
        this.f264382b = "";
        this.f264382b = iq3.a.d();
    }

    public boolean a(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public void b() {
        e eVar;
        if (this.f264381a == null) {
            return;
        }
        for (int i16 = 0; i16 < ((ArrayList) this.f264381a).size(); i16++) {
            WeakReference weakReference = (WeakReference) ((ArrayList) this.f264381a).get(i16);
            if (weakReference != null && (eVar = (e) weakReference.get()) != null) {
                ShakeReportUI shakeReportUI = (ShakeReportUI) eVar;
                iq3.a.a();
                shakeReportUI.g7();
                shakeReportUI.j7();
                shakeReportUI.h7();
            }
        }
    }

    public void c(String str, long j16, int i16) {
        h hVar;
        f fVar;
        m2.j("MicroMsg.ShakeCardMsgMgr", "msg_id is " + j16, null);
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.ShakeCardMsgMgr", "onReceive() msgText is empty", null);
            return;
        }
        if (i16 == 0) {
            m2.j("MicroMsg.ShakeCardMsgMgr", "onReceive() msgText is MSG_TYPE_ENTRANCE", null);
            Map mapC = da.c(str, "sysmsg", null);
            if (mapC == null) {
                fVar = null;
            } else {
                fVar = new f();
                String str2 = (String) mapC.get(".sysmsg.begintime");
                if (TextUtils.isEmpty(str2) || !a(str2)) {
                    m2.e("MicroMsg.ShakeCardMsgMgr", "parseEntrancedMsgFromMsgXml begintime is " + str2, null);
                    fVar.f264371a = 0;
                } else {
                    fVar.f264371a = x8.O(str2, 0);
                }
                String str3 = (String) mapC.get(".sysmsg.endtime");
                if (TextUtils.isEmpty(str3) || !a(str3)) {
                    m2.e("MicroMsg.ShakeCardMsgMgr", "parseEntrancedMsgFromMsgXml endtime is " + str3, null);
                    fVar.f264372b = 0;
                } else {
                    fVar.f264372b = x8.O(str3, 0);
                }
                fVar.f264373c = (String) mapC.get(".sysmsg.entrancename");
                String str4 = (String) mapC.get(".sysmsg.activitytype");
                if (TextUtils.isEmpty(str4) || !a(str4)) {
                    fVar.f264374d = 1;
                } else {
                    fVar.f264374d = x8.O(str4, 0);
                }
                m2.j("MicroMsg.ShakeCardMsgMgr", "parseEntrancedMsgFromMsgXml activitytype is " + str4, null);
                String str5 = (String) mapC.get(".sysmsg.flowcontrollevelmin");
                if (TextUtils.isEmpty(str5) || !a(str5)) {
                    m2.e("MicroMsg.ShakeCardMsgMgr", "parseEntrancedMsgFromMsgXml flowcontrollevelmin is " + str5, null);
                    fVar.f264375e = 0;
                } else {
                    fVar.f264375e = x8.O(str5, 0);
                }
                fVar.f264377g = (String) mapC.get(".sysmsg.shakecardentrancetip");
                String str6 = (String) mapC.get(".sysmsg.flowcontrollevelmax");
                if (TextUtils.isEmpty(str6) || !a(str6)) {
                    m2.e("MicroMsg.ShakeCardMsgMgr", "parseEntrancedMsgFromMsgXml flowcontrollevelmax is " + str6, null);
                    fVar.f264376f = 0;
                } else {
                    fVar.f264376f = x8.O(str6, 0);
                }
            }
            if (fVar == null) {
                m2.e("MicroMsg.ShakeCardMsgMgr", "saveEntranceMsg msg == null", null);
            } else {
                m2.j("MicroMsg.ShakeCardMsgMgr", "saveEntranceMsg msg", null);
                if (!iq3.a.g()) {
                    m2.j("MicroMsg.ShakeCardMsgMgr", "saveEntranceMsg isShakeCardEntranceOpen is false", null);
                }
                m2.j("MicroMsg.ShakeCardMsgMgr", "saveEntranceMsg begintime:" + fVar.f264371a + "  endtime:" + fVar.f264372b + "  flowlevelmin:" + fVar.f264375e + "  flowlevelmax:" + fVar.f264376f + " entrancename:" + fVar.f264373c + " activitytype:" + fVar.f264374d, null);
                n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_BEGIN_TIME_INT_SYNC, Integer.valueOf(fVar.f264371a));
                n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_END_TIME_INT_SYNC, Integer.valueOf(fVar.f264372b));
                n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_NAME_STRING_SYNC, fVar.f264373c);
                n8.b().q().x(y2.USERINFO_SHAKE_CARD_ACTIVITY_TYPE_INT_SYNC, Integer.valueOf(fVar.f264374d));
                n8.b().q().x(y2.USERINFO_SHAKE_CARD_FLOW_CONTROL_LEVEL_MIN_INT_SYNC, Integer.valueOf(fVar.f264375e));
                n8.b().q().x(y2.USERINFO_SHAKE_CARD_FLOW_CONTROL_LEVEL_MAX_INT_SYNC, Integer.valueOf(fVar.f264376f));
                n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_TIP_STRING_SYNC, fVar.f264377g);
            }
            new ShakeCardMsgNotifyEvent().e();
        } else if (i16 == 1) {
            m2.j("MicroMsg.ShakeCardMsgMgr", "onReceive() msgText is MSG_TYPE_RED_DOT", null);
            Map mapC2 = da.c(str, "sysmsg", null);
            if (mapC2 == null) {
                hVar = null;
            } else {
                hVar = new h();
                hVar.f264378a = (String) mapC2.get(".sysmsg.reddotid");
                hVar.f264379b = (String) mapC2.get(".sysmsg.reddotdesc");
                hVar.f264380c = (String) mapC2.get(".sysmsg.reddottext");
            }
            if (hVar == null) {
                m2.e("MicroMsg.ShakeCardMsgMgr", "saveRedDotMsg msg == null", null);
            } else {
                m2.j("MicroMsg.ShakeCardMsgMgr", "saveRedDotMsg msg reddotid is " + hVar.f264378a, null);
                StringBuilder sb6 = new StringBuilder("saveRedDotMsg pre reddotid is ");
                String str7 = this.f264382b;
                sb6.append(str7);
                m2.j("MicroMsg.ShakeCardMsgMgr", sb6.toString(), null);
                if (TextUtils.isEmpty(hVar.f264378a)) {
                    m2.j("MicroMsg.ShakeCardMsgMgr", "msg.reddotid is empty", null);
                } else if (TextUtils.isEmpty(str7)) {
                    m2.j("MicroMsg.ShakeCardMsgMgr", "redDotId is empty, msg.reddotid is not empty", null);
                    ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                    ke0.a.g().p(262154, true);
                    n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_RED_DOT_ID_STRING_SYNC, hVar.f264378a);
                    n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_RED_DOT_DESC_STRING_SYNC, hVar.f264379b);
                    n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_RED_DOT_TEXT_STRING_SYNC, hVar.f264380c);
                    b();
                } else if (!str7.equals(hVar.f264378a)) {
                    m2.j("MicroMsg.ShakeCardMsgMgr", "redDotId and msg.reddotid is not empty, but no equals", null);
                    ((w20.e) ((x20.i) n0.c(x20.i.class))).getClass();
                    ke0.a.g().p(262154, true);
                    n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_RED_DOT_ID_STRING_SYNC, hVar.f264378a);
                    n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_RED_DOT_DESC_STRING_SYNC, hVar.f264379b);
                    n8.b().q().x(y2.USERINFO_SHAKE_CARD_ENTRANCE_RED_DOT_TEXT_STRING_SYNC, hVar.f264380c);
                    b();
                } else if (str7.equals(hVar.f264378a)) {
                    m2.j("MicroMsg.ShakeCardMsgMgr", "redDotId equals msg.reddotid", null);
                }
            }
            new ShakeCardMsgNotifyEvent().e();
        }
        iq3.a.a();
    }
}
