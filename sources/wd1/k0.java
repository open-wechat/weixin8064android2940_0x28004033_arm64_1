package wd1;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.cg6;

/* loaded from: classes4.dex */
public class k0 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ c1 f390679a;

    public k0(c1 c1Var) {
        this.f390679a = c1Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.protobuf.f fVar;
        m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "updateEvaluateCgi, errType:%s, errCode:%s, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        c1 c1Var = this.f390679a;
        if (i16 == 0 && i17 == 0 && oVar != null && (fVar = oVar.f66621b.f66604a) != null && (fVar instanceof cg6)) {
            m2.j("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "updateEvaluateCgi, request success", null);
            if (c1Var.f390611b) {
                c1Var.c(3, 1);
                return;
            } else {
                c1Var.c(2, 1);
                return;
            }
        }
        m2.e("MicroMsg.AppBrand.Evaluate.AppBrandEvaluateDialogHelper", "updateEvaluateCgi, request fail", null);
        if (c1Var.f390611b) {
            c1Var.c(3, 2);
        } else {
            c1Var.c(2, 2);
        }
    }
}
