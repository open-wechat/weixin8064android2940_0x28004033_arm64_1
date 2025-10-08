package xp4;

import android.content.DialogInterface;
import nt0.n8;

/* loaded from: classes6.dex */
public class h4 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i4 f425984d;

    public h4(i4 i4Var) {
        this.f425984d = i4Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.modelbase.s1 s1VarE = n8.e();
        i4 i4Var = this.f425984d;
        s1VarE.d((com.tencent.mm.modelbase.n1) i4Var.f425993d.f426015f);
        i4Var.f425993d.f426016g = null;
    }
}
