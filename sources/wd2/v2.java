package wd2;

import android.content.DialogInterface;
import android.content.res.Resources;

/* loaded from: classes.dex */
public final class v2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x3 f391127d;

    public v2(x3 x3Var) {
        this.f391127d = x3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws Resources.NotFoundException {
        x3.B3(this.f391127d);
    }
}
