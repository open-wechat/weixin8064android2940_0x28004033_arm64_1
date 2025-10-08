package c72;

import android.graphics.Bitmap;
import java.util.LinkedList;
import wq4.qe0;
import wq4.ve0;

/* loaded from: classes13.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f20120d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f20121e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(x xVar, Bitmap bitmap) {
        super(0);
        this.f20120d = xVar;
        this.f20121e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList linkedList;
        ve0 ve0Var;
        x xVar = this.f20120d;
        b2 b2VarV3 = xVar.V3();
        qe0 qe0Var = xVar.f20178q;
        float f16 = (qe0Var == null || (linkedList = qe0Var.f408220d) == null || (ve0Var = (ve0) ph5.n0.X(linkedList)) == null) ? 1.0f : ve0Var.f412437i;
        Bitmap bitmap = this.f20121e;
        b2VarV3.d("setTextBitmap", bitmap, f16);
        xVar.T3().c("setTextBitmap", bitmap);
        return oh5.f0.f319900a;
    }
}
