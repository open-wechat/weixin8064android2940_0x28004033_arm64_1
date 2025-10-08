package to2;

import android.content.DialogInterface;
import com.tencent.mm.ui.MMActivity;
import fk2.f3;

/* loaded from: classes9.dex */
public final class b0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f366171d;

    public b0(MMActivity mMActivity) {
        this.f366171d = mMActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        ((f3) bv4.n0.c(f3.class)).Ta(this.f366171d, 3);
    }
}
