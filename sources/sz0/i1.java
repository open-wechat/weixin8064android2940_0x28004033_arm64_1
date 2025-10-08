package sz0;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class i1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f359741d;

    public i1(m1 m1Var) {
        this.f359741d = m1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f359741d.f359753e = true;
    }
}
