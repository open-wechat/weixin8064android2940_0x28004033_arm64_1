package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import java.util.HashMap;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f196120d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.x f196121e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f196122f;

    public a1(d1 d1Var, x25.x xVar, HashMap map) {
        this.f196120d = d1Var;
        this.f196121e = xVar;
        this.f196122f = map;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        List list = (List) obj;
        ft4.f fVarD3 = this.f196120d.D3();
        if (fVarD3 != null) {
            fVarD3.v(new x25.t(this.f196121e, this.f196122f, list));
        }
        return oh5.f0.f319900a;
    }
}
