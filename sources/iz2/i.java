package iz2;

import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegGetInfoUI;
import com.tencent.mm.sdk.platformtools.g5;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.ui.widget.dialog.r3;
import tw4.e1;
import yy0.c1;

/* loaded from: classes12.dex */
public final class i implements a45.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ KidsWatchRegGetInfoUI f275213d;

    public i(KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI) {
        this.f275213d = kidsWatchRegGetInfoUI;
    }

    @Override // a45.e
    public void K5(String text) {
        kotlin.jvm.internal.o.g(text, "text");
        KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI = this.f275213d;
        r3 r3Var = kidsWatchRegGetInfoUI.f134675r;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        e1.i(kidsWatchRegGetInfoUI.getContext(), R.string.it9, R.string.itb);
    }

    @Override // a45.e
    public void f1(String text) {
        kotlin.jvm.internal.o.g(text, "text");
        int i16 = KidsWatchRegGetInfoUI.f134664u;
        KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI = this.f275213d;
        kidsWatchRegGetInfoUI.f134669i = g5.h(kidsWatchRegGetInfoUI.K6().f234346m.getText().toString());
        String str = kidsWatchRegGetInfoUI.f134671n + kidsWatchRegGetInfoUI.f134669i;
        kidsWatchRegGetInfoUI.hideVKB();
        if (!kidsWatchRegGetInfoUI.f134674q) {
            ((c1) kidsWatchRegGetInfoUI.f134677t).a(kidsWatchRegGetInfoUI, new a(kidsWatchRegGetInfoUI, str));
            return;
        }
        r3 r3Var = kidsWatchRegGetInfoUI.f134675r;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        String string = kidsWatchRegGetInfoUI.getString(R.string.gbc, k2.d(), "CN", "kidswatchreg", 1, 0);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        dr.c0 c0Var = (dr.c0) n0.c(dr.c0.class);
        AppCompatActivity context = kidsWatchRegGetInfoUI.getContext();
        ((cr.a) c0Var).getClass();
        c01.b.c(context, string, 30847, false);
    }

    @Override // a45.e
    public void z0(String text) {
        kotlin.jvm.internal.o.g(text, "text");
        KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI = this.f275213d;
        r3 r3Var = kidsWatchRegGetInfoUI.f134675r;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        e1.i(kidsWatchRegGetInfoUI.getContext(), R.string.it_, R.string.itb);
    }
}
