package to2;

import android.content.DialogInterface;
import com.tencent.mm.ui.MMActivity;
import fk2.f3;

/* loaded from: classes9.dex */
public final class a0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f366168d;

    public a0(MMActivity mMActivity) {
        this.f366168d = mMActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        f3 f3Var = (f3) bv4.n0.c(f3.class);
        MMActivity mMActivity = this.f366168d;
        f3Var.Ta(mMActivity, 4);
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        pp4.u.g(mMActivity);
    }
}
