package xp4;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class z3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f426189d;

    public z3(d4 d4Var) {
        this.f426189d = d4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        d4 d4Var = this.f426189d;
        d4Var.f425938w = false;
        d4Var.b();
    }
}
