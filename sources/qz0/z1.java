package qz0;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes7.dex */
public class z1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a2 f341173d;

    public z1(a2 a2Var) {
        this.f341173d = a2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        intent.addFlags(67108864);
        intent.putExtra("exit_and_restart", true);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.r(intent, this.f341173d.f340965a);
    }
}
