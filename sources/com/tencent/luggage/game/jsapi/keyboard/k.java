package com.tencent.luggage.game.jsapi.keyboard;

import com.tencent.luggage.game.widget.input.WAGamePanelInputEditText;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.widget.input.r1;

/* loaded from: classes12.dex */
public class k extends r1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WAGamePanelInputEditText f28758d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t8 f28759e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f28760f;

    public k(r rVar, WAGamePanelInputEditText wAGamePanelInputEditText, t8 t8Var) {
        this.f28760f = rVar;
        this.f28758d = wAGamePanelInputEditText;
        this.f28759e = t8Var;
    }

    @Override // a45.e
    public void z0(String str) {
        this.f28760f.f28781g.x(this.f28758d.getEditableText().toString(), this.f28759e);
    }
}
