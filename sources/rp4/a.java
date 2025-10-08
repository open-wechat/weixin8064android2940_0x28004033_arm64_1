package rp4;

import android.content.Context;
import bv4.n0;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.ForwardHalfPanelReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wk5.i0;
import wq4.n85;
import y80.e;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a */
    public static final a f347724a = new a();

    public final void a(Context context) {
        o.g(context, "context");
        n85 n85Var = (n85) ((e) ((z80.e) n0.c(z80.e.class))).da(context, 14, n85.class);
        if (n85Var != null) {
            ForwardHalfPanelReportStruct forwardHalfPanelReportStruct = new ForwardHalfPanelReportStruct();
            forwardHalfPanelReportStruct.f55383d = n85Var.f405500d;
            forwardHalfPanelReportStruct.f55384e = n85Var.f405501e;
            forwardHalfPanelReportStruct.f55385f = forwardHalfPanelReportStruct.b("Del_list", n85Var.f405502f, true);
            forwardHalfPanelReportStruct.f55386g = n85Var.f405503g;
            forwardHalfPanelReportStruct.f55387h = n85Var.f405504h;
            forwardHalfPanelReportStruct.f55388i = n85Var.f405505i;
            forwardHalfPanelReportStruct.f55389j = forwardHalfPanelReportStruct.b("MsgType", n85Var.f405506m, true);
            forwardHalfPanelReportStruct.f55390k = forwardHalfPanelReportStruct.b("InnerAppMsgType", n85Var.f405507n, true);
            forwardHalfPanelReportStruct.f55391l = n85Var.f405508o;
            forwardHalfPanelReportStruct.f55392m = n85Var.f405509p;
            forwardHalfPanelReportStruct.f55393n = forwardHalfPanelReportStruct.b("ToUser", n85Var.f405510q, true);
            forwardHalfPanelReportStruct.k();
            Integer numValueOf = Integer.valueOf(forwardHalfPanelReportStruct.g());
            String strN = forwardHalfPanelReportStruct.n();
            o.f(strN, "toShowString(...)");
            m2.j("MircoMsg.ForwardHalfPanelReporter", "report%s %s", numValueOf, i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
        }
    }
}
