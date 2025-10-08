package com.tencent.luggage.game.jsapi.keyboard;

import com.tencent.luggage.game.widget.input.WAGamePanelInputEditText;
import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes12.dex */
public class m implements de1.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WAGamePanelInputEditText f28763a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t8 f28764b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f28765c;

    public m(r rVar, WAGamePanelInputEditText wAGamePanelInputEditText, t8 t8Var) {
        this.f28765c = rVar;
        this.f28763a = wAGamePanelInputEditText;
        this.f28764b = t8Var;
    }

    @Override // de1.c
    public void a() {
        this.f28765c.f28781g.x(this.f28763a.getEditableText().toString(), this.f28764b);
    }
}
