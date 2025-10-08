package wk2;

import android.content.DialogInterface;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r5 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f393061d;

    public r5(Continuation continuation) {
        this.f393061d = continuation;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Result.Companion companion = Result.INSTANCE;
        this.f393061d.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
    }
}
