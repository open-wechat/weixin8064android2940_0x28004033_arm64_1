package xq0;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes6.dex */
public final class i3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j3 f426417d;

    /* renamed from: e */
    public final /* synthetic */ String f426418e;

    public i3(j3 j3Var, String str) {
        this.f426417d = j3Var;
        this.f426418e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j3 j3Var = this.f426417d;
        View view = j3Var.f426200d;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) j3Var.f426200d).setText(this.f426418e);
    }
}
