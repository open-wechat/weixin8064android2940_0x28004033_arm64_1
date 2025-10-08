package qo1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.Closeable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import zk5.w;
import zk5.z;

/* loaded from: classes12.dex */
public final class k implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final po1.c f338372d;

    /* renamed from: e, reason: collision with root package name */
    public final n f338373e;

    /* renamed from: f, reason: collision with root package name */
    public final w f338374f;

    /* renamed from: g, reason: collision with root package name */
    public final x0 f338375g;

    /* JADX WARN: Multi-variable type inference failed */
    public k(po1.c mtrTask) {
        o.g(mtrTask, "mtrTask");
        this.f338372d = mtrTask;
        n nVar = new n();
        this.f338373e = nVar;
        w wVarA = z.a(Integer.MAX_VALUE, null, null, 6, null);
        ((zk5.o) wVarA).d(new g(this));
        this.f338374f = wVarA;
        this.f338375g = y0.a(nVar.plus(r3.a(null, 1, null)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Object objM311constructorimpl;
        m2.j("MicroMsg.MTR.MTRExecutor", "executor stopped", null);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(Boolean.valueOf(zk5.x0.a(this.f338374f, null, 1, null)));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Result.m317isFailureimpl(objM311constructorimpl);
    }
}
