package qz0;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes7.dex */
public class y1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a2 f341169d;

    public y1(a2 a2Var) {
        this.f341169d = a2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        intent.addFlags(67108864);
        intent.putExtra("exit_and_restart", true);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.r(intent, this.f341169d.f340965a);
    }
}
