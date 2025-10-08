package cr;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class p implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dr.f0 f205440d;

    public p(b0 b0Var, dr.f0 f0Var) {
        this.f205440d = f0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f205440d.onCancel();
    }
}
