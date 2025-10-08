package w31;

import android.app.Dialog;
import android.content.DialogInterface;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;

/* loaded from: classes.dex */
public final class k implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f388760d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f388761e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f388762f;

    public k(c0 c0Var, di5.a aVar, h0 h0Var) {
        this.f388760d = c0Var;
        this.f388761e = aVar;
        this.f388762f = h0Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (!this.f388760d.f292771d) {
            this.f388761e.invoke();
        }
        com.tencent.mm.ui.widget.dialog.d.b((Dialog) this.f388762f.f292782d);
    }
}
