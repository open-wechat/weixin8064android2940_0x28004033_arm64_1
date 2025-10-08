package com.tencent.mm.plugin.appbrand.jsapi.contact;

import com.tencent.mm.plugin.appbrand.config.WxaProfileAttributes;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import h21.j5;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class t0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f75890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f75891e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u0 f75892f;

    public t0(t8 t8Var, int i16, u0 u0Var) {
        this.f75890d = t8Var;
        this.f75891e = i16;
        this.f75892f = u0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        WxaProfileAttributes wxaProfileAttributes = (WxaProfileAttributes) obj;
        HashMap map = new HashMap();
        t8 t8Var = this.f75890d;
        map.put(LiteAppCenter.FRAMEWORK_TYPE_BASE, wxaProfileAttributes != null ? new j5(wxaProfileAttributes, t8Var) : null);
        u0 u0Var = this.f75892f;
        u0Var.getClass();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        map.put("errno", 0);
        t8Var.a(this.f75891e, u0Var.t("ok", map));
    }
}
