package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.plugin.appbrand.jsapi.file.OpenFileRequest;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes13.dex */
public class i2 extends oc0.v {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OpenFileRequest.a f76311b;

    public i2(OpenFileRequest.a aVar) {
        this.f76311b = aVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        Integer num = (Integer) obj;
        if (this.f317779a) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.OpenFileRequest", "openReadFile, ignore ret = %d", num);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.OpenFileRequest", "openReadFile, ret = %d", num);
        int iIntValue = num.intValue();
        OpenFileRequest.a aVar = this.f76311b;
        if (iIntValue == -102) {
            try {
                aVar.H(aVar.f76243e, aVar.f76245g);
                return;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.OpenFileRequest", e16, " openOuterAppDirectly exp = %s ", e16);
            }
        }
        OpenFileRequest.OpenResult openResult = new OpenFileRequest.OpenResult();
        int iIntValue2 = num.intValue();
        openResult.f76240d = iIntValue2;
        if (-102 == iIntValue2) {
            aVar.finishProcess(openResult);
            return;
        }
        if (num.intValue() == 0) {
            oc0.r rVar = (oc0.r) bv4.n0.c(oc0.r.class);
            MMActivity activityContext = aVar.getActivityContext();
            String str = aVar.f76243e;
            String str2 = aVar.f76245g;
            int i16 = openResult.f76240d;
            ((nc0.u) rVar).getClass();
            com.tencent.mm.xwebutil.i.g(activityContext, str, str2, i16);
            aVar.sendResult(openResult);
        }
    }
}
