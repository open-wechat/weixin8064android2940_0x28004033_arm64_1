package bg4;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class d implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f15712d;

    public d(e eVar) {
        this.f15712d = eVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        e eVar = this.f15712d;
        eVar.f15713c.f(eVar.f390010a, null);
        eVar.f390010a.finish();
    }
}
