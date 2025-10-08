package v44;

import android.content.DialogInterface;
import com.tencent.mm.modelbase.n1;
import rg0.j1;

/* loaded from: classes3.dex */
public final class t implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f378333d;

    public t(n1 n1Var) {
        this.f378333d = n1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        j1.d().d(this.f378333d);
    }
}
