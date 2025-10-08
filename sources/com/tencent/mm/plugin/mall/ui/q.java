package com.tencent.mm.plugin.mall.ui;

import wq4.ae;
import wq4.fu4;

/* loaded from: classes4.dex */
public class q implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d43.a f139690a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MallFunctionSettingsUI f139691b;

    public q(MallFunctionSettingsUI mallFunctionSettingsUI, d43.a aVar) {
        this.f139691b = mallFunctionSettingsUI;
        this.f139690a = aVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallFunctionSettingsUI", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b), fVar.f66522c);
        int i16 = fVar.f66520a;
        d43.a aVar = this.f139690a;
        MallFunctionSettingsUI mallFunctionSettingsUI = this.f139691b;
        if (i16 != 0 || fVar.f66521b != 0) {
            for (fu4 fu4Var : aVar.f208105q) {
                fu4Var.f399385e = fu4Var.f399385e == 0 ? 1 : 0;
            }
            mallFunctionSettingsUI.f139464i.notifyDataSetChanged();
            rf4.j0.b(fVar.f66521b, fVar.f66520a).a(mallFunctionSettingsUI.getContext(), true);
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallFunctionSettingsUI", "retcode: %s, retmsg: %s", Integer.valueOf(((ae) fVar.f66523d).f394683d), ((ae) fVar.f66523d).f394684e);
        if (((ae) fVar.f66523d).f394683d == 0) {
            return null;
        }
        for (fu4 fu4Var2 : aVar.f208105q) {
            fu4Var2.f399385e = fu4Var2.f399385e == 0 ? 1 : 0;
        }
        mallFunctionSettingsUI.f139464i.notifyDataSetChanged();
        ae aeVar = (ae) fVar.f66523d;
        rf4.j0.c(aeVar.f394683d, aeVar.f394684e).a(mallFunctionSettingsUI.getContext(), true);
        return null;
    }
}
