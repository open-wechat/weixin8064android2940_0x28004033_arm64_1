package k42;

import android.os.SystemClock;
import b32.o1;
import com.tencent.mm.autogen.events.FinderWxSysNotificationEvent;
import com.tencent.mm.plugin.finder.extension.reddot.f2;
import com.tencent.mm.plugin.finder.storage.nd0;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.wechat.aff.finder.FinderPrefetchManager;
import dl.sd;
import dz0.w6;
import gf5.nl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import pp2.c9;
import pp2.f5;
import pp2.z8;
import rg0.j1;
import wq4.by0;
import wq4.dh2;
import wq4.dl2;
import wq4.ew0;
import wq4.fl2;
import wq4.gh2;
import wq4.hi2;
import wq4.hu2;
import wq4.hw0;
import wq4.jg5;
import wq4.jk2;
import wq4.jq2;
import wq4.js1;
import wq4.ju2;
import wq4.k91;
import wq4.kr2;
import wq4.lc2;
import wq4.lj2;
import wq4.lk2;
import wq4.mj2;
import wq4.mq2;
import wq4.ms0;
import wq4.nc2;
import wq4.nu0;
import wq4.og5;
import wq4.qj1;
import wq4.qw0;
import wq4.rj1;
import wq4.yd2;

/* loaded from: classes9.dex */
public final class m0 implements o1 {

    /* renamed from: d, reason: collision with root package name */
    public final n0 f286216d = new n0();

    public final void a(ms0 ms0Var, boolean z16) {
        ArrayList arrayList;
        lk2 lk2Var;
        ArrayList arrayList2;
        if (z16) {
            jg5 jg5Var = new jg5();
            com.tencent.mm.protobuf.g byteString = ms0Var.getByteString(1);
            jg5Var.parseFrom(byteString != null ? byteString.g() : null);
            StringBuilder sb6 = new StringBuilder("processGetFinderPopup revoke ");
            LinkedList list = jg5Var.getList(0);
            if (list != null) {
                arrayList2 = new ArrayList(ph5.d0.q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((og5) it.next()).getString(0));
                }
            } else {
                arrayList2 = null;
            }
            sb6.append(arrayList2);
            m2.j("Finder.SyncHandler", sb6.toString(), null);
            z8 z8VarKe = ((w6) bv4.n0.c(w6.class)).ke();
            LinkedList list2 = jg5Var.getList(0);
            kotlin.jvm.internal.o.f(list2, "getRevoked_finder_popup_info(...)");
            z8VarKe.N("Finder.SyncHandler", list2);
            return;
        }
        dh2 dh2Var = new dh2();
        com.tencent.mm.protobuf.g byteString2 = ms0Var.getByteString(1);
        dh2Var.parseFrom(byteString2 != null ? byteString2.g() : null);
        StringBuilder sb7 = new StringBuilder("processGetFinderPopup show popup ");
        LinkedList list3 = dh2Var.getList(0);
        if (list3 != null) {
            arrayList = new ArrayList(ph5.d0.q(list3, 10));
            Iterator it5 = list3.iterator();
            while (it5.hasNext()) {
                mq2 mq2Var = (mq2) ((gh2) it5.next()).getCustom(0);
                arrayList.add(j42.n0.e(mq2Var != null ? (lk2) mq2Var.getCustom(0) : null));
            }
        } else {
            arrayList = null;
        }
        sb7.append(arrayList);
        m2.j("Finder.SyncHandler", sb7.toString(), null);
        LinkedList list4 = dh2Var.getList(0);
        if (list4 != null) {
            Iterator it6 = list4.iterator();
            while (it6.hasNext()) {
                mq2 mq2Var2 = (mq2) ((gh2) it6.next()).getCustom(0);
                if (mq2Var2 != null && (lk2Var = (lk2) mq2Var2.getCustom(0)) != null) {
                    z8.u0(((w6) bv4.n0.c(w6.class)).ke(), lk2Var, "processGetFinderPopup", null, false, null, 28, null);
                }
            }
        }
    }

    @Override // b32.o1
    public void e1(ms0 cmdItem, int i16, int i17) {
        ArrayList arrayList;
        LinkedList linkedList;
        kotlin.jvm.internal.o.g(cmdItem, "cmdItem");
        int i18 = 0;
        int integer = cmdItem.getInteger(0);
        m2.j("Finder.SyncHandler", "cmdId=" + integer + " selector=" + i16 + " scene=" + i17, null);
        switch (integer) {
            case 103:
                ah0.v.K("processGetFollower", true, new k0(cmdItem, this));
                break;
            case 104:
                jk2 jk2Var = new jk2();
                com.tencent.mm.protobuf.g byteString = cmdItem.getByteString(1);
                jk2Var.parseFrom(byteString != null ? byteString.g() : null);
                m2.j("Finder.SyncHandler", "redDotEvent get red dot, showRed:" + jk2Var.getInteger(0), null);
                ((w6) bv4.n0.c(w6.class)).ke().G(jk2Var);
                break;
            case 105:
                by0 by0Var = new by0();
                com.tencent.mm.protobuf.g byteString2 = cmdItem.getByteString(1);
                by0Var.parseFrom(byteString2 != null ? byteString2.g() : null);
                m2.j("Finder.SyncHandler", "save svr_follow count " + by0Var.getInteger(0), null);
                j1.u().d().x(y2.USERINFO_FINDER_FOLLOW_COUNT_INT_SYNC, Integer.valueOf(by0Var.getInteger(0)));
                break;
            case 107:
                ah0.v.K("processSpamObj", true, new l0(cmdItem, this));
                break;
            case 108:
                hu2 hu2Var = new hu2();
                com.tencent.mm.protobuf.g byteString3 = cmdItem.getByteString(1);
                hu2Var.parseFrom(byteString3 != null ? byteString3.g() : null);
                int integer2 = hu2Var.getInteger(2) + hu2Var.getInteger(1) + hu2Var.getInteger(6) + hu2Var.getInteger(7) + hu2Var.getInteger(8);
                m2.j("Finder.SyncHandler", "redDotEvent new wx count info, msg count:" + hu2Var.getInteger(0) + ", comment:" + hu2Var.getInteger(2) + ", like:" + hu2Var.getInteger(1) + ", objectlike_like:" + hu2Var.getInteger(6) + ", objectrecommend_like:" + hu2Var.getInteger(7) + ", follow_accepted_count:" + hu2Var.getInteger(8) + ", headUrl:" + hu2Var.getString(4) + " totalCount=" + integer2 + " mentionMentionedCount:" + hu2Var.getInteger(11) + ',' + j42.n0.e((lk2) hu2Var.getCustom(5)) + '}', null);
                if (integer2 > 0) {
                    j1.u().d().x(y2.USERINFO_FINDER_FIND_MORE_UI_RED_DOT_BOOLEAN_SYNC, Boolean.TRUE);
                }
                j1.u().d().x(y2.USERINFO_FINDER_WX_MENTION_COMMENT_INT_SYNC, Integer.valueOf(hu2Var.getInteger(2)));
                j1.u().d().x(y2.USERINFO_FINDER_WX_MENTION_LIKE_INT_SYNC, Integer.valueOf(hu2Var.getInteger(1)));
                j1.u().d().x(y2.USERINFO_FINDER_WX_MENTION_OBJECT_LIEK_LIKE_INT_SYNC, Integer.valueOf(hu2Var.getInteger(6)));
                j1.u().d().x(y2.USERINFO_FINDER_WX_MENTION_OBJECT_RECOMMEND_LIKE_INT_SYNC, Integer.valueOf(hu2Var.getInteger(7)));
                j1.u().d().x(y2.USERINFO_FINDER_WX_MENTION_FOLLOW_ACCEPT_INT_SYNC, Integer.valueOf(hu2Var.getInteger(8)));
                j1.u().d().x(y2.USERINFO_FINDER_WX_MENTION_FRIEND_RECOMMEND_INT_SYNC, Integer.valueOf(hu2Var.getInteger(11)));
                j1.u().d().x(y2.USERINFO_FINDER_WX_MENTION_AVATAR_STRING_SYNC, hu2Var.getString(4));
                ((w6) bv4.n0.c(w6.class)).ke().N0(hu2Var);
                break;
            case 109:
                lc2 lc2Var = new lc2();
                if (cmdItem.getByteString(1) != null) {
                    com.tencent.mm.protobuf.g byteString4 = cmdItem.getByteString(1);
                    lc2Var.parseFrom(byteString4 != null ? byteString4.g() : null);
                    m2.j("Finder.SyncHandler", "processNotInterestedConfig config:" + lc2Var.getList(0), null);
                    j1.u().d().x(y2.USERINFO_FINDER_NOT_INTERESTED_CONFIG_STRING, x8.l(lc2Var.toByteArray()));
                    break;
                }
                break;
            case 112:
                hi2 hi2Var = new hi2();
                com.tencent.mm.protobuf.g byteString5 = cmdItem.getByteString(1);
                hi2Var.parseFrom(byteString5 != null ? byteString5.g() : null);
                m2.j("Finder.SyncHandler", "processPreFetch needPrefetch:" + hi2Var.getInteger(0) + " needShowRedDot:" + hi2Var.getInteger(1), null);
                break;
            case 113:
                boolean z16 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (cmdItem.getByteString(1) != null) {
                    jq2 jq2Var = new jq2();
                    com.tencent.mm.protobuf.g byteString6 = cmdItem.getByteString(1);
                    jq2Var.parseFrom(byteString6 != null ? byteString6.g() : null);
                    ((f2) ((w6) bv4.n0.c(w6.class)).ke()).Z0(jq2Var, "processTabRedDot");
                } else {
                    ah0.z.a(np2.b.f313277b, "FinderTabTips_Null", false, null, null, false, false, null, 124, null);
                }
                m2.j("Finder.SyncHandler", "process tab red dot scene:" + i17 + " cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
                break;
            case 114:
                try {
                    fl2 fl2Var = new fl2();
                    com.tencent.mm.protobuf.g byteString7 = cmdItem.getByteString(1);
                    fl2Var.parseFrom(byteString7 != null ? byteString7.g() : null);
                    ((w6) bv4.n0.c(w6.class)).ke().H0(fl2Var);
                    break;
                } catch (Exception e16) {
                    m2.m("Finder.SyncHandler", "", e16);
                    break;
                }
            case 116:
                try {
                    yd2 yd2Var = new yd2();
                    com.tencent.mm.protobuf.g byteString8 = cmdItem.getByteString(1);
                    yd2Var.parseFrom(byteString8 != null ? byteString8.g() : null);
                    dl2.c0.f214813a.i("FinderSync", yd2Var, true, Boolean.TRUE);
                    break;
                } catch (Exception e17) {
                    m2.m("Finder.SyncHandler", "", e17);
                    break;
                }
            case 117:
                try {
                    dl2 dl2Var = new dl2();
                    com.tencent.mm.protobuf.g byteString9 = cmdItem.getByteString(1);
                    dl2Var.parseFrom(byteString9 != null ? byteString9.g() : null);
                    c9.O(((w6) bv4.n0.c(w6.class)).ke(), "Finder.SyncHandler", dl2Var, null, 4, null);
                    break;
                } catch (Exception e18) {
                    m2.m("Finder.SyncHandler", "", e18);
                    break;
                }
            case 118:
                k91 k91Var = new k91();
                com.tencent.mm.protobuf.g byteString10 = cmdItem.getByteString(1);
                k91Var.parseFrom(byteString10 != null ? byteString10.g() : null);
                ((w6) ((f5) bv4.n0.c(f5.class))).Vf(k91Var, true, "FinderSyncHandler");
                break;
            case 119:
                try {
                    hw0 hw0Var = new hw0();
                    if (cmdItem.getByteString(1) != null) {
                        com.tencent.mm.protobuf.g byteString11 = cmdItem.getByteString(1);
                        hw0Var.parseFrom(byteString11 != null ? byteString11.g() : null);
                        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).lb(hw0Var, "FinderSync");
                        break;
                    }
                } catch (Exception e19) {
                    m2.o("Finder.SyncHandler", "", e19);
                    break;
                }
                break;
            case 120:
                qj1 qj1Var = new qj1();
                com.tencent.mm.protobuf.g byteString12 = cmdItem.getByteString(1);
                qj1Var.parseFrom(byteString12 != null ? byteString12.g() : null);
                LinkedList list = qj1Var.getList(0);
                kotlin.jvm.internal.o.f(list, "getLive_feature_reddot_infos(...)");
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    lk2 lk2Var = (lk2) ((rj1) it.next()).getCustom(i18);
                    if (lk2Var != null) {
                        StringBuilder sb6 = new StringBuilder("sync reddot ");
                        sb6.append(lk2Var.f404135e);
                        sb6.append(", showInfos = ");
                        LinkedList show_infos = lk2Var.f404137g;
                        kotlin.jvm.internal.o.f(show_infos, "show_infos");
                        ArrayList arrayList2 = new ArrayList(ph5.d0.q(show_infos, 10));
                        Iterator it5 = show_infos.iterator();
                        while (it5.hasNext()) {
                            arrayList2.add(((kr2) it5.next()).f403377i);
                        }
                        sb6.append(arrayList2);
                        sb6.append(", group Id = ");
                        sb6.append(lk2Var.f404148u);
                        m2.j("Finder.SyncHandler", sb6.toString(), null);
                        z8.u0(((w6) bv4.n0.c(w6.class)).ke(), lk2Var, "FinderSync", null, true, null, 20, null);
                        i18 = 0;
                    }
                }
                break;
            case 122:
                nc2 nc2Var = new nc2();
                com.tencent.mm.protobuf.g byteString13 = cmdItem.getByteString(1);
                nc2Var.parseFrom(byteString13 != null ? byteString13.g() : null);
                lk2 lk2Var2 = (lk2) nc2Var.getCustom(1);
                StringBuilder sb7 = new StringBuilder("processGetNotice reddot ");
                sb7.append(lk2Var2 != null ? Integer.valueOf(lk2Var2.f404135e) : null);
                sb7.append(", showInfos = ");
                if (lk2Var2 == null || (linkedList = lk2Var2.f404137g) == null) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
                    Iterator it6 = linkedList.iterator();
                    while (it6.hasNext()) {
                        arrayList.add(((kr2) it6.next()).f403377i);
                    }
                }
                sb7.append(arrayList);
                sb7.append(", group Id = ");
                sb7.append(lk2Var2 != null ? lk2Var2.f404148u : null);
                m2.j("Finder.SyncHandler", sb7.toString(), null);
                ((w6) bv4.n0.c(w6.class)).ke().x(nc2Var);
                break;
            case 123:
                lj2 lj2Var = new lj2();
                com.tencent.mm.protobuf.g byteString14 = cmdItem.getByteString(1);
                lj2Var.parseFrom(byteString14 != null ? byteString14.g() : null);
                LinkedList<nu0> list2 = lj2Var.getList(0);
                kotlin.jvm.internal.o.f(list2, "getCourse_info(...)");
                for (nu0 nu0Var : list2) {
                    if (nu0Var.getInteger(13) == 1) {
                        int iA = dl2.d0.f214826a.a(nu0Var.getLong(0));
                        ((w6) bv4.n0.c(w6.class)).Fe().x0(nu0Var.getLong(0));
                        m2.j("Finder.SyncHandler", "processGetFinderPurchaseCourse invalid %s ret %d", ah0.v.t(nu0Var.getLong(0)), Integer.valueOf(iA));
                        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                    } else {
                        dl2.d0 d0Var = dl2.d0.f214826a;
                        d0Var.c(d0Var.e(nu0Var));
                    }
                }
                m2.j("Finder.SyncHandler", "processGetFinderPurchaseCourse " + lj2Var.getList(0).size(), null);
                break;
            case 124:
                if (oc0.f120146a.n() == 1) {
                    qw0 qw0Var = new qw0();
                    com.tencent.mm.protobuf.g byteString15 = cmdItem.getByteString(1);
                    qw0Var.parseFrom(byteString15 != null ? byteString15.g() : null);
                    m2.j("Finder.SyncHandler", "processGetEntranceRedDot get entrance red dot, " + j42.n0.e((lk2) qw0Var.getCustom(0)), null);
                    ((w6) bv4.n0.c(w6.class)).ke().m(qw0Var);
                    break;
                }
                break;
            case 125:
                mj2 mj2Var = new mj2();
                com.tencent.mm.protobuf.g byteString16 = cmdItem.getByteString(1);
                mj2Var.parseFrom(byteString16 != null ? byteString16.g() : null);
                LinkedList<ew0> list3 = mj2Var.getList(0);
                kotlin.jvm.internal.o.f(list3, "getDrama_info(...)");
                for (ew0 ew0Var : list3) {
                    if (ew0Var.getInteger(13) == 1) {
                        int iA2 = dl2.d0.f214826a.a(ew0Var.getLong(0));
                        ((w6) bv4.n0.c(w6.class)).Fe().x0(ew0Var.getLong(0));
                        m2.j("Finder.SyncHandler", "processGetFinderPurchaseDrama invalid %s ret %d", ah0.v.t(ew0Var.getLong(0)), Integer.valueOf(iA2));
                        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    } else {
                        dl2.d0 d0Var2 = dl2.d0.f214826a;
                        nd0 nd0Var = new nd0();
                        nd0Var.field_topic_id = ew0Var.getLong(0);
                        nd0Var.field_dramaInfo = ew0Var;
                        nd0Var.field_courseInfo = new nu0();
                        d0Var2.c(nd0Var);
                    }
                }
                m2.j("Finder.SyncHandler", "processGetFinderPurchaseDrama " + mj2Var.getList(0).size(), null);
                break;
            case 126:
                a(cmdItem, false);
                break;
            case 127:
                a(cmdItem, true);
                break;
            case 128:
                ju2 ju2Var = new ju2();
                com.tencent.mm.protobuf.g byteString17 = cmdItem.getByteString(1);
                ju2Var.parseFrom(byteString17 != null ? byteString17.g() : null);
                m2.j("Finder.SyncHandler", "processGetWxPrivateSysMsgCount newCount: " + ju2Var.getInteger(0) + ", wording: " + ju2Var.getString(1) + ", time: " + ju2Var.getInteger(2), null);
                j1.u().d().x(y2.USERINFO_FINDER_WX_PRIVATE_SYS_MSG_TIME_INT_SYNC, Integer.valueOf(ju2Var.getInteger(2)));
                j1.u().d().x(y2.USERINFO_FINDER_WX_PRIVATE_SYS_MSG_UNREAD_COUNT_INT_SYNC, Integer.valueOf(ju2Var.getInteger(0)));
                j1.u().d().x(y2.USERINFO_FINDER_WX_PRIVATE_SYS_MSG_BRIEF_STRING_SYNC, ju2Var.getString(1));
                FinderWxSysNotificationEvent finderWxSysNotificationEvent = new FinderWxSysNotificationEvent();
                int integer3 = ju2Var.getInteger(0);
                sd sdVar = finderWxSysNotificationEvent.f51685g;
                sdVar.f214086c = integer3;
                sdVar.f214084a = ju2Var.getString(1);
                sdVar.f214085b = ju2Var.getInteger(2);
                finderWxSysNotificationEvent.e();
                ((w6) bv4.n0.c(w6.class)).ke().F(ju2Var.getInteger(0));
                break;
            case 129:
                com.tencent.mm.protobuf.g byteString18 = cmdItem.getByteString(1);
                if (byteString18 != null) {
                    nl nlVar = new nl();
                    nlVar.parseFrom(byteString18.g());
                    m2.j("Finder.SyncHandler", "EducationPageMgr new bie guide, flag1 = " + Long.valueOf(nlVar.f242794d) + ", flag2 = " + nlVar.f242795e, null);
                    bv4.n0.c(y20.i.class);
                    FinderPrefetchManager.getInstance().updateEduTipsSvrFlag(nlVar);
                    break;
                }
                break;
            case 133:
                if (((Number) ((o32.g) ((oh5.n) x52.nl.N6).getValue()).p()).intValue() == 1) {
                    m2.j("Finder.SyncHandler", "processGetFinderLiveMentionRedDot enable", null);
                    js1 js1Var = new js1();
                    com.tencent.mm.protobuf.g byteString19 = cmdItem.getByteString(1);
                    js1Var.parseFrom(byteString19 != null ? byteString19.g() : null);
                    lk2 lk2Var3 = (lk2) js1Var.getCustom(0);
                    if (lk2Var3 != null) {
                        StringBuilder sb8 = new StringBuilder("sync reddot ");
                        sb8.append(lk2Var3.f404135e);
                        sb8.append(", showInfos = ");
                        LinkedList show_infos2 = lk2Var3.f404137g;
                        kotlin.jvm.internal.o.f(show_infos2, "show_infos");
                        ArrayList arrayList3 = new ArrayList(ph5.d0.q(show_infos2, 10));
                        Iterator it7 = show_infos2.iterator();
                        while (it7.hasNext()) {
                            arrayList3.add(((kr2) it7.next()).f403377i);
                        }
                        sb8.append(arrayList3);
                        sb8.append(", group Id = ");
                        sb8.append(lk2Var3.f404148u);
                        m2.j("Finder.SyncHandler", sb8.toString(), null);
                        z8.u0(((w6) bv4.n0.c(w6.class)).ke(), lk2Var3, "FinderSync", null, true, null, 20, null);
                        break;
                    }
                } else {
                    m2.j("Finder.SyncHandler", "processGetFinderLiveMentionRedDot disable", null);
                    break;
                }
                break;
        }
        this.f286216d.e1(cmdItem, i16, i17);
    }
}
