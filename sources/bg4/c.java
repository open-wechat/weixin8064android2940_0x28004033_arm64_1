package bg4;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class c implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f15711d;

    public c(e eVar) {
        this.f15711d = eVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        e eVar = this.f15711d;
        eVar.f15713c.f(eVar.f390010a, null);
        eVar.f390010a.finish();
    }
}
