package com.tencent.mm.plugin.appbrand.appcache.predownload;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.plugin.appbrand.service.k5;
import com.tencent.mm.plugin.appbrand.service.m5;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/appcache/predownload/PreDownloadServiceExportAnyProcess$PreDownloadInvokeParams;", "kotlin.jvm.PlatformType", "data", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/ipcinvoker/type/IPCInteger;", "callback", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/plugin/appbrand/appcache/predownload/PreDownloadServiceExportAnyProcess$PreDownloadInvokeParams;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class k0<InputType, ResultType> implements com.tencent.mm.ipcinvoker.i {

    /* renamed from: d, reason: collision with root package name */
    public static final k0 f71461d = new k0();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        PreDownloadServiceExportAnyProcess$PreDownloadInvokeParams preDownloadServiceExportAnyProcess$PreDownloadInvokeParams = (PreDownloadServiceExportAnyProcess$PreDownloadInvokeParams) obj;
        if (preDownloadServiceExportAnyProcess$PreDownloadInvokeParams == null) {
            if (rVar != null) {
                rVar.a(new IPCInteger(0));
                return;
            }
            return;
        }
        k5 k5Var = new k5();
        k5Var.f83527a = preDownloadServiceExportAnyProcess$PreDownloadInvokeParams.f71330d;
        k5Var.f83529c = preDownloadServiceExportAnyProcess$PreDownloadInvokeParams.f71331e;
        k5Var.f83528b = preDownloadServiceExportAnyProcess$PreDownloadInvokeParams.f71332f;
        k5Var.f83530d = preDownloadServiceExportAnyProcess$PreDownloadInvokeParams.f71333g;
        k5Var.f83531e = preDownloadServiceExportAnyProcess$PreDownloadInvokeParams.f71334h;
        if (rVar != null) {
            k5Var.f83532f = new j0(rVar);
        }
        ((m5) bv4.n0.c(m5.class)).u3(k5Var);
    }
}
