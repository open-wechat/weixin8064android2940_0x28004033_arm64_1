package cc2;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public final class z5 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f22818d;

    public z5(p8 p8Var) {
        this.f22818d = p8Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f22818d.f22515a, "dismiss half dialog", null);
    }
}
