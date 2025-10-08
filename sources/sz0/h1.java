package sz0;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class h1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f359738d;

    public h1(m1 m1Var) {
        this.f359738d = m1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f359738d.f359753e = true;
    }
}
