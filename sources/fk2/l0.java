package fk2;

import com.tencent.mm.autogen.mmdata.rpt.FinderExtClinkExposeStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderItemExposeStruct;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.w6;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.ex0;

/* loaded from: classes2.dex */
public final class l0 {
    public l0(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:332:0x02b4 A[Catch: Exception -> 0x0302, TryCatch #5 {Exception -> 0x0302, blocks: (B:325:0x02a5, B:327:0x02a9, B:339:0x02d7, B:342:0x02e1, B:347:0x02ec, B:349:0x02f7, B:348:0x02f2, B:332:0x02b4, B:334:0x02c6, B:336:0x02ca, B:338:0x02d3), top: B:419:0x02a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:341:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x02f2 A[Catch: Exception -> 0x0302, TryCatch #5 {Exception -> 0x0302, blocks: (B:325:0x02a5, B:327:0x02a9, B:339:0x02d7, B:342:0x02e1, B:347:0x02ec, B:349:0x02f7, B:348:0x02f2, B:332:0x02b4, B:334:0x02c6, B:336:0x02ca, B:338:0x02d3), top: B:419:0x02a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0322 A[Catch: Exception -> 0x0332, TryCatch #4 {Exception -> 0x0332, blocks: (B:352:0x0307, B:355:0x0311, B:360:0x031c, B:362:0x0327, B:361:0x0322), top: B:417:0x0307 }] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0347 A[Catch: Exception -> 0x0380, TryCatch #0 {Exception -> 0x0380, blocks: (B:365:0x0336, B:370:0x0341, B:371:0x0347), top: B:409:0x0336 }] */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x03c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(fk2.l0 r17, wq4.al2 r18, long r19, int r21, java.lang.String r22, long r23, e32.a r25, g42.c r26, g42.b r27, int r28, java.lang.Object r29) {
        /*
            Method dump skipped, instructions count: 1030
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.l0.b(fk2.l0, wq4.al2, long, int, java.lang.String, long, e32.a, g42.c, g42.b, int, java.lang.Object):void");
    }

    public final JSONObject a(int i16, String... values) throws JSONException {
        kotlin.jvm.internal.o.g(values, "values");
        JSONObject jSONObject = new JSONObject();
        if (i16 == 4) {
            jSONObject.put("len", values[0]);
            jSONObject.put("idx_last", values[1]);
            jSONObject.put("idx_now", values[2]);
            jSONObject.put("is_video", values[3]);
            jSONObject.put("video_play_percent", values[4]);
            jSONObject.put("video_replay_count", values[5]);
            jSONObject.put("idx_type", values[6]);
        } else if (i16 == 8) {
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, values[0]);
        } else if (i16 == 10) {
            jSONObject.put("type", values[0]);
            jSONObject.put(gl.d4.COL_USERNAME, values[1]);
        } else if (i16 == 13 || i16 == 15 || i16 == 16) {
            jSONObject.put("type", values[0]);
        }
        return jSONObject;
    }

    public final void c(al2 contextObj, d4 record, int i16) {
        String username;
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(record, "record");
        FinderItem finderItem = record.f230255c;
        if (finderItem != null) {
            FinderItemExposeStruct finderItemExposeStruct = new FinderItemExposeStruct();
            finderItemExposeStruct.f54139d = finderItemExposeStruct.b("FeedId", ah0.v.t(finderItem.getId()), true);
            finderItemExposeStruct.f54140e = finderItem.getMediaType();
            int i17 = 0;
            finderItemExposeStruct.f54141f = finderItemExposeStruct.b("SessionId", contextObj.getString(0), true);
            finderItemExposeStruct.f54161z = contextObj.getInteger(5);
            finderItemExposeStruct.f54142g = record.f230263g;
            finderItemExposeStruct.f54143h = finderItem.getLikeCount();
            finderItemExposeStruct.f54144i = finderItem.getCommentCount();
            finderItemExposeStruct.f54145j = finderItemExposeStruct.b("topic", wk5.i0.r(f3.f230312r.a(finderItem), ",", ";", false), true);
            String recommendReason = finderItem.getFeedObject().getRecommendReason();
            String str = "";
            if (recommendReason == null) {
                recommendReason = "";
            }
            finderItemExposeStruct.f54146k = finderItemExposeStruct.b("recommendWording", wk5.i0.r(recommendReason, ",", ";", false), true);
            finderItemExposeStruct.f54147l = kotlin.jvm.internal.o.b(finderItem.getUserName(), np2.c.f(contextObj)) ? 1L : 0L;
            finderItemExposeStruct.f54148m = finderItem.getCreateTime();
            if (finderItem.getLocation().getFloat(1) > 0.0f && finderItem.getLocation().getFloat(0) > 0.0f) {
                finderItemExposeStruct.f54149n = 1L;
            }
            finderItemExposeStruct.f54150o = finderItem.getMediaList().size();
            if (finderItem.getMediaType() == 4 && finderItem.getMediaList().size() > 0) {
                finderItemExposeStruct.f54151p = finderItem.getMediaList().get(0).getInteger(3);
            }
            finderItemExposeStruct.f54152q = record.f230269j - record.f230253b;
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            finderItemExposeStruct.f54153r = 5L;
            finderItemExposeStruct.f54154s = finderItem.getFeedObject().getRecommendType();
            finderItemExposeStruct.f54155t = finderItemExposeStruct.b("FeedUsername", finderItem.getUserName(), true);
            finderItemExposeStruct.f54156u = finderItem.getFeedObject().getOrgRecommendType();
            String warnWording = finderItem.getFeedObject().getWarnWording();
            if (warnWording == null) {
                warnWording = "";
            }
            finderItemExposeStruct.f54157v = finderItemExposeStruct.b("NoticeWording", warnWording, true);
            finderItemExposeStruct.f54158w = finderItem.getFeedObject().getWarnFlag();
            finderItemExposeStruct.f54159x = i16;
            String string = contextObj.getString(1);
            if (string == null) {
                string = "";
            }
            finderItemExposeStruct.f54160y = finderItemExposeStruct.b("ContextId", string, true);
            finderItemExposeStruct.A = finderItemExposeStruct.b("ClickFeedId", ah0.v.t(contextObj.getLong(6)), true);
            String string2 = contextObj.getString(3);
            if (string2 == null) {
                string2 = "";
            }
            finderItemExposeStruct.B = finderItemExposeStruct.b("ClickFeedContextId", string2, true);
            String string3 = contextObj.getString(2);
            if (string3 == null) {
                string3 = "";
            }
            finderItemExposeStruct.C = finderItemExposeStruct.b("ClickTabContextId", string3, true);
            finderItemExposeStruct.D = record.f230265h;
            finderItemExposeStruct.E = qp2.j.f338748r.b(contextObj.getInteger(5));
            finderItemExposeStruct.F = finderItemExposeStruct.b("SessionBuffer", ((f3) bv4.n0.c(f3.class)).Md(finderItem.getId(), contextObj.getInteger(5)), true);
            LinkedList linkedListH = jm2.m1.f281151h.h(finderItem.getFeedObject());
            finderItemExposeStruct.G = linkedListH.size();
            if (linkedListH.size() > 3) {
                finderItemExposeStruct.H = 3L;
            } else {
                finderItemExposeStruct.H = linkedListH.size();
            }
            finderItemExposeStruct.I = finderItemExposeStruct.b("ExpoFriendLikeUserList", "", true);
            for (Object obj : linkedListH) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                FinderCommentInfo finderCommentInfo = (FinderCommentInfo) obj;
                if (i17 <= 2) {
                    finderItemExposeStruct.I = finderItemExposeStruct.b("ExpoFriendLikeUserList", finderItemExposeStruct.I + finderCommentInfo.getUsername() + '|', true);
                }
                i17 = i18;
            }
            finderItemExposeStruct.f54138J = finderItem.getFeedObject().getCommentList().size();
            LinkedList<FinderCommentInfo> commentList = finderItem.getFeedObject().getCommentList();
            kotlin.jvm.internal.o.f(commentList, "getCommentList(...)");
            FinderCommentInfo finderCommentInfo2 = (FinderCommentInfo) ph5.n0.X(commentList);
            if (finderCommentInfo2 != null && (username = finderCommentInfo2.getUsername()) != null) {
                str = username;
            }
            finderItemExposeStruct.K = finderItemExposeStruct.b("ExpoCommentUser", str, true);
            if (finderItem.isMsgLikeEvent()) {
                finderItemExposeStruct.L = finderItem.getFeedObject().getIncFriendLikeCount();
            }
            LinkedList<FinderCommentInfo> commentList2 = finderItem.getFeedObject().getCommentList();
            kotlin.jvm.internal.o.f(commentList2, "getCommentList(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : commentList2) {
                if (((w6) bv4.n0.c(w6.class)).Ye(((FinderCommentInfo) obj2).getUsername())) {
                    arrayList.add(obj2);
                }
            }
            finderItemExposeStruct.M = arrayList.size();
            finderItemExposeStruct.N = finderItem.getFeedObject().getCommentList().size();
            finderItemExposeStruct.l();
            ((f3) bv4.n0.c(f3.class)).Dg(finderItemExposeStruct);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:184:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0201  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(wq4.al2 r19, fk2.t4 r20, org.json.JSONObject r21, boolean r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 584
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.l0.d(wq4.al2, fk2.t4, org.json.JSONObject, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(wq4.al2 r19, fk2.d4 r20) {
        /*
            Method dump skipped, instructions count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fk2.l0.e(wq4.al2, fk2.d4):void");
    }

    public final void f(al2 contextObj, d4 record) {
        String string;
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        kotlin.jvm.internal.o.g(record, "record");
        FinderItem finderItem = record.f230255c;
        if (finderItem == null || !finderItem.getShowExtendLink()) {
            return;
        }
        FinderExtClinkExposeStruct finderExtClinkExposeStruct = new FinderExtClinkExposeStruct();
        finderExtClinkExposeStruct.f53903d = finderExtClinkExposeStruct.b("Feedid", ah0.v.t(finderItem.field_id), true);
        finderExtClinkExposeStruct.f53904e = finderExtClinkExposeStruct.b("SessionId", contextObj.getString(0), true);
        finderExtClinkExposeStruct.f53905f = finderExtClinkExposeStruct.b("Contextid", contextObj.getString(1), true);
        ex0 extReading = finderItem.getExtReading();
        if (extReading == null || (string = extReading.getString(0)) == null) {
            string = "";
        }
        finderExtClinkExposeStruct.f53906g = finderExtClinkExposeStruct.b("Url", string, true);
        finderExtClinkExposeStruct.f53907h = 1L;
        finderExtClinkExposeStruct.f53908i = 1L;
        finderExtClinkExposeStruct.f53910k = finderExtClinkExposeStruct.b("clicktabcontextid", contextObj.getString(2), true);
        finderExtClinkExposeStruct.f53911l = contextObj.getInteger(5);
        finderExtClinkExposeStruct.f53912m = finderExtClinkExposeStruct.b("sessionBuffer", ((f3) bv4.n0.c(f3.class)).Md(finderItem.getId(), contextObj.getInteger(5)), true);
        finderExtClinkExposeStruct.k();
    }
}
