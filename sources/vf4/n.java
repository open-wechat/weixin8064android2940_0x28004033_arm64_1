package vf4;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public class n implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ o f381447d;

    public n(o oVar) {
        this.f381447d = oVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f381447d.f381450e.show();
    }
}
