package um1;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f374317d;

    public i(q qVar) {
        this.f374317d = qVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f374317d.a();
    }
}
