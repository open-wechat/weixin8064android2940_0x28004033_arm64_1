package com.tencent.mm.plugin.appbrand.jsapi.scanner;

import bv4.n0;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelsimple.j0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import p20.u;
import ph5.c0;
import tq4.rf;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/scanner/e;", "Lcom/tencent/mm/ipcinvoker/i;", "Lcom/tencent/mm/plugin/appbrand/jsapi/scanner/JsApiDetectImageCode$CheckWXAppInfoDataList;", "Lcom/tencent/mm/plugin/appbrand/jsapi/scanner/JsApiDetectImageCode$A8KeyRespDataList;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes6.dex */
public final class e implements com.tencent.mm.ipcinvoker.i<JsApiDetectImageCode$CheckWXAppInfoDataList, JsApiDetectImageCode$A8KeyRespDataList> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        JsApiDetectImageCode$CheckWXAppInfoDataList jsApiDetectImageCode$CheckWXAppInfoDataList = (JsApiDetectImageCode$CheckWXAppInfoDataList) obj;
        if (jsApiDetectImageCode$CheckWXAppInfoDataList == null) {
            m2.e("MicroMsg.JsApiDetectImageCode", "BatchGetA8KeyIPCTask invoke data is null", null);
            if (rVar != null) {
                rVar.a(new JsApiDetectImageCode$A8KeyRespDataList(new ArrayList()));
                return;
            }
            return;
        }
        StringBuilder sb6 = new StringBuilder("BatchGetA8KeyIPCTask invoke size=");
        List<JsApiDetectImageCode$CheckWXAppInfoData> list = jsApiDetectImageCode$CheckWXAppInfoDataList.f78033d;
        sb6.append(list.size());
        m2.j("MicroMsg.JsApiDetectImageCode", sb6.toString(), null);
        ArrayList arrayList = new ArrayList(list.size());
        for (JsApiDetectImageCode$CheckWXAppInfoData jsApiDetectImageCode$CheckWXAppInfoData : list) {
            arrayList.add(new JsApiDetectImageCode$A8KeyRespData(-1, ""));
        }
        AtomicInteger atomicInteger = new AtomicInteger(list.size());
        int i16 = 0;
        for (Object obj2 : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            JsApiDetectImageCode$CheckWXAppInfoData jsApiDetectImageCode$CheckWXAppInfoData2 = (JsApiDetectImageCode$CheckWXAppInfoData) obj2;
            m2.j("MicroMsg.JsApiDetectImageCode", "it index=" + i16 + ", result=" + jsApiDetectImageCode$CheckWXAppInfoData2.f78030d, null);
            q20.k kVarAa = ((u) ((q20.j) n0.c(q20.j.class))).aa(jsApiDetectImageCode$CheckWXAppInfoData2.f78030d, null, 36, 0, jsApiDetectImageCode$CheckWXAppInfoData2.f78031e, jsApiDetectImageCode$CheckWXAppInfoData2.f78032f, null, rf.a(), new byte[0]);
            StringBuilder sb7 = new StringBuilder("RunCgi index=");
            sb7.append(i16);
            m2.j("MicroMsg.JsApiDetectImageCode", sb7.toString(), null);
            c3.d(((j0) kVarAa).f67210e, new d(arrayList, kVarAa, i16, atomicInteger, rVar), true);
            i16 = i17;
        }
    }
}
