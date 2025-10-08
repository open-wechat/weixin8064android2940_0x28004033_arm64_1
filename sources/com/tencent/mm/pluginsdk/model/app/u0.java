package com.tencent.mm.pluginsdk.model.app;

import java.lang.reflect.Field;

/* loaded from: classes6.dex */
public final class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f178857d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rn0.q f178858e;

    public u0(String str, rn0.q qVar) {
        this.f178857d = str;
        this.f178858e = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        rn0.q qVar;
        rn0.q qVarU = rn0.q.u(this.f178857d);
        if (qVarU == null || (qVar = this.f178858e) == null) {
            return;
        }
        Field[] fields = rn0.q.class.getFields();
        kotlin.jvm.internal.o.f(fields, "getFields(...)");
        for (Field field : fields) {
            Object obj = field.get(qVar);
            if (!v0.f178874b.contains(field.getName()) && obj != null && !kotlin.jvm.internal.o.b(obj, "") && !kotlin.jvm.internal.o.b(obj, "null") && !kotlin.jvm.internal.o.b(obj, field.get(qVarU))) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogicKt", "checkField, type: " + qVar.f347435i + ", lost field: " + field.getName() + ", old value: " + obj + ", new: " + field.get(qVarU), null);
            }
        }
    }
}
