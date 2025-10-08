package kd2;

import android.content.DialogInterface;
import kotlin.Result;

/* loaded from: classes.dex */
public final class y implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f288503d;

    public y(kotlinx.coroutines.q qVar) {
        this.f288503d = qVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f288503d.resumeWith(Result.m311constructorimpl(new m(10000)));
    }
}
