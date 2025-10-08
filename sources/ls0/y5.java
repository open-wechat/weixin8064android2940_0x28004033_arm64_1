package ls0;

import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.model.MJTemplateBuildResult;

/* loaded from: classes6.dex */
public final class y5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l7 f300183d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJTemplateBuildResult f300184e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(l7 l7Var, MJTemplateBuildResult mJTemplateBuildResult) {
        super(1);
        this.f300183d = l7Var;
        this.f300184e = mJTemplateBuildResult;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJMovieSession.OnComplete it = (MJMovieSession.OnComplete) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return this.f300183d.f299793a.switchTemplateWithBuildResult(this.f300184e, it);
    }
}
