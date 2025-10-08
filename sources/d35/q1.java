package d35;

import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f207948d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(l2 l2Var) {
        super(0);
        this.f207948d = l2Var;
    }

    @Override // di5.a
    public Object invoke() {
        l2 l2Var = this.f207948d;
        hl.i1 i1VarN3 = l2Var.N3();
        if (i1VarN3.f262674e == null) {
            i1VarN3.f262674e = (LinearLayout) i1VarN3.f262670a.findViewById(R.id.sox);
        }
        LinearLayout linearLayout = i1VarN3.f262674e;
        linearLayout.setOnClickListener(new p1(l2Var));
        return linearLayout;
    }
}
