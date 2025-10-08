package qf4;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import java.lang.ref.WeakReference;
import rg0.j1;

/* loaded from: classes10.dex */
public class h implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f336526d;

    /* renamed from: e */
    public final /* synthetic */ q f336527e;

    public h(q qVar, int i16) {
        this.f336527e = qVar;
        this.f336526d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        r1.t0(2, 1, x8.i1(), this.f336526d);
        q qVar = this.f336527e;
        WeakReference weakReference = qVar.f336549f;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        j1.i();
        j1.n().f345592b.a(385, qVar);
        qVar.getClass();
        ((w95.e) qVar.f336549f.get()).a(new pf4.d(-1), true);
    }
}
