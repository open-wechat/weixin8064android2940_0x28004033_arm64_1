package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes12.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f65808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f65809e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(q qVar, j1.u2 u2Var) {
        super(1);
        this.f65808d = qVar;
        this.f65809e = u2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o2.z it = (o2.z) obj;
        kotlin.jvm.internal.o.g(it, "it");
        int iB = i3.q.b(((q2.c1) it).f316014f);
        j1.u2 u2Var = this.f65809e;
        if (iB != ((Number) u2Var.getValue()).intValue()) {
            u2Var.setValue(Integer.valueOf(iB));
            di5.l lVar = this.f65808d.f66084i;
            if (lVar != null) {
                if (iB < 0) {
                    iB = 0;
                }
                lVar.invoke(Integer.valueOf(iB));
            }
        }
        return oh5.f0.f319900a;
    }
}
