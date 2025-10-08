package qz0;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class y implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oz0.d f341168d;

    public y(z zVar, oz0.d dVar) {
        this.f341168d = dVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f341168d);
    }
}
