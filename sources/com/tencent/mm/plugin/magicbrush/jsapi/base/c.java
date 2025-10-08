package com.tencent.mm.plugin.magicbrush.jsapi.base;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.plugin.magicbrush.jsapi.base.CallbackType;
import di5.l;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.h0;

/* loaded from: classes.dex */
public final class c implements r {

    /* renamed from: d */
    public final /* synthetic */ w23.b f139307d;

    public c(w23.b bVar) {
        this.f139307d = bVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        CallbackType callbackType = (CallbackType) obj;
        boolean z16 = callbackType instanceof CallbackType.Event;
        w23.b bVar = this.f139307d;
        if (z16) {
            h0 h0Var = (h0) bVar.f295323a;
            if (h0Var != null) {
                h0Var.C(((CallbackType.Event) callbackType).f139303d);
                return;
            }
            return;
        }
        if (callbackType instanceof CallbackType.FinalCallback) {
            l lVarR = bVar.r();
            String value = ((CallbackType.FinalCallback) callbackType).f139304d.f64406d;
            o.f(value, "value");
            lVarR.invoke(new a0(value));
        }
    }
}
