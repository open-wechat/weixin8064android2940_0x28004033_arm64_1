package j52;

import android.content.DialogInterface;
import kotlin.Result;

/* loaded from: classes.dex */
public final class e4 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f276982d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f276983e;

    public e4(kotlin.jvm.internal.c0 c0Var, kotlinx.coroutines.q qVar) {
        this.f276982d = c0Var;
        this.f276983e = qVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        boolean z16 = this.f276982d.f292771d;
        kotlinx.coroutines.q qVar = this.f276983e;
        if (z16) {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
        }
    }
}
