package o72;

import android.graphics.Bitmap;
import kotlin.Result;
import kotlin.jvm.internal.c0;
import kotlinx.coroutines.r;

/* loaded from: classes.dex */
public final class m implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f317087a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f317088b;

    public m(c0 c0Var, kotlinx.coroutines.q qVar) {
        this.f317087a = c0Var;
        this.f317088b = qVar;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        c0 c0Var = this.f317087a;
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        ((r) this.f317088b).resumeWith(Result.m311constructorimpl(bitmap));
    }
}
