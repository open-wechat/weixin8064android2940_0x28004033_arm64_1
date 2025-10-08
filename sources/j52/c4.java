package j52;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class c4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f276938d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h4 f276939e;

    public c4(kotlin.jvm.internal.c0 c0Var, h4 h4Var) {
        this.f276938d = c0Var;
        this.f276939e = h4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f276938d.f292771d = true;
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        t3 t3Var = this.f276939e.B3().f277299g;
        if (t3Var != null) {
            t3Var.a();
        }
    }
}
