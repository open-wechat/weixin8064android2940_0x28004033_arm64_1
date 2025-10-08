package com.tencent.mm.feature.openmsg.uic;

import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.service.m4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import ra1.w0;

/* loaded from: classes6.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ z f63437d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(z zVar) {
        super(1);
        this.f63437d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        h65.b bVarAa;
        m4 m4Var;
        v60.a state = (v60.a) obj;
        kotlin.jvm.internal.o.g(state, "state");
        ft4.d dVar = state.f233567d;
        if (dVar != null && (dVar instanceof s60.c)) {
            i8 i8Var = ((s60.c) dVar).f352132b;
            if (i8Var == null) {
                m2.s("MicroMsg.OpenMsgByOtherAppUIC", "msgInfo is null, return", null);
            } else if (i8Var.q2() && (bVarAa = ((sy4.e) ((t60.i) bv4.n0.c(t60.i.class))).aa(i8Var)) != null) {
                String str = (String) bVarAa.a(0);
                String str2 = (String) bVarAa.a(1);
                if (!x8.G0(str2)) {
                    z zVar = this.f63437d;
                    hl.a aVar = (hl.a) ((oh5.n) zVar.f63439d).getValue();
                    if (aVar.f262455c == null) {
                        aVar.f262455c = (LinearLayout) aVar.f262453a.findViewById(R.id.tl_);
                    }
                    aVar.f262455c.setVisibility(0);
                    if (zVar.f63440e == null && (m4Var = (m4) bv4.n0.c(m4.class)) != null) {
                        zVar.f63440e = ((ra1.p) m4Var).ya(state.f379225p, state.f379223n, null, state.f379224o);
                    }
                    w0 w0Var = zVar.f63440e;
                    if (w0Var != null) {
                        ((va1.f) w0Var).i(3L, null, null, 0L);
                    }
                    hl.a aVar2 = (hl.a) ((oh5.n) zVar.f63439d).getValue();
                    if (aVar2.f262455c == null) {
                        aVar2.f262455c = (LinearLayout) aVar2.f262453a.findViewById(R.id.tl_);
                    }
                    aVar2.f262455c.setOnClickListener(new w(zVar, str, str2));
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
