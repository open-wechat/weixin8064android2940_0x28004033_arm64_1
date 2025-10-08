package qz0;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class c5 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ f5 f340987d;

    public c5(f5 f5Var) {
        this.f340987d = f5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f340987d.f341011g = null;
    }
}
