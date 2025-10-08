package i05;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class g0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f266027d;

    public g0(j0 j0Var, Runnable runnable) {
        this.f266027d = runnable;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f266027d.run();
    }
}
