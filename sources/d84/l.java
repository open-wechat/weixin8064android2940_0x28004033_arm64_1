package d84;

import java.util.HashMap;
import kotlin.jvm.internal.h0;
import y64.f0;

/* loaded from: classes9.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f209038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f209039e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f209040f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(q qVar, h0 h0Var, HashMap map) {
        super(1);
        this.f209038d = qVar;
        this.f209039e = h0Var;
        this.f209040f = map;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Number) obj).longValue();
        q qVar = this.f209038d;
        ((f0) qVar.f209053b).enableTPAssetResourceLoader(qVar.f209072u, null);
        y64.c cVar = qVar.f209053b;
        ((f0) cVar).setDataSource((String) this.f209039e.f292782d, this.f209040f);
        ((f0) cVar).prepareAsync();
        return oh5.f0.f319900a;
    }
}
