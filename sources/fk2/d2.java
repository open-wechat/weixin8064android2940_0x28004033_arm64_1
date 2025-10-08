package fk2;

import android.content.res.Resources;
import com.tencent.mm.autogen.events.FinderPostStatusEvent;
import com.tencent.mm.autogen.mmdata.rpt.FinderPostMentionInfoStruct;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import dl.uc;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import wq4.k04;

/* loaded from: classes13.dex */
public final class d2 implements im2.u0 {
    @Override // im2.u0
    public void onPostErr(long j16, boolean z16) throws JSONException, Resources.NotFoundException {
        k2 k2Var = k2.f230402a;
        FinderItem finderItemF = dl2.t.f214868a.f(j16);
        if (finderItemF != null) {
            k2Var.E(finderItemF, false);
        }
        FinderPostStatusEvent finderPostStatusEvent = new FinderPostStatusEvent();
        uc ucVar = finderPostStatusEvent.f51661g;
        ucVar.f214234a = j16;
        ucVar.f214235b = false;
        finderPostStatusEvent.e();
    }

    @Override // im2.u0
    public void onPostFakeOk(long j16) {
    }

    @Override // im2.u0
    public void onPostNotify(long j16, boolean z16) {
        if (z16) {
            return;
        }
        FinderPostStatusEvent finderPostStatusEvent = new FinderPostStatusEvent();
        uc ucVar = finderPostStatusEvent.f51661g;
        ucVar.f214234a = j16;
        ucVar.f214235b = false;
        finderPostStatusEvent.e();
    }

    @Override // im2.u0
    public void onPostOk(long j16, long j17) throws JSONException, Resources.NotFoundException {
        FinderFeedReportObject finderFeedReportObject;
        k2 k2Var = k2.f230402a;
        FinderItem finderItemH = cl2.k.f24702a.h(j17);
        if (finderItemH != null) {
            jb0.u uVar = (jb0.u) bv4.n0.c(jb0.u.class);
            long uploadCost = finderItemH.field_reportObject != null ? r7.getUploadCost() : 0L;
            ((ib0.m) uVar).getClass();
            com.tencent.mm.plugin.vlog.model.b0 b0Var = com.tencent.mm.plugin.vlog.model.b0.f165476a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderVideoShell", "markCdnUploadCost", null);
            if (com.tencent.mm.plugin.vlog.model.b0.f165491p <= 0) {
                com.tencent.mm.plugin.vlog.model.b0.f165491p = uploadCost;
            }
            ((ib0.m) ((jb0.u) bv4.n0.c(jb0.u.class))).fa();
            k2Var.E(finderItemH, true);
            f3 f3Var = (f3) bv4.n0.c(f3.class);
            f3Var.getClass();
            if (!finderItemH.isQAFeed() && (finderFeedReportObject = finderItemH.field_reportObject) != null) {
                FinderPostMentionInfoStruct finderPostMentionInfoStruct = new FinderPostMentionInfoStruct();
                finderPostMentionInfoStruct.f54693d = finderPostMentionInfoStruct.b("FeedId", f3Var.sa(finderItemH.getId()), true);
                finderPostMentionInfoStruct.f54694e = finderPostMentionInfoStruct.b("SessionId", finderFeedReportObject.getSessionId(), true);
                finderPostMentionInfoStruct.f54695f = finderPostMentionInfoStruct.b("PostUsername", finderItemH.getFeedObject().getUsername(), true);
                LinkedList list = finderItemH.field_postinfo.getList(11);
                lf0.g gVar = new lf0.g();
                JSONArray jSONArray = new JSONArray();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    k04 k04Var = (k04) it.next();
                    lf0.g gVar2 = new lf0.g();
                    gVar2.o(oa.b.INDEX, k04Var.getInteger(6));
                    gVar2.o("type", k04Var.getInteger(5));
                    jSONArray.put(gVar2);
                }
                gVar.h("atcontent", jSONArray);
                gVar.o("num", list.size());
                String string = gVar.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                finderPostMentionInfoStruct.f54696g = finderPostMentionInfoStruct.b("mentionedDetailInfo", wk5.i0.r(string, ",", ";", false), true);
                finderPostMentionInfoStruct.k();
                f3Var.Dg(finderPostMentionInfoStruct);
            }
        }
        k2.s(k2Var, null, null, new e2("postSucc", null), 3, null);
        FinderItem finderItemH2 = cl2.k.f24702a.h(j17);
        if (finderItemH2 != null) {
            FinderPostStatusEvent finderPostStatusEvent = new FinderPostStatusEvent();
            uc ucVar = finderPostStatusEvent.f51661g;
            ucVar.f214234a = j16;
            ucVar.f214235b = true;
            ucVar.f214236c = r7.k(r7.f97042a, finderItemH2, true, null, 4, null);
            finderPostStatusEvent.e();
        }
    }

    @Override // im2.u0
    public void onPostStart(long j16) {
    }
}
