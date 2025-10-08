package wk2;

import android.content.DialogInterface;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class q5 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f393049d;

    public q5(Continuation continuation) {
        this.f393049d = continuation;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        Result.Companion companion = Result.INSTANCE;
        this.f393049d.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
    }
}
