package xx0;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class f implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wy0.b f428180d;

    public f(wy0.b bVar) {
        this.f428180d = bVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f428180d.a(dialogInterface);
    }
}
