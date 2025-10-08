package tt1;

import com.tencent.mm.plugin.vlog.model.z;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes6.dex */
public final class m extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f366962d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Continuation f366963e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(c0 c0Var, Continuation continuation) {
        super(1);
        this.f366962d = c0Var;
        this.f366963e = continuation;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z result = (z) obj;
        o.g(result, "result");
        m2.j("MicroMsg.EmoticonCustomCreatePreprocessLogic", "process video: success " + result.f165721a, null);
        boolean z16 = result.f165721a;
        c0 c0Var = this.f366962d;
        if (z16) {
            c0Var.f292771d = true;
        } else {
            m2.e("MicroMsg.EmoticonCustomCreatePreprocessLogic", "failed to process video", null);
            c0Var.f292771d = false;
        }
        Result.Companion companion = Result.INSTANCE;
        f0 f0Var = f0.f319900a;
        this.f366963e.resumeWith(Result.m311constructorimpl(f0Var));
        return f0Var;
    }
}
