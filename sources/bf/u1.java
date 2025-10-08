package bf;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class u1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s1 f14993d;

    /* renamed from: e */
    public final /* synthetic */ c2 f14994e;

    /* renamed from: f */
    public final /* synthetic */ v1 f14995f;

    public u1(s1 s1Var, c2 c2Var, v1 v1Var) {
        this.f14993d = s1Var;
        this.f14994e = c2Var;
        this.f14995f = v1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s1 s1Var = this.f14993d;
        s1Var.f14984e.setVisibility(8);
        TextView textView = s1Var.f14983d;
        c2 c2Var = this.f14994e;
        boolean zA = c2.a(c2Var);
        v1 v1Var = this.f14995f;
        textView.setText(zA ? v1Var.w(R.string.s9) : c2Var.f14879f.f14867c.isEmpty() ? v1Var.w(R.string.s7) : v1Var.w(R.string.s6));
    }
}
