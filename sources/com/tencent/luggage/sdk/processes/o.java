package com.tencent.luggage.sdk.processes;

import android.util.Log;
import com.tencent.mm.plugin.appbrand.task.ipc.AppBrandFinishMessage;
import com.tencent.mm.plugin.appbrand.task.s0;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes8.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f29189d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f29190e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f29191f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(boolean z16, r rVar, String str) {
        super(1);
        this.f29189d = z16;
        this.f29190e = rVar;
        this.f29191f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        s record = (s) obj;
        kotlin.jvm.internal.o.g(record, "record");
        h hVarF = null;
        boolean z16 = this.f29189d;
        r rVar = this.f29190e;
        if (z16) {
            s0 s0Var = (s0) rVar;
            s0Var.getClass();
            m2.j("MicroMsg.AppBrandProcessesManager", "sendFinishMessageSync record:" + record + ", stack:" + Log.getStackTraceString(new Throwable()), null);
            ((com.tencent.mm.plugin.appbrand.task.j) s0Var.f(record)).r(new AppBrandFinishMessage(record.f29200a, record.f29207h, true));
        } else {
            rVar.w(record);
        }
        if (record.f29204e) {
            rVar.getClass();
            String appId = this.f29191f;
            kotlin.jvm.internal.o.g(appId, "appId");
            rVar.i(appId, -1, q.f29196d);
        } else {
            rVar.getClass();
            try {
                hVarF = rVar.f(record);
            } catch (y unused) {
            }
            if (hVarF != null) {
                hVarF.b(record);
            }
        }
        return f0.f319900a;
    }
}
