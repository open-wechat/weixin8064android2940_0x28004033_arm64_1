package qe2;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class m2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2 f336217d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(z2 z2Var) {
        super(0);
        this.f336217d = z2Var;
    }

    @Override // di5.a
    public Object invoke() {
        z2 z2Var = this.f336217d;
        LinkedList linkedList = z2Var.f336338i;
        if (linkedList != null) {
            linkedList.clear();
        }
        z2Var.f336338i = new LinkedList();
        return oh5.f0.f319900a;
    }
}
