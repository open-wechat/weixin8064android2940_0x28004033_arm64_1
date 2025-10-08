package com.tencent.mm.plugin.appbrand.jsapi.game;

import cb1.v;
import com.tencent.mm.plugin.appbrand.menu.k1;
import com.tencent.mm.plugin.appbrand.menu.t0;
import com.tencent.mm.plugin.appbrand.page.wa;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class g extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f76469d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t8 f76470e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, t8 t8Var) {
        super(0);
        this.f76469d = hVar;
        this.f76470e = t8Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f76469d.getClass();
        t8 t8Var = this.f76470e;
        List listT0 = t8Var.l0().T0();
        if (listT0 != null) {
            int size = listT0.size();
            int i16 = 0;
            while (true) {
                if (i16 >= size) {
                    break;
                }
                if (((t0) listT0.get(i16)).f81029a == 33) {
                    k1.d((t0) listT0.get(i16), "key_temp_show_high_light", true);
                    break;
                }
                i16++;
            }
        }
        v vVar = t8Var.getRuntime().f70493y;
        if (vVar != null) {
            vVar.d().performClick();
        }
        m2.j("MicroMsg.EventOnTapGameRewardsBanner", "dispatch", null);
        wa waVar = new wa();
        waVar.u(t8Var);
        waVar.m();
        return f0.f319900a;
    }
}
