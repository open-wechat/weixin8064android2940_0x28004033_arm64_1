package dc4;

import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes13.dex */
public final class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d1 f209989d;

    public b1(d1 d1Var) {
        this.f209989d = d1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d1 d1Var = this.f209989d;
        r3 r3Var = d1Var.f209998h;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        d1Var.f209998h = null;
    }
}
