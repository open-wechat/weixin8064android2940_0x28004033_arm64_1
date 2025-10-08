package sf2;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import kotlin.Result;

/* loaded from: classes2.dex */
public final class c6 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f355297a;

    public c6(m6 m6Var, kotlinx.coroutines.q qVar) {
        this.f355297a = qVar;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        oh5.f0 f0Var;
        Bitmap bitmap = (Bitmap) obj;
        kotlinx.coroutines.q qVar = this.f355297a;
        if (bitmap != null) {
            Result.Companion companion = Result.INSTANCE;
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(new BitmapDrawable(bitmap)));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(null));
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SyncGetImageModel", "getImage resource :" + bitmap, null);
    }
}
