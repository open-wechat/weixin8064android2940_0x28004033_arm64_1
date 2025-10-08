package com.tencent.mm.plugin.lite.ui;

import com.tencent.mm.plugin.recordvideo.jumper.RecordMediaReportInfo;
import java.util.HashMap;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public class l0 implements Continuation {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f135776d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppApiProxyUI f135777e;

    public l0(WxaLiteAppApiProxyUI wxaLiteAppApiProxyUI, int i16) {
        this.f135777e = wxaLiteAppApiProxyUI;
        this.f135776d = i16;
    }

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        return th5.m.f364638d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        int i16 = WxaLiteAppApiProxyUI.f135671e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaLiteAppApiProxyUI", "resumeWith result = " + obj, null);
        if (!(obj instanceof e80.g1) || obj == null) {
            return;
        }
        e80.g1 g1Var = (e80.g1) obj;
        WxaLiteAppApiProxyUI wxaLiteAppApiProxyUI = this.f135777e;
        if (g1Var.f219659b == -1 && g1Var.f219660c == 0) {
            wxaLiteAppApiProxyUI.getClass();
            e80.f1 f1VarA = g1Var.a();
            int i17 = 0;
            boolean z16 = 1;
            RecordMediaReportInfo recordMediaReportInfo = g1Var.f219663f;
            if (recordMediaReportInfo != null) {
                int iIntValue = ((Integer) recordMediaReportInfo.b("KEY_MEDIA_SOURCE_INT", -1)).intValue();
                if (iIntValue != 1 && iIntValue != 2) {
                    i17 = 1;
                }
                z16 = i17;
                i17 = iIntValue;
            }
            int i18 = z16 != 0 ? 21 : 20;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaLiteAppApiProxyUI", "isSearchState = %b, source = %d, isFromAlbum = %b, model.getReportInfo() = %s, type = %d.", Boolean.TRUE, Integer.valueOf(i18), Boolean.valueOf(z16), recordMediaReportInfo, Integer.valueOf(i17));
            String str = f1VarA.f219648b;
            HashMap map = vz2.j.f387537z;
            int i19 = this.f135776d;
            com.tencent.mm.plugin.lite.api.p pVar = (com.tencent.mm.plugin.lite.api.p) map.get(Integer.valueOf(i19));
            if (pVar != null) {
                pVar.i(str, i18);
                map.remove(Integer.valueOf(i19));
            }
        }
        wxaLiteAppApiProxyUI.finish();
    }
}
