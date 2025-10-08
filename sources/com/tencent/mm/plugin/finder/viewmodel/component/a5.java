package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class a5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c5 f125694d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(c5 c5Var) {
        super(1);
        this.f125694d = c5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        StringBuilder sb6 = new StringBuilder("NetSceneModMention errType ");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
        sb6.append(", errCode ");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
        sb6.append(", errMsg ");
        sb6.append(fVar != null ? fVar.f66522c : null);
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, sb6.toString(), null);
        boolean z16 = fVar != null && fVar.f66520a == 0;
        c5 c5Var = this.f125694d;
        if (z16 && fVar.f66521b == 0) {
            e eVar = c5Var.f125945m;
            if (eVar == null) {
                kotlin.jvm.internal.o.o("stateMachine");
                throw null;
            }
            eVar.a(true);
        } else {
            tw4.u7.makeText(c5Var.getContext(), R.string.cmi, 0).show();
        }
        return oh5.f0.f319900a;
    }
}
