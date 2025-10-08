package f54;

import android.content.DialogInterface;
import com.tencent.mm.modelbase.n1;
import rg0.j1;

/* loaded from: classes4.dex */
public final class m implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f226029d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f226030e;

    public m(n1 n1Var, n nVar) {
        this.f226029d = n1Var;
        this.f226030e = nVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        j1.d().d(this.f226029d);
        j1.d().s(4245, this.f226030e);
    }
}
