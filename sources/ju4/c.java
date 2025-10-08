package ju4;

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
import o6.g;
import o6.j;
import o6.k;
import uh5.f;

/* loaded from: classes12.dex */
public final class c implements g {

    /* renamed from: c */
    public static final String[] f284321c = {"image/jpeg", "image/webp", "image/heic", "image/heif"};

    /* renamed from: a */
    public final Context f284322a;

    /* renamed from: b */
    public final Paint f284323b;

    public c(Context context) {
        o.g(context, "context");
        this.f284322a = context;
        this.f284323b = new Paint(3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:211:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0249  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final o6.e c(ju4.c r26, l6.a r27, bm5.h0 r28, coil.size.Size r29, o6.k r30) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 688
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ju4.c.c(ju4.c, l6.a, bm5.h0, coil.size.Size, o6.k):o6.e");
    }

    @Override // o6.g
    public boolean a(m source, String str) {
        o.g(source, "source");
        return true;
    }

    @Override // o6.g
    public Object b(l6.a aVar, m mVar, Size size, k kVar, Continuation continuation) throws Exception {
        r rVar = new r(f.b(continuation), 1);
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
