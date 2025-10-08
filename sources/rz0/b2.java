package rz0;

import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes7.dex */
public class b2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f350884d;

    public b2(c2 c2Var) {
        this.f350884d = c2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c2 c2Var = this.f350884d;
        c2Var.f350892f.e();
        r3 r3Var = c2Var.f350892f.f68877f;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }
}
