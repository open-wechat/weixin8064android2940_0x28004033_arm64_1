package b45;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class w5 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ x5 f12440d;

    public w5(x5 x5Var) {
        this.f12440d = x5Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f12440d.f12465a.f12042c = true;
    }
}
