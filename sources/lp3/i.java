package lp3;

import android.content.DialogInterface;

/* loaded from: classes14.dex */
public class i implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ j f299108d;

    public i(j jVar) {
        this.f299108d = jVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        j jVar = this.f299108d;
        k kVar = jVar.f299110d;
        u uVar = kVar.f299111d;
        if (uVar != null) {
            uVar.a(kVar.f299112e, false, null);
        }
        jVar.f299110d.a();
    }
}
