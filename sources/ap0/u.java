package ap0;

import android.view.View;
import com.tencent.maas.material.MJMaterialInfo;

/* loaded from: classes12.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f8474d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f8475e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(a0 a0Var, String str) {
        super(1);
        this.f8474d = a0Var;
        this.f8475e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJMaterialInfo mJMaterialInfo;
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        a0 a0Var = this.f8474d;
        op0.c cVarE4 = a0Var.e4();
        if (!kotlin.jvm.internal.o.b(this.f8475e, (cVarE4 == null || (mJMaterialInfo = cVarE4.f321275a) == null) ? null : op0.f.a(mJMaterialInfo))) {
            m mVar = (m) a0Var.f65158w;
            if (mVar != null && mVar.N) {
                a0Var.i4(q.f8464d);
            }
        }
        return Boolean.TRUE;
    }
}
