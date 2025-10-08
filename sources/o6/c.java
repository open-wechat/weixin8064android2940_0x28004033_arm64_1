package o6;

import android.content.Context;
import android.graphics.Paint;
import bm5.m;
import coil.size.Size;
import java.io.InterruptedIOException;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.r;

/* loaded from: classes12.dex */
public final class c implements g {

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f316757c = {"image/jpeg", "image/webp", "image/heic", "image/heif"};

    /* renamed from: a, reason: collision with root package name */
    public final Context f316758a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f316759b;

    public c(Context context) {
        o.g(context, "context");
        this.f316758a = context;
        this.f316759b = new Paint(3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0354  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final o6.e c(o6.c r31, l6.a r32, bm5.h0 r33, coil.size.Size r34, o6.k r35) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 865
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o6.c.c(o6.c, l6.a, bm5.h0, coil.size.Size, o6.k):o6.e");
    }

    @Override // o6.g
    public boolean a(m source, String str) {
        o.g(source, "source");
        return true;
    }

    @Override // o6.g
    public Object b(l6.a aVar, m mVar, Size size, k kVar, Continuation continuation) throws Exception {
        r rVar = new r(uh5.f.b(continuation), 1);
        rVar.j();
        try {
            j jVar = new j(rVar, mVar);
            try {
                rVar.resumeWith(Result.m311constructorimpl(c(this, aVar, jVar, size, kVar)));
                Object objI = rVar.i();
                uh5.a aVar2 = uh5.a.f373049d;
                return objI;
            } finally {
                jVar.a();
            }
        } catch (Exception e16) {
            if (!(e16 instanceof InterruptedException) && !(e16 instanceof InterruptedIOException)) {
                throw e16;
            }
            Throwable thInitCause = new CancellationException("Blocking call was interrupted due to parent cancellation.").initCause(e16);
            o.f(thInitCause, "CancellationException(\"B\u2026n.\").initCause(exception)");
            throw thInitCause;
        }
    }
}
