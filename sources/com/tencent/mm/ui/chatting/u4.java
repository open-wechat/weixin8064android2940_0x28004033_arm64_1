package com.tencent.mm.ui.chatting;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.HBReportNewStruct;

/* loaded from: classes7.dex */
public class u4 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ String f190224d;

    /* renamed from: e */
    public final /* synthetic */ y4 f190225e;

    /* renamed from: f */
    public final /* synthetic */ int f190226f;

    /* renamed from: g */
    public final /* synthetic */ p4 f190227g;

    public u4(p4 p4Var, String str, y4 y4Var, int i16) {
        this.f190227g = p4Var;
        this.f190224d = str;
        this.f190225e = y4Var;
        this.f190226f = i16;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) throws Resources.NotFoundException {
        x4 x4VarF;
        boolean zFa = ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).fa();
        p4 p4Var = this.f190227g;
        d4.q(p4Var.f189835a, "view_exp", zFa);
        if (zFa) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(182, 217);
            g4Var.u(0, p4Var.f189835a.f188446j.q().getString(R.string.b4g), false, true);
        } else {
            g4Var.f(0, p4Var.f189835a.f188446j.q().getString(R.string.b4g));
        }
        if (!d4.I(this.f190224d)) {
            HBReportNewStruct hBReportNewStruct = new HBReportNewStruct();
            hBReportNewStruct.f55579d = 13L;
            hBReportNewStruct.k();
            String string = p4Var.f189835a.f188446j.q().getString(R.string.b4f);
            ((pb0.s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).getClass();
            if (com.tencent.mm.plugin.luckymoney.model.z4.s()) {
                g4Var.f(1, (String) nt0.n8.b().q().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_HK_NEWYEAR_NAME_STRING_SYNC, string));
            } else {
                g4Var.f(1, string);
            }
        }
        y4 y4Var = this.f190225e;
        if (y4Var.f193313a && this.f190226f == 1 && (x4VarF = d4.F(y4Var)) != null) {
            g4Var.p(2, x4VarF.f193288a, x4VarF.f193289b, 0);
        }
    }
}
