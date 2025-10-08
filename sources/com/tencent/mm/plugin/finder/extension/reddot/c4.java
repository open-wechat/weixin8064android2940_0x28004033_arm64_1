package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.udr.api.CheckParameterModel;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class c4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c4 f99627d = new c4();

    public c4() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        rr.f fVar = (rr.f) bv4.n0.c(rr.f.class);
        rf0.h hVar = (rf0.h) fVar;
        hVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Kara.DiscoveryReddotPredict", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia("clicfg_discovery_reddot_predict_open", "0").equals("1")) {
            if (!((((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma("ilinkres_6d2cb220", "details_json") == null || ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma("ilinkres_6d2cb220", "discovery_reddot_model_tflite") == null) ? false : true)) {
                ArrayList arrayList = new ArrayList();
                arrayList.add("details_json");
                arrayList.add("discovery_reddot_model_tflite");
                ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).da(new CheckParameterModel("ilinkres_6d2cb220", arrayList, 0, null), new rf0.g(hVar));
            }
        }
        return fVar;
    }
}
