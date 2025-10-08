package wf5;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class q implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r f391808d;

    public q(r rVar) {
        this.f391808d = rVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f391808d.f391810b.dismiss();
    }
}
