package com.tencent.mm.plugin.finder.live.plugin;

import org.json.JSONException;
import wq4.a72;

/* loaded from: classes3.dex */
public final class qp extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f108005d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qp(nr nrVar) {
        super(0);
        this.f108005d = nrVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        nr nrVar = this.f108005d;
        a72 a72Var = nrVar.f107614p1;
        if (a72Var != null) {
            nr.t1(nrVar, a72Var);
        } else {
            to2.c0 c0Var = (to2.c0) ((b32.i1) d05.u.f207372a.e(pp2.f5.class).c(b32.i1.class));
            nr.u1(nrVar, ((Number) c0Var.C3().f319907d).floatValue(), ((Number) c0Var.C3().f319908e).floatValue());
        }
        return oh5.f0.f319900a;
    }
}
