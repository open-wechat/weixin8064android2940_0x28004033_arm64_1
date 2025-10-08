package qz0;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class y4 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f5 f341170d;

    public y4(f5 f5Var) {
        this.f341170d = f5Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f341170d.b();
    }
}
