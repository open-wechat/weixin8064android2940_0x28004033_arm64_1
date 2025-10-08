package g01;

import android.content.DialogInterface;
import com.tencent.mm.modelbase.n1;
import rg0.j1;

/* loaded from: classes7.dex */
public class m0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f234543d;

    public m0(n0 n0Var, n1 n1Var) {
        this.f234543d = n1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        j1.d().d(this.f234543d);
    }
}
