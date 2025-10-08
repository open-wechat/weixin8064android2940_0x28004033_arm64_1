package kd2;

import android.content.Intent;
import com.tencent.mm.ui.rc;
import kotlin.Result;

/* loaded from: classes.dex */
public final class d0 implements rc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f288453a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f288454b;

    public d0(kotlinx.coroutines.q qVar, int i16) {
        this.f288453a = qVar;
        this.f288454b = i16;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        Result.Companion companion = Result.INSTANCE;
        this.f288453a.resumeWith(Result.m311constructorimpl(new m(this.f288454b)));
    }
}
