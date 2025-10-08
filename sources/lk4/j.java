package lk4;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class j implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ l f298589d;

    public j(l lVar) {
        this.f298589d = lVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f298589d.b();
    }
}
