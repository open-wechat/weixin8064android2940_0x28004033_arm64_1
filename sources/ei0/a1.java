package ei0;

import android.opengl.EGLContext;

/* loaded from: classes13.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ri0.z0 f221379d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f221380e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(ri0.z0 z0Var, i1 i1Var) {
        super(3);
        this.f221379d = z0Var;
        this.f221380e = i1Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        int iIntValue3 = ((Number) obj3).intValue();
        um0.h hVar = this.f221379d.f346300l;
        EGLContext eGLContext = hVar != null ? hVar.f374258c : null;
        if (eGLContext != null) {
            v0 v0Var = this.f221380e.f221425a;
            v0Var.p0(eGLContext, iIntValue, iIntValue2, iIntValue3, 0L, v0Var.f221485e);
        }
        return oh5.f0.f319900a;
    }
}
