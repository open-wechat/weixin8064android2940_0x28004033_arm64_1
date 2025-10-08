package kd2;

import android.content.DialogInterface;
import kotlin.Result;

/* loaded from: classes.dex */
public final class r implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f288484d;

    public r(kotlinx.coroutines.q qVar) {
        this.f288484d = qVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Result.Companion companion = Result.INSTANCE;
        this.f288484d.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
    }
}
