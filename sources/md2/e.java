package md2;

import android.content.Context;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import nt0.kc;

/* loaded from: classes13.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f304000a = new e();

    public static final void a(kotlin.jvm.internal.c0 c0Var, kotlinx.coroutines.q qVar, com.tencent.mm.plugin.finder.assist.w0 w0Var) {
        if (c0Var.f292771d) {
            return;
        }
        c0Var.f292771d = true;
        ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(w0Var));
    }

    public final Object b(Context context, int i16, String str, boolean z16, boolean z17, String str2, long j16, String str3, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        long jC = kc.c();
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        d dVar = new d(c0Var, rVar);
        ((g70.f) ((h70.i) bv4.n0.c(h70.i.class))).getClass();
        RequestFloatWindowPermissionDialog.I6(context, i16, str, dVar, z16, z17, str2);
        ah0.v.T(3000L, new b(c0Var, jC, str3, dVar, rVar));
        ah0.v.T(j16, new c(c0Var, str3, dVar, rVar));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }
}
