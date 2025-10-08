package gd0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import kotlin.Result;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.q;
import mj0.n;
import oe2.q3;

/* loaded from: classes2.dex */
public final class e implements oj0.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f237503a;

    public e(q qVar) {
        this.f237503a = qVar;
    }

    @Override // oj0.c
    public void a(sj0.a url, n nVar, rj0.e eVar) {
        o.g(url, "url");
        String strI = w6.i(((q3) url.f356742a).getPath(), false);
        m2.j("MicroMsg.FinderDataSource", "onImageLoadFinish: url=" + url + ", path=" + strI, null);
        this.f237503a.resumeWith(Result.m311constructorimpl(strI));
    }

    @Override // oj0.c
    public void b(sj0.a aVar, n nVar) {
        m2.s("MicroMsg.FinderDataSource", "onImageLoadStart: " + aVar, null);
    }
}
