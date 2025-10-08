package k01;

import android.content.DialogInterface;
import com.tencent.mm.modelsimple.v0;
import rg0.j1;

/* loaded from: classes6.dex */
public final class b implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f285336d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f285337e;

    public b(v0 v0Var, g gVar) {
        this.f285336d = v0Var;
        this.f285337e = gVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        j1.d().d(this.f285336d);
        g gVar = this.f285337e;
        gVar.getClass();
        j1.d().s(701, gVar);
        j1.d().s(252, gVar);
    }
}
