package o44;

import android.content.Intent;
import com.tencent.mm.ui.rc;
import kotlin.Result;

/* loaded from: classes7.dex */
public final class w implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f316523a;

    public w(kotlinx.coroutines.q qVar) {
        this.f316523a = qVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        kotlinx.coroutines.q qVar = this.f316523a;
        if (i16 == -1) {
            Result.Companion companion = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(m.f316497d));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(m.f316498e));
        }
    }
}
