package j52;

import android.widget.TextView;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.q00;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f277288d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(v1 v1Var) {
        super(1);
        this.f277288d = v1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        qc2.g gVar = (qc2.g) obj;
        if (gVar != null) {
            int i16 = gVar.f335477a;
            v1 v1Var = this.f277288d;
            v1Var.L = i16;
            v1Var.K3(null);
            long j16 = gVar.f335478b;
            ((TextView) ((oh5.n) v1Var.f277253h).getValue()).setText(String.valueOf(j16));
            v1Var.H = j16;
            LinkedList<qc2.f> linkedList = gVar.f335479c;
            ArrayList arrayList = new ArrayList(ph5.d0.q(linkedList, 10));
            for (qc2.f fVar : linkedList) {
                boolean z16 = fVar.f335452a;
                q00 q00Var = fVar.f335453b;
                if (!z16) {
                    q00Var.set(1, 0);
                }
                arrayList.add(q00Var);
            }
            v1Var.D = new LinkedList(arrayList);
            ((q) ((oh5.n) v1Var.B).getValue()).v();
        }
        return oh5.f0.f319900a;
    }
}
