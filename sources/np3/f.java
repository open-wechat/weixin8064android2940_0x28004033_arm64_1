package np3;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class f implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ i f313286d;

    public f(i iVar) {
        this.f313286d = iVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        m mVar = this.f313286d.f313290d;
        mVar.f313296c = true;
        mVar.f313297d.cancel();
    }
}
