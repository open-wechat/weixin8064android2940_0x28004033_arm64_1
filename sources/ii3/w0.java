package ii3;

import java.util.LinkedList;

/* loaded from: classes12.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ z0 f270427d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(z0 z0Var) {
        super(3);
        this.f270427d = z0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        LinkedList it = (LinkedList) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        kotlin.jvm.internal.o.g(it, "it");
        z0 z0Var = this.f270427d;
        z0Var.f270340x = false;
        di5.q qVar = z0Var.D;
        if (qVar != null) {
            qVar.invoke(it, Boolean.valueOf(zBooleanValue), Boolean.valueOf(zBooleanValue2));
        }
        return oh5.f0.f319900a;
    }
}
