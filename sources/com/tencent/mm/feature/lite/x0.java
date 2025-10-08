package com.tencent.mm.feature.lite;

import android.app.Activity;
import com.tencent.liteapp.report.WxaLiteAppStartReport;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i40.e0 f63350d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f63351e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f63352f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f63353g;

    public x0(i iVar, i40.e0 e0Var, String str, Activity activity) {
        this.f63353g = iVar;
        this.f63350d = e0Var;
        this.f63351e = str;
        this.f63352f = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        Map map = this.f63353g.f63246o;
        i40.e0 e0Var = this.f63350d;
        Map map2 = (Map) ((ConcurrentHashMap) map).get(e0Var.f266646a);
        String str = this.f63351e;
        if (map2 == null || map2.get(str) == null) {
            com.tencent.mm.plugin.lite.w.initLib();
            com.tencent.mm.plugin.lite.o oVar = com.tencent.mm.plugin.lite.p.f135520a;
            oVar.b(6, new WxaLiteAppStartReport());
            oVar.d();
            WxaLiteAppInfo wxaLiteAppInfoX = com.tencent.mm.plugin.lite.logic.z0.r().x(e0Var.f266646a, null);
            if (wxaLiteAppInfoX == null) {
                m2.s("MicroMsg.LiteAppFeatureService", "cannot find liteapp appID:%s", e0Var.f266646a);
                return;
            }
            long jGenAppUuid = LiteAppCenter.genAppUuid();
            m2.j("MicroMsg.LiteAppFeatureService", "preloadLiteApp appId:%s page:%s appUuid:%d", e0Var.f266646a, str, Long.valueOf(jGenAppUuid));
            if ((qf5.n.i().f336590k != null) && a3.q()) {
                qf5.n.i().o(new m0(this, wxaLiteAppInfoX, jGenAppUuid));
                return;
            }
            int iC = e0Var.f266649d ? qf5.n.i().c() : qf5.n.i().p(true, null);
            LiteAppCenter.preloadView(e0Var.f266646a, this.f63351e, wxaLiteAppInfoX.path, wxaLiteAppInfoX.signatureKey, iC, jGenAppUuid);
            i.aa(this.f63353g, this.f63350d, iC, jGenAppUuid, this.f63352f, wxaLiteAppInfoX.path, wxaLiteAppInfoX.signatureKey);
        }
    }
}
