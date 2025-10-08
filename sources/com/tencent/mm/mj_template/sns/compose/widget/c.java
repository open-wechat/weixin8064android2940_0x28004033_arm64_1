package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes12.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f65765d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f65766e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(q qVar, j1.u2 u2Var) {
        super(1);
        this.f65765d = qVar;
        this.f65766e = u2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        di5.l lVar = this.f65765d.f66083h;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(zBooleanValue));
        }
        j1.u2 u2Var = this.f65766e;
        if (((Boolean) u2Var.getValue()).booleanValue() && !zBooleanValue) {
            u2Var.setValue(Boolean.FALSE);
        }
        return oh5.f0.f319900a;
    }
}
