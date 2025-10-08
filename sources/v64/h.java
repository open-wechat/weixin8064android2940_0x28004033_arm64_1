package v64;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class h implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f379467a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f379468b;

    public h(n nVar, Continuation continuation) {
        this.f379467a = nVar;
        this.f379468b = continuation;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        m2.j(this.f379467a.f379478k, "loadImageBitmap finished, url:" + aVar + ", resource:" + bitmap, null);
        this.f379468b.resumeWith(Result.m311constructorimpl(bitmap));
    }
}
