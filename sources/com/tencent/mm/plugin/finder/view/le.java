package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Map;
import wq4.al2;
import wq4.nk2;

/* loaded from: classes2.dex */
public final class le {
    public le(kotlin.jvm.internal.i iVar) {
    }

    public final void a(String source, String viewId, String titleStr, String subTitleStr, al2 al2Var, com.tencent.mm.plugin.finder.extension.reddot.ra raVar, sf2.j5 j5Var, oe reason) {
        String string;
        boolean z16;
        boolean z17;
        String string2;
        FinderItem feedObject;
        FinderObject feedObject2;
        FinderContact contact;
        FinderItem feedObject3;
        FinderObject feedObject4;
        nk2 nk2Var;
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(viewId, "viewId");
        kotlin.jvm.internal.o.g(titleStr, "titleStr");
        kotlin.jvm.internal.o.g(subTitleStr, "subTitleStr");
        kotlin.jvm.internal.o.g(reason, "reason");
        long j16 = (raVar == null || (nk2Var = raVar.N) == null) ? 0L : nk2Var.getLong(3);
        String str = raVar != null ? raVar.field_tipsId : null;
        if (str == null) {
            str = "";
        }
        String str2 = raVar != null ? raVar.field_tips_uuid : null;
        if (str2 == null) {
            str2 = "";
        }
        BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
        String sessionBuffer = (baseFinderFeed == null || (feedObject3 = baseFinderFeed.getFeedObject()) == null || (feedObject4 = feedObject3.getFeedObject()) == null) ? null : feedObject4.getSessionBuffer();
        String username = (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null || (contact = feedObject2.getContact()) == null) ? null : contact.getUsername();
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[12];
        lVarArr[0] = new oh5.l("finder_tab_context_id", (al2Var == null || (string2 = al2Var.getString(2)) == null) ? "" : string2);
        if (al2Var == null || (string = al2Var.getString(1)) == null) {
            string = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", string);
        lVarArr[2] = new oh5.l("comment_scene", al2Var != null ? Integer.valueOf(al2Var.getInteger(5)) : "");
        lVarArr[3] = new oh5.l("feed_id", ah0.v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
        lVarArr[4] = new oh5.l("session_buffer", sessionBuffer == null ? "" : sessionBuffer);
        lVarArr[5] = new oh5.l("finder_username", username == null ? "" : username);
        lVarArr[6] = new oh5.l("notice_feedid", ah0.v.t(j16));
        lVarArr[7] = new oh5.l("notice_title", titleStr);
        lVarArr[8] = new oh5.l("notice_subtitle", subTitleStr);
        lVarArr[9] = new oh5.l("notice_unexp_reason", Integer.valueOf(reason.f124744d));
        lVarArr[10] = new oh5.l("notice_tipsid", str);
        lVarArr[11] = new oh5.l("notice_tipsuuid", str2);
        Map mapJ = ph5.c1.j(lVarArr);
        String str3 = username;
        String str4 = sessionBuffer;
        ((kq1.a) vVar).gc(viewId, "view_unexp", mapJ, 1, false);
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
        }
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderPopupBubbleView", source + " reportUnexpose viewId=" + viewId + ", titleStr=" + titleStr + ", subTitleStr=" + subTitleStr + ", reason=" + reason + ",username=" + str3 + ",sessionBuffer=" + str4, null);
        }
    }
}
