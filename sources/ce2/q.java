package ce2;

import com.tencent.mm.ui.widget.dialog.o3;
import oh5.f0;
import wq4.i35;

/* loaded from: classes.dex */
public final class q extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f23210d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar) {
        super(2);
        this.f23210d = tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b bVar = (b) obj;
        ((Number) obj2).intValue();
        t tVar = this.f23210d;
        if (bVar != null) {
            i35 i35Var = (i35) tVar.C.getCustom(3);
            if (i35Var != null) {
                i35Var.set(0, Integer.valueOf(bVar.f23186c));
            }
            tVar.F3();
        }
        o3 o3Var = tVar.f23235z;
        if (o3Var != null) {
            o3Var.z();
        }
        return f0.f319900a;
    }
}
