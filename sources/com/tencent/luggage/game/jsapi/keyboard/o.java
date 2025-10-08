package com.tencent.luggage.game.jsapi.keyboard;

import com.tencent.luggage.game.widget.input.WAGamePanelInputEditText;
import com.tencent.mm.plugin.appbrand.jsapi.o1;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.widget.input.q3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class o implements q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WAGamePanelInputEditText f28772a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t8 f28773b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pd.d f28774c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f28775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f28776e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r f28777f;

    public o(r rVar, WAGamePanelInputEditText wAGamePanelInputEditText, t8 t8Var, pd.d dVar, float f16, int i16) {
        this.f28777f = rVar;
        this.f28772a = wAGamePanelInputEditText;
        this.f28773b = t8Var;
        this.f28774c = dVar;
        this.f28775d = f16;
        this.f28776e = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.q3
    public void a(int i16) {
        r rVar = this.f28777f;
        t8 t8Var = this.f28773b;
        if (2 != i16) {
            int height = this.f28774c.getHeight();
            Integer numValueOf = Integer.valueOf(i16);
            Integer numValueOf2 = Integer.valueOf(height);
            float f16 = this.f28775d;
            m2.j("MicroMsg.WAGameJsApiShowKeyboard", "onVisibilityChanged state(%d),inputPanelHeight(%d),density(%f).", numValueOf, numValueOf2, Float.valueOf(f16));
            HashMap map = new HashMap(1);
            map.put("height", Float.valueOf(height / f16));
            t8Var.a(this.f28776e, rVar.r("ok", map));
            o1 o1Var = new o1();
            p5 page = t8Var.l0();
            kotlin.jvm.internal.o.g(page, "page");
            o1Var.x(height, t8Var, page, null);
            return;
        }
        c cVar = rVar.f28782h;
        String string = this.f28772a.getEditableText().toString();
        cVar.getClass();
        if (t8Var.isRunning()) {
            HashMap map2 = new HashMap(2);
            map2.put("errMsg", "ok");
            map2.put("value", string);
            cVar.t(map2);
            cVar.u(t8Var);
            cVar.m();
        }
        o1 o1Var2 = new o1();
        p5 page2 = t8Var.l0();
        kotlin.jvm.internal.o.g(page2, "page");
        o1Var2.x(0, t8Var, page2, null);
    }
}
