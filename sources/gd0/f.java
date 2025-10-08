package gd0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlinx.coroutines.q;

/* loaded from: classes2.dex */
public final class f implements oj0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f237504a;

    public f(q qVar) {
        this.f237504a = qVar;
    }

    @Override // oj0.a
    public final void a(boolean z16, Object[] objArr) {
        m2.s("MicroMsg.FinderDataSource", "onImageDownload: success=" + z16, null);
        if (z16) {
            return;
        }
        this.f237504a.resumeWith(Result.m311constructorimpl(null));
    }
}
