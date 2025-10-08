package us0;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class a0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f375275d;

    public a0(f0 f0Var) {
        this.f375275d = f0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        f0 f0Var = this.f375275d;
        f0Var.f375288f = true;
        AppCompatActivity activity = f0Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((k) d05.z.f207384a.a(activity).a(k.class)).E3(true);
    }
}
