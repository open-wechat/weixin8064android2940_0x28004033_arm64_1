package bh3;

import android.content.DialogInterface;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class m1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f16050d;

    public m1(n1 n1Var) {
        this.f16050d = n1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        n1 n1Var = this.f16050d;
        xg3.v0 v0Var = n1Var.f16057d;
        int i17 = v0Var.f423526g;
        if (i17 == 0 || i17 == 1) {
            zg3.a aVar = (zg3.a) ((HashMap) n1Var.f16059f.f16110i).get(v0Var.f423523d);
            if (aVar != null) {
                rg0.j1.n().f345592b.d(aVar);
            }
        }
        ((HashMap) n1Var.f16059f.f16109h).remove(n1Var.f16057d.f423523d);
        ((HashMap) n1Var.f16059f.f16110i).remove(n1Var.f16057d.f423523d);
        n1Var.f16059f.f16106e.removeView(n1Var.f16058e);
        n1Var.f16059f.b();
    }
}
