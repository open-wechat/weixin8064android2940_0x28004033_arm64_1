package c72;

import android.graphics.Bitmap;
import java.util.LinkedList;
import wq4.qe0;
import wq4.ve0;

/* loaded from: classes13.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f20060d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f20061e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(l2 l2Var, Bitmap bitmap) {
        super(0);
        this.f20060d = l2Var;
        this.f20061e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList;
        ve0 ve0Var;
        l2 l2Var = this.f20060d;
        b2 b2VarV3 = l2Var.f20097a.V3();
        x xVar = l2Var.f20097a;
        qe0 qe0Var = xVar.f20178q;
        float f16 = (qe0Var == null || (linkedList = qe0Var.f408220d) == null || (ve0Var = (ve0) ph5.n0.X(linkedList)) == null) ? 1.0f : ve0Var.f412437i;
        Bitmap bitmap = this.f20061e;
        b2VarV3.d("select_editor", bitmap, f16);
        xVar.T3().c("select_editor", bitmap);
        return oh5.f0.f319900a;
    }
}
