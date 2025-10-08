package wd1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.l46;

/* loaded from: classes4.dex */
public class t0 implements com.tencent.mm.ipcinvoker.wx_extension.v {
    public t0(c1 c1Var) {
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.protobuf.f fVar;
        m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "updateGameEvaluateCgi, errType:%s, errCode:%s, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 == 0 && i17 == 0 && oVar != null && (fVar = oVar.f66621b.f66604a) != null && (fVar instanceof l46)) {
            m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "updateGameEvaluateCgi, request success", null);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1237L, 5L, 1L, false);
            m2.e("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "updateGameEvaluateCgi, request fail", null);
        }
    }
}
