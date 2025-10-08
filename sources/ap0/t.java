package ap0;

import android.view.View;
import com.tencent.maas.material.MJMaterialInfo;

/* loaded from: classes12.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f8472d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f8473e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(a0 a0Var, String str) {
        super(1);
        this.f8472d = a0Var;
        this.f8473e = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJMaterialInfo mJMaterialInfo;
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        a0 a0Var = this.f8472d;
        op0.c cVarE4 = a0Var.e4();
        boolean z16 = true;
        if (!kotlin.jvm.internal.o.b(this.f8473e, (cVarE4 == null || (mJMaterialInfo = cVarE4.f321275a) == null) ? null : op0.f.a(mJMaterialInfo))) {
            boolean zI4 = a0Var.i4(p.f8463d);
            if (!a0Var.g4()) {
                z16 = zI4;
            }
        }
        return Boolean.valueOf(z16);
    }
}
