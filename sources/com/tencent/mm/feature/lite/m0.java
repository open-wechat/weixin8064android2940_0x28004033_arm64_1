package com.tencent.mm.feature.lite;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes12.dex */
public class m0 implements qf5.k {

    /* renamed from: a */
    public final /* synthetic */ WxaLiteAppInfo f63290a;

    /* renamed from: b */
    public final /* synthetic */ long f63291b;

    /* renamed from: c */
    public final /* synthetic */ x0 f63292c;

    public m0(x0 x0Var, WxaLiteAppInfo wxaLiteAppInfo, long j16) {
        this.f63292c = x0Var;
        this.f63290a = wxaLiteAppInfo;
        this.f63291b = j16;
    }

    @Override // qf5.k
    public void a() {
        x0 x0Var = this.f63292c;
        Map map = (Map) ((ConcurrentHashMap) x0Var.f63353g.f63246o).get(x0Var.f63350d.f266646a);
        if (map == null || map.get(x0Var.f63351e) == null) {
            int iC = x0Var.f63350d.f266649d ? qf5.n.i().c() : qf5.n.i().p(true, null);
            String str = x0Var.f63350d.f266646a;
            String str2 = x0Var.f63351e;
            WxaLiteAppInfo wxaLiteAppInfo = this.f63290a;
            LiteAppCenter.preloadView(str, str2, wxaLiteAppInfo.path, wxaLiteAppInfo.signatureKey, iC, this.f63291b);
            i.aa(x0Var.f63353g, x0Var.f63350d, iC, this.f63291b, x0Var.f63352f, wxaLiteAppInfo.path, wxaLiteAppInfo.signatureKey);
        }
    }
}
