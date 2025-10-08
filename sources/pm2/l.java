package pm2;

import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import fk2.k2;
import im2.e0;
import j42.j0;
import oh5.f0;
import wq4.lh2;

/* loaded from: classes2.dex */
public final class l implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ m f328855a;

    public l(m mVar) {
        this.f328855a = mVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        FinderFeedReportObject finderFeedReportObject;
        FinderFeedReportObject finderFeedReportObject2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("LogPost.FinderPostConfirmStage", "[postConfirm] errType=" + fVar.f66520a + " errCode=" + fVar.f66521b + " errMsg=" + fVar.f66522c, null);
        int i16 = fVar.f66520a;
        m mVar = this.f328855a;
        if (i16 == 0 && fVar.f66521b == 0) {
            k2.f230402a.c(mVar.f328856h);
            e0 e0Var = e0.f270956a;
            FinderObject finderObject = (FinderObject) ((lh2) fVar.f66523d).getCustom(1);
            String string = ((lh2) fVar.f66523d).getString(3);
            if (string == null) {
                string = "";
            }
            e0Var.o(mVar.f328856h, finderObject, string, 1);
            FinderObject finderObject2 = (FinderObject) ((lh2) fVar.f66523d).getCustom(1);
            FinderItem finderItemH = cl2.k.f24702a.h(finderObject2 != null ? finderObject2.getId() : 0L);
            if (finderItemH != null && (finderFeedReportObject2 = finderItemH.field_reportObject) != null) {
                finderFeedReportObject2.setPostTaskCost(finderFeedReportObject2.getPostTaskCost() + ((int) mVar.g()));
            }
            if (finderItemH != null && (finderFeedReportObject = finderItemH.field_reportObject) != null) {
                j0.b(finderFeedReportObject, "postSuccess");
            }
            km2.e.i(mVar, "andr_Cgi_Confirm_Suc", mVar.f328856h, 0, null, 12, null);
        } else {
            int i17 = fVar.f66521b;
            if (i17 == -4302 || i17 == -4301) {
                dl2.t.f214868a.c(mVar.f328856h.getLocalId());
                FeedDeleteEvent feedDeleteEvent = new FeedDeleteEvent();
                feedDeleteEvent.f51594g.f212691b = mVar.f328856h.getLocalId();
                feedDeleteEvent.e();
            }
            k2 k2Var = k2.f230402a;
            long localId = mVar.f328856h.getLocalId();
            int i18 = fVar.f66520a;
            int i19 = fVar.f66521b;
            m2.j("Finder.FinderPostReportLogic", "savePostConfirmError " + localId + ", " + i18 + ", " + i19, null);
            dl2.s sVar = dl2.t.f214868a;
            FinderItem finderItemF = sVar.f(localId);
            if (finderItemF != null) {
                FinderFeedReportObject finderFeedReportObject3 = finderItemF.field_reportObject;
                if (finderFeedReportObject3 != null) {
                    finderFeedReportObject3.setConfirmCgiErrorType(i18);
                }
                FinderFeedReportObject finderFeedReportObject4 = finderItemF.field_reportObject;
                if (finderFeedReportObject4 != null) {
                    finderFeedReportObject4.setConfirmCgiErrorCode(i19);
                }
                sVar.l(finderItemF);
            }
            mVar.h("andr_Cgi_Confirm_Fail", mVar.f328856h, fVar.f66521b, fVar.f66522c);
        }
        mVar.f328856h.trackPost("doPostConfirmEnd");
        mVar.f328857i = new o(mVar.f328856h);
        mVar.f328858m.countDown();
        return f0.f319900a;
    }
}
