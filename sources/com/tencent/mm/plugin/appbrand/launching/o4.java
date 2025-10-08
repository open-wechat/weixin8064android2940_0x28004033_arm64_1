package com.tencent.mm.plugin.appbrand.launching;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class o4 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f79977d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.sdk.platformtools.e4 f79978e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q4 f79979f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o4(AtomicBoolean atomicBoolean, com.tencent.mm.sdk.platformtools.e4 e4Var, q4 q4Var) {
        super(3);
        this.f79977d = atomicBoolean;
        this.f79978e = e4Var;
        this.f79979f = q4Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String str = (String) obj3;
        if (!this.f79977d.get()) {
            this.f79978e.d();
            y5 y5Var = 4 == iIntValue ? y5.f80533n : y5.f80531i;
            di5.p pVar = this.f79979f.f80194h;
            StringBuilder sb6 = new StringBuilder("(");
            sb6.append(iIntValue);
            sb6.append(',');
            sb6.append(iIntValue2);
            sb6.append(") ");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str == null) {
                str = "";
            }
            sb6.append(str);
            ((j4) pVar).invoke(y5Var, sb6.toString());
        }
        return oh5.f0.f319900a;
    }
}
