package op1;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r1;

/* loaded from: classes7.dex */
public class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v f321327d;

    public u(v vVar) {
        this.f321327d = vVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        v vVar = this.f321327d;
        r1 r1Var = new r1(vVar.f321329b);
        r1Var.g(vVar.f321329b.getString(R.string.brf));
        r1Var.m(R.string.x1);
        r1Var.a(false);
        r1Var.o();
    }
}
