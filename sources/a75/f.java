package a75;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class f implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ g f1504d;

    public f(g gVar) {
        this.f1504d = gVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f1504d.f1505d.f200338y = false;
    }
}
