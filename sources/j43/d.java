package j43;

import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes7.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f276661d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q3 f276662e;

    public d(r3 r3Var, q3 q3Var) {
        this.f276661d = r3Var;
        this.f276662e = q3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        r3 r3Var = this.f276661d;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f276662e.sendEmptyMessage(0);
        }
    }
}
