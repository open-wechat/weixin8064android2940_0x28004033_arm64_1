package tf3;

import android.content.DialogInterface;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes7.dex */
public class x implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f364285d;

    public x(a0 a0Var) {
        this.f364285d = a0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws NoSuchAlgorithmException {
        a0 a0Var = this.f364285d;
        a0.b(a0Var, true);
        if (a0Var.f364244e.getSource() == 18) {
            a0Var.f364245f = 9;
        }
    }
}
