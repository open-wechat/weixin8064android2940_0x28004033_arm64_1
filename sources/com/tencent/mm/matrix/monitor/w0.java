package com.tencent.mm.matrix.monitor;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f64804d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(JSONObject jSONObject) {
        super(1);
        this.f64804d = jSONObject;
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        try {
            this.f64804d.put("hprof", (String) it);
        } catch (Throwable th6) {
            vi.j.d("MicroMsg.monitor.ProcBackgroundMemory", th6, "", new Object[0]);
        }
        return oh5.f0.f319900a;
    }
}
