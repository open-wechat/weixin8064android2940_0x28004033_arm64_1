package dt0;

import android.graphics.Bitmap;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import mj0.n;

/* loaded from: classes.dex */
public final class j implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f215945a;

    public j(Continuation continuation) {
        this.f215945a = continuation;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, n nVar, Object obj) {
        this.f215945a.resumeWith(Result.m311constructorimpl((Bitmap) obj));
    }
}
