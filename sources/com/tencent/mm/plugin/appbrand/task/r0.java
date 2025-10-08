package com.tencent.mm.plugin.appbrand.task;

/* loaded from: classes6.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f83973d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.task.preload.v f83974e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(boolean z16, com.tencent.mm.plugin.appbrand.task.preload.v vVar) {
        super(2);
        this.f83973d = z16;
        this.f83974e = vVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (!this.f83973d) {
            com.tencent.mm.plugin.appbrand.task.preload.w wVar = com.tencent.mm.plugin.appbrand.task.preload.x.f83949a;
            com.tencent.mm.plugin.appbrand.task.preload.v type = this.f83974e;
            kotlin.jvm.internal.o.g(type, "type");
            int iOrdinal = type.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    if (zBooleanValue) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(915, 36);
                    } else if (zBooleanValue2) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(915, 23);
                    }
                }
            } else if (zBooleanValue) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(915, 35);
            } else if (zBooleanValue2) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(915, 22);
            }
        }
        return oh5.f0.f319900a;
    }
}
