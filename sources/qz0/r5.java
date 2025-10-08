package qz0;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class r5 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oz0.b f341123d;

    public r5(s5 s5Var, oz0.b bVar) {
        this.f341123d = bVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f341123d);
    }
}
