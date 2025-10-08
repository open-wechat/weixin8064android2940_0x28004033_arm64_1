package p62;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class c5 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l8 f324673d;

    public c5(l8 l8Var) {
        this.f324673d = l8Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f324673d.getActivity().finish();
    }
}
