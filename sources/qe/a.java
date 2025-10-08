package qe;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public final class a implements DialogInterface.OnMultiChoiceClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean[] f335808a;

    public a(boolean[] zArr) {
        this.f335808a = zArr;
    }

    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
    public final void onClick(DialogInterface dialogInterface, int i16, boolean z16) {
        this.f335808a[i16] = z16;
    }
}
