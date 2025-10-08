package v74;

import android.content.DialogInterface;
import vj.a9;

/* loaded from: classes12.dex */
public final class h implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a9 f380047d;

    public h(a9 a9Var) {
        this.f380047d = a9Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        z.a(this.f380047d);
    }
}
