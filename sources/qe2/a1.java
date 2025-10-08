package qe2;

import java.util.Iterator;
import wq4.ur1;

/* loaded from: classes.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f336073d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ur1 f336074e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(j1 j1Var, ur1 ur1Var) {
        super(0);
        this.f336073d = j1Var;
        this.f336074e = ur1Var;
    }

    @Override // di5.a
    public Object invoke() {
        j1 j1Var = this.f336073d;
        Iterator it = j1Var.f336192d.iterator();
        boolean z16 = false;
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (((ur1) it.next()).getInteger(0) == this.f336074e.getInteger(0)) {
                break;
            }
            i16++;
        }
        if (i16 >= 0 && i16 < j1Var.getItemCount()) {
            z16 = true;
        }
        if (z16) {
            j1Var.notifyItemChanged(i16, 1);
        }
        return oh5.f0.f319900a;
    }
}
