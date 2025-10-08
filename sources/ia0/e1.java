package ia0;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class e1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t54.c f268617d;

    public e1(t54.c cVar) {
        this.f268617d = cVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f268617d);
    }
}
