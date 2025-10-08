package k42;

import android.database.Cursor;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import dz0.qa;
import f12.a1;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import nt0.f8;
import nt0.kc;
import nt0.w7;
import r53.i3;
import r53.k4;
import rd5.t0;
import rg0.j1;
import v52.h2;
import v52.k2;
import wq4.b4;
import wq4.mw2;
import wq4.oy0;
import wq4.xn;

/* loaded from: classes9.dex */
public final class z implements k4 {
    @Override // r53.a
    public void b(com.tencent.mm.modelbase.p0 p0Var, i8 i8Var, Map map) {
        String string;
        String strOptString;
        kotlin.jvm.internal.h0 h0Var;
        z52.k kVarO0;
        boolean z16;
        boolean z17;
        com.tencent.mm.protobuf.g gVar;
        com.tencent.mm.modelbase.p0 addMsgInfo = p0Var;
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        kotlin.jvm.internal.o.d(map);
        String str = (String) map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.live_id");
        boolean z18 = x8.f182599a;
        String str2 = str == null ? "" : str;
        String str3 = (String) map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.object_id");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.object_nonce_id");
        if (str4 == null) {
            str4 = "";
        }
        String str5 = (String) map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.revoke_id");
        if (str5 == null) {
            str5 = "";
        }
        String str6 = (String) map.get(".msg.appmsg.extinfo.notifymsg.live_widget.status");
        if (str6 == null) {
            str6 = "";
        }
        int iD1 = x8.D1(str6, 0);
        String str7 = (String) map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.tips_id");
        if (str7 == null) {
            str7 = "";
        }
        String str8 = (String) map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.delivery_time");
        if (str8 == null) {
            str8 = "";
        }
        long jE1 = x8.E1(str8);
        kotlin.jvm.internal.o.d(i8Var);
        long msgId = i8Var.getMsgId();
        String str9 = (String) map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.control_flag");
        if (str9 == null) {
            str9 = "";
        }
        int iD12 = x8.D1(str9, 0);
        boolean zB = kotlin.jvm.internal.o.b(map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.not_filter_by_live_id"), "1");
        ((a1) ((qa) bv4.n0.c(qa.class))).getClass();
        k2 k2Var = k2.f378536a;
        String str10 = str4;
        ((t0) t0.f344539d).a(new h2(i8Var));
        oy0 oy0Var = new oy0();
        Object obj = addMsgInfo.f66641g;
        if (obj instanceof com.tencent.mm.modelbase.m0) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.modelbase.IFunctionMessageExtension.FetchAddMsgParams");
            xn xnVar = ((com.tencent.mm.modelbase.m0) obj).f66597a;
            if (xnVar != null && (gVar = xnVar.f414489e) != null) {
                try {
                    oy0Var.parseFrom(gVar.g());
                } catch (IOException unused) {
                }
            }
        }
        Iterator it = oy0Var.getList(0).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            mw2 mw2Var = (mw2) it.next();
            Iterator it5 = it;
            if (mw2Var.getLong(1) == addMsgInfo.f66635a.f395294r) {
                string = mw2Var.getString(3);
                if (string == null) {
                    break;
                }
            } else {
                addMsgInfo = p0Var;
                it = it5;
            }
        }
        string = "";
        String str11 = (String) map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.force_push_info");
        if (str11 == null) {
            str11 = "";
        }
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        String str12 = (String) map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.notice_id");
        if (str12 == null) {
            str12 = "";
        }
        h0Var2.f292782d = str12;
        if ((str11.length() > 0 ? str11 : null) != null) {
            strOptString = new lf0.g(str11).optString("forcePushId");
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        } else {
            strOptString = "";
        }
        String str13 = (String) map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.ctrlinfo_type");
        if (str13 == null) {
            str13 = "";
        }
        int iD13 = x8.D1(str13, 0);
        String str14 = (String) map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.by_pass_info");
        if (str14 == null) {
            str14 = "";
        }
        z52.k kVar = new z52.k();
        if (str5.length() > 0) {
            h0Var = h0Var2;
        } else {
            h0Var = h0Var2;
            str5 = "fakeRevoid_" + kc.e();
        }
        kVar.field_revokeId = str5;
        kVar.field_exposureStatus = 0;
        kVar.field_msgId = msgId;
        kVar.field_liveStatus = iD1;
        byte[] bytes = string.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        kVar.field_businessBuf = bytes;
        kVar.field_insertTime = jE1;
        kVar.field_tipsId = str7;
        kVar.field_liveId = str2;
        kVar.field_controlFlag = iD12;
        kVar.field_forcePushId = strOptString;
        kVar.field_ctrlInfoType = iD13;
        kVar.field_bypInfo = str14;
        kVar.field_feedId = str3;
        kotlin.jvm.internal.h0 h0Var3 = h0Var;
        kVar.field_noticeId = (String) h0Var3.f292782d;
        dd2.l lVarDd = ((v4) bv4.n0.c(v4.class)).dd();
        boolean z19 = !zB;
        lVarDd.getClass();
        if (z19) {
            String str15 = kVar.field_liveId;
            if (x8.K0(str15)) {
                kVarO0 = new z52.k();
            } else {
                Cursor cursorJ = lVarDd.f210257e.j("select *, rowid from FinderLiveNotifyExposureInfo where liveId = '" + str15 + "'", null);
                z52.k kVar2 = new z52.k();
                kVar2.field_liveId = str15;
                if (cursorJ != null) {
                    if (cursorJ.moveToFirst()) {
                        kVar2.convertFrom(cursorJ);
                    }
                    cursorJ.close();
                }
                kVarO0 = kVar2;
            }
        } else {
            kVarO0 = lVarDd.O0(kVar.field_revokeId);
        }
        if (z19) {
            z16 = true;
        } else {
            z16 = true;
            kVarO0.field_exposureStatus = 1;
        }
        if (kVarO0.systemRowid == -1) {
            z17 = false;
            m2.j("MicroMsg.FinderLiveNotifyExposureInfoStorage", "onReceiveFinderNotify insert " + lVarDd.insertNotify(kVar, false) + " tipsId " + kVar.field_tipsId + " liveID " + kVar.field_liveId + " field_tipsId " + kVar.field_tipsId + "field_revokeId " + kVar.field_revokeId + " msgid " + kVar.field_msgId, null);
        } else {
            z17 = false;
            m2.j("MicroMsg.FinderLiveNotifyExposureInfoStorage", "onReceiveFinderNotify already insert msgId = " + kVar.field_msgId + " info.systemRowid " + kVarO0.systemRowid, null);
        }
        Object element = h0Var3.f292782d;
        kotlin.jvm.internal.o.f(element, "element");
        if (((CharSequence) element).length() == 0) {
            z17 = z16;
        }
        if (z17) {
            w7 w7Var = ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d;
            kotlin.jvm.internal.o.e(w7Var, "null cannot be cast to non-null type com.tencent.mm.model.IOnNewMsgNotify");
            ((f8) w7Var).a(i8Var);
        }
        m2.j("FinderLiveNotifyMsgInterceptor", "afterMsgInsert forcePushId:" + strOptString + ", noticeId:" + ((String) h0Var3.f292782d), null);
        ((t0) t0.f344539d).a(new y(map, iD1, str3, str2, str10, h0Var3, this));
    }

    @Override // r53.a
    public boolean f(com.tencent.mm.modelbase.p0 addMsgInfo, i8 i8Var, Map map) {
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        if (i8Var != null) {
            i8Var.G1("notifymessage");
        }
        if (map == null) {
            return false;
        }
        String str = (String) map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.live_id");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        String str2 = (String) map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.revoke_id");
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) map.get(".msg.appmsg.extinfo.notifymsg.live_widget.status");
        if (str3 == null) {
            str3 = "";
        }
        int iD1 = x8.D1(str3, 0);
        String str4 = (String) map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.force_push_info");
        String str5 = str4 != null ? str4 : "";
        m2.j("FinderLiveNotifyMsgInterceptor", "liveStatus = " + iD1 + ",expiredTime = " + ((str5.length() > 0 ? str5 : null) != null ? new lf0.g(str5).optLong("expiredTime") : -1L), null);
        if (kotlin.jvm.internal.o.b(map.get(".msg.appmsg.extinfo.notifymsg.tipsinfo.not_filter_by_live_id"), "1")) {
            z52.k kVarO0 = ((v4) bv4.n0.c(v4.class)).dd().O0(str2);
            m2.j("FinderLiveNotifyMsgInterceptor", "notFilterByLiveId," + str + ' ' + str2 + ' ' + kVarO0.systemRowid, null);
            return kVarO0.systemRowid == -1;
        }
        b4 b4Var = addMsgInfo.f66635a;
        i8 i8VarH2 = ((u1) ((i3) j1.s(i3.class))).Ka().H2(yy0.j1.g(b4Var.f395284e), b4Var.f395294r);
        m2.j("FinderLiveNotifyMsgInterceptor", "[FINDER_SERVICE_NOTIFY_FOLLOW_LIVE]  liveId " + str + " revokeId " + str2 + " info.systemRowid " + i8VarH2.systemRowid, null);
        boolean z17 = i8VarH2.systemRowid == -1;
        if (!z17) {
            m2.j("FinderLiveNotifyMsgInterceptor", "[FINDER_SERVICE_NOTIFY_FOLLOW_LIVE]  this msg has been insert", null);
        }
        return z17;
    }
}
