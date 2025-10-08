package fk2;

import com.tencent.mm.autogen.mmdata.rpt.FinderLbsCardActionReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderLbsCardExposeReportStruct;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.v30;
import com.tencent.mm.ui.MMActivity;
import wq4.al2;

/* loaded from: classes2.dex */
public final class d5 extends o0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(MMActivity activity, al2 contextObj) {
        super(activity, contextObj);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
    }

    public final ql3.a B0(ql3.a aVar, v30 v30Var) {
        if (aVar instanceof FinderLbsCardExposeReportStruct) {
            FinderLbsCardExposeReportStruct finderLbsCardExposeReportStruct = (FinderLbsCardExposeReportStruct) aVar;
            finderLbsCardExposeReportStruct.f54183i = finderLbsCardExposeReportStruct.b("cardid", v30Var.b(), true);
            finderLbsCardExposeReportStruct.f54185k = v30Var.c().getInteger(8);
            finderLbsCardExposeReportStruct.f54186l = finderLbsCardExposeReportStruct.b("cardTag", v30Var.d(), true);
            String string = v30Var.c().getString(5);
            if (string == null) {
                string = "";
            }
            finderLbsCardExposeReportStruct.f54187m = finderLbsCardExposeReportStruct.b("cardStatus", string, true);
        } else if (aVar instanceof FinderLbsCardActionReportStruct) {
            FinderLbsCardActionReportStruct finderLbsCardActionReportStruct = (FinderLbsCardActionReportStruct) aVar;
            finderLbsCardActionReportStruct.f54172j = finderLbsCardActionReportStruct.b("cardid", v30Var.b(), true);
            finderLbsCardActionReportStruct.f54173k = v30Var.c().getInteger(8);
            finderLbsCardActionReportStruct.f54174l = finderLbsCardActionReportStruct.b("cardTag", v30Var.d(), true);
        }
        return aVar;
    }

    public final ql3.a C0(ql3.a aVar) {
        if (aVar instanceof FinderLbsCardExposeReportStruct) {
            FinderLbsCardExposeReportStruct finderLbsCardExposeReportStruct = (FinderLbsCardExposeReportStruct) aVar;
            finderLbsCardExposeReportStruct.f54178d = finderLbsCardExposeReportStruct.b("sessionid", this.f230518h.getString(0), true);
            finderLbsCardExposeReportStruct.f54179e = finderLbsCardExposeReportStruct.b("contextid", this.f230518h.getString(1), true);
            finderLbsCardExposeReportStruct.f54180f = finderLbsCardExposeReportStruct.b("clickTabContextId", this.f230518h.getString(2), true);
        } else if (aVar instanceof FinderLbsCardActionReportStruct) {
            FinderLbsCardActionReportStruct finderLbsCardActionReportStruct = (FinderLbsCardActionReportStruct) aVar;
            finderLbsCardActionReportStruct.f54166d = finderLbsCardActionReportStruct.b("Sessionid", this.f230518h.getString(0), true);
            finderLbsCardActionReportStruct.f54167e = finderLbsCardActionReportStruct.b("contextid", this.f230518h.getString(1), true);
            finderLbsCardActionReportStruct.f54168f = finderLbsCardActionReportStruct.b("clickTabContextId", this.f230518h.getString(2), true);
        }
        return aVar;
    }

    public final ql3.a D0(ql3.a aVar, BaseFinderFeed baseFinderFeed) {
        if (aVar instanceof FinderLbsCardExposeReportStruct) {
            FinderLbsCardExposeReportStruct finderLbsCardExposeReportStruct = (FinderLbsCardExposeReportStruct) aVar;
            finderLbsCardExposeReportStruct.f54191q = finderLbsCardExposeReportStruct.b("feedid", ah0.v.t(baseFinderFeed.getItemId()), true);
            finderLbsCardExposeReportStruct.f54196v = finderLbsCardExposeReportStruct.b("SessionBuffer", baseFinderFeed.c0(), true);
            finderLbsCardExposeReportStruct.f54198x = finderLbsCardExposeReportStruct.b("lng", String.valueOf(baseFinderFeed.getFeedObject().getLocation().getFloat(0)), true);
            finderLbsCardExposeReportStruct.f54197w = finderLbsCardExposeReportStruct.b("lat", String.valueOf(baseFinderFeed.getFeedObject().getLocation().getFloat(1)), true);
        } else if (aVar instanceof FinderLbsCardActionReportStruct) {
            FinderLbsCardActionReportStruct finderLbsCardActionReportStruct = (FinderLbsCardActionReportStruct) aVar;
            finderLbsCardActionReportStruct.f54175m = finderLbsCardActionReportStruct.b("feedid", ah0.v.t(baseFinderFeed.getItemId()), true);
            finderLbsCardActionReportStruct.f54177o = finderLbsCardActionReportStruct.b("SessionBuffer", baseFinderFeed.c0(), true);
        }
        return aVar;
    }
}
