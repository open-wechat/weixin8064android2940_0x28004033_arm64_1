package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import com.tencent.map.sdk.comps.vis.VisualLayer;

/* loaded from: classes8.dex */
public class b0 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f77341a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ge.n f77342b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ zc1.e0 f77343c;

    public b0(i0 i0Var, g gVar, ge.n nVar, zc1.e0 e0Var) {
        this.f77341a = gVar;
        this.f77342b = nVar;
        this.f77343c = e0Var;
    }

    @Override // e65.e
    public void a(Object obj) {
        String string;
        g gVar = this.f77341a;
        if (gVar != null) {
            boolean z16 = false;
            if (obj instanceof Exception) {
                string = ((Exception) obj).getMessage();
            } else if (e.IGNORE == obj) {
                string = "ok";
                z16 = true;
            } else {
                string = e.CANCEL == obj ? "cancel" : obj == null ? VisualLayer.OnLayerStatusChangedListener.LayerStatusMsg.MSG_ERR_INTERNAL_ERROR : obj.toString();
            }
            gVar.a(z16, string);
        }
        this.f77342b.g1(new a0(this));
    }
}
