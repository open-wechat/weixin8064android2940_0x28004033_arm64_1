package g94;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class b implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ c f236867d;

    public b(c cVar) {
        this.f236867d = cVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        c cVar = this.f236867d;
        cVar.f236868d.b(false, null);
        cVar.f236868d.c();
    }
}
