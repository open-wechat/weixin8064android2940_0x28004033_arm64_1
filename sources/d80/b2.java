package d80;

import android.content.DialogInterface;
import kotlin.Result;

/* loaded from: classes10.dex */
public final class b2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f208840d;

    public b2(kotlinx.coroutines.q qVar) {
        this.f208840d = qVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        Result.Companion companion = Result.INSTANCE;
        this.f208840d.resumeWith(Result.m311constructorimpl(new e80.g1(-1, -4, 0, null, null, null, 0, 124, null)));
    }
}
