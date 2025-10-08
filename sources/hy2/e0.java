package hy2;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class e0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f265639d;

    public e0(d0 d0Var) {
        this.f265639d = d0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        d0 d0Var = this.f265639d;
        if (d0Var.f265627d.g()) {
            d0Var.e();
        }
    }
}
