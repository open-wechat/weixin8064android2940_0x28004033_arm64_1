package com.tencent.luggage.sdk.processes;

import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandCloseMessage;
import com.tencent.mm.plugin.appbrand.task.s0;
import oh5.f0;

/* loaded from: classes8.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f29163d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r rVar) {
        super(1);
        this.f29163d = rVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        s record = (s) obj;
        kotlin.jvm.internal.o.g(record, "record");
        s0 s0Var = (s0) this.f29163d;
        s0Var.getClass();
        h.q(s0Var.f(record), new AppBrandCloseMessage(record.f29200a), null, 2, null);
        return f0.f319900a;
    }
}
