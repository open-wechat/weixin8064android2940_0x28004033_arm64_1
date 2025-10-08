package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class tk extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ g4 f117365d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tk(g4 g4Var) {
        super(1);
        this.f117365d = g4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        di5.a callback = (di5.a) obj;
        kotlin.jvm.internal.o.g(callback, "callback");
        g4 g4Var = this.f117365d;
        g4Var.f116804v = true;
        g4Var.B = callback;
        g4Var.E3(R.id.rlb);
        return oh5.f0.f319900a;
    }
}
