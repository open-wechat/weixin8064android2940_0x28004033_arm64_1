package bm1;

import android.app.Instrumentation;
import android.content.Intent;
import kotlin.Result;
import kotlinx.coroutines.q;
import ue.k;

/* loaded from: classes8.dex */
public final class d implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f16986a;

    public d(q qVar) {
        this.f16986a = qVar;
    }

    @Override // ue.k
    public final void onResult(int i16, Intent intent) {
        Result.Companion companion = Result.INSTANCE;
        this.f16986a.resumeWith(Result.m311constructorimpl(new Instrumentation.ActivityResult(i16, intent)));
    }
}
