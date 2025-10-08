package j52;

import android.content.DialogInterface;
import kotlin.Result;

/* loaded from: classes.dex */
public final class b4 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f276921d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f276922e;

    public b4(kotlin.jvm.internal.c0 c0Var, kotlinx.coroutines.q qVar) {
        this.f276921d = c0Var;
        this.f276922e = qVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.f276921d.f292771d) {
            return;
        }
        Result.Companion companion = Result.INSTANCE;
        this.f276922e.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
    }
}
