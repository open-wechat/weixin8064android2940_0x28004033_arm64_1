package ps0;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.MaasTipActionReportStruct;
import com.tencent.mm.repairer.config.mjtemplate.RepairerConfigSnsAlbumActivityTemplateTipForAutoDeleteRecord;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import q90.b5;
import r90.t4;
import rd5.t0;
import rg0.j1;
import v55.c1;

/* loaded from: classes4.dex */
public final class f implements fs0.f {

    /* renamed from: a */
    public static final f f330434a = new f();

    /* renamed from: b */
    public static final y2 f330435b;

    static {
        y2 y2Var = y2.USERINFO_MAAS_SHOW_ALBUM_TEMPLATE_TIP_STRING_SYNC;
        f330435b = y2Var;
        if (vs4.c.a()) {
            m2.j("MicroMsg.MaasActivityTemplateTipServiceImpl", "checkRepairerAutoDeleteStorageDisplayRecord: ", null);
            if (1 != c1.f378898a.g(new RepairerConfigSnsAlbumActivityTemplateTipForAutoDeleteRecord()) || kotlin.jvm.internal.o.b(j1.u().d().v(y2Var, ""), "")) {
                return;
            }
            j1.u().d().x(y2Var, "");
            ((t0) t0.f344539d).B(e.f330433d);
        }
    }

    public void a(fs0.m action) {
        kotlin.jvm.internal.o.g(action, "action");
        StringBuilder sb6 = new StringBuilder("callOnTipActionUpdate: ");
        int i16 = action.f232999d;
        sb6.append(i16);
        m2.j("MicroMsg.MaasActivityTemplateTipServiceImpl", sb6.toString(), null);
        MaasTipActionReportStruct maasTipActionReportStruct = new MaasTipActionReportStruct();
        maasTipActionReportStruct.f56150d = i16;
        maasTipActionReportStruct.f56151e = maasTipActionReportStruct.b("sessionid_", ((b5) ((t4) n0.c(t4.class))).aa(), true);
        maasTipActionReportStruct.k();
    }
}
