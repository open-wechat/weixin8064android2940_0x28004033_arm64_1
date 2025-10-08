package bm1;

import android.app.Instrumentation;
import android.content.Intent;
import com.tencent.mm.ui.v9;
import kotlin.Result;
import kotlinx.coroutines.q;

/* loaded from: classes8.dex */
public final class b implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f16984d;

    public b(q qVar) {
        this.f16984d = qVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        Result.Companion companion = Result.INSTANCE;
        this.f16984d.resumeWith(Result.m311constructorimpl(new Instrumentation.ActivityResult(i17, intent)));
    }
}
