package nz4;

import com.tencent.mm.storage.i8;

/* loaded from: classes13.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f315772d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar) {
        super(1);
        this.f315772d = xVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.f0 f0Var;
        jy4.e state = (jy4.e) obj;
        kotlin.jvm.internal.o.g(state, "state");
        jy4.n nVar = (jy4.n) state.a(jy4.n.class);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (nVar != null) {
            x xVar = this.f315772d;
            ft4.f fVarD3 = xVar.D3();
            jy4.e eVar = fVarD3 != null ? (jy4.e) fVarD3.getState() : null;
            if (eVar != null) {
                i8 i8Var = eVar.f284733e;
                if (i8Var != null) {
                    String str = eVar.f284748w;
                    String str2 = eVar.f284741p;
                    if (str2 == null) {
                        str2 = "";
                    }
                    com.tencent.mm.ui.report.k kVar = new com.tencent.mm.ui.report.k(i8Var, str, str2);
                    com.tencent.mm.ui.report.l lVar = nVar.f284758b;
                    switch (lVar.ordinal()) {
                        case 4:
                            if (!xVar.f315778f || !nVar.f284759c) {
                                kVar.f196534j = nVar.f284759c;
                                xVar.f315778f = true;
                                com.tencent.mm.ui.report.y.f196550a.c(lVar, kVar);
                                f0Var = f0Var2;
                                break;
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.AppAttachDownLoadReportUIC", "dealPreviewReport: hasReportedFilePreviewBtnExp", null);
                                break;
                            }
                            break;
                        case 5:
                            if (!xVar.f315777e || !nVar.f284759c) {
                                kVar.f196534j = nVar.f284759c;
                                xVar.f315777e = true;
                                com.tencent.mm.ui.report.y.f196550a.c(lVar, kVar);
                                f0Var = f0Var2;
                                break;
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.AppAttachDownLoadReportUIC", "dealPreviewReport: hasReportedFileOpenBtnExp", null);
                                break;
                            }
                        case 6:
                            if (!xVar.f315780k6 || !nVar.f284759c) {
                                kVar.f196534j = nVar.f284759c;
                                com.tencent.mm.ui.report.h hVar = nVar.f284763k;
                                kotlin.jvm.internal.o.g(hVar, "<set-?>");
                                kVar.f196530f = hVar;
                                xVar.f315780k6 = true;
                                com.tencent.mm.ui.report.y.f196550a.c(lVar, kVar);
                                f0Var = f0Var2;
                                break;
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.AppAttachDownLoadReportUIC", "dealPreviewReport: hasReportedFileDownloadBtnExp", null);
                                break;
                            }
                            break;
                        case 7:
                            if (!xVar.f315776d || !nVar.f284759c) {
                                kVar.f196534j = nVar.f284759c;
                                xVar.f315776d = true;
                                com.tencent.mm.ui.report.y.f196550a.c(lVar, kVar);
                                f0Var = f0Var2;
                                break;
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.AppAttachDownLoadReportUIC", "dealPreviewReport: hasReportedOpenByOtherAppExp", null);
                                break;
                            }
                            break;
                        case 8:
                            kVar.f196531g = nVar.f284760d ? com.tencent.mm.ui.report.j.f196516f : com.tencent.mm.ui.report.j.f196517g;
                            kVar.f196532h = nVar.f284761e ? com.tencent.mm.ui.report.e.f196490f : com.tencent.mm.ui.report.e.f196491g;
                            com.tencent.mm.ui.report.y.f196550a.c(lVar, kVar);
                            f0Var = f0Var2;
                            break;
                        case 9:
                        default:
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.AppAttachDownLoadReportUIC", "dealPreviewReport: type is not support", null);
                            break;
                        case 10:
                            if (!xVar.f315779g) {
                                com.tencent.mm.ui.report.i iVar = nVar.f284762f;
                                kotlin.jvm.internal.o.g(iVar, "<set-?>");
                                kVar.f196529e = iVar;
                                xVar.f315779g = true;
                                com.tencent.mm.ui.report.y.f196550a.c(lVar, kVar);
                                f0Var = f0Var2;
                                break;
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.File.AppAttachDownLoadReportUIC", "dealPreviewReport: hasReportedFileClickedToMidPage", null);
                                break;
                            }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.AppAttachDownLoadReportUIC", "dealPreviewReport: msgInfo is null", null);
                }
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.AppAttachDownLoadReportUIC", "dealPreviewReport: state is null", null);
            }
        }
        return f0Var2;
    }
}
