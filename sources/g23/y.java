package g23;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.luckymoney.ui.vc;

/* loaded from: classes7.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f235223d;

    public y(c0 c0Var) {
        this.f235223d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0Var = this.f235223d;
        c0Var.getClass();
        c0Var.D3(false);
        AppCompatActivity activity = c0Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((vc) d05.z.f207384a.a(activity).a(vc.class)).B3(true);
    }
}
