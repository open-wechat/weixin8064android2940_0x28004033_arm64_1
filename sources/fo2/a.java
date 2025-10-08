package fo2;

import com.tencent.mm.plugin.finder.view.image.FinderImageBanner;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes2.dex */
public final class a extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImageBanner f232330d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(FinderImageBanner finderImageBanner, Continuation continuation) {
        super(2, continuation);
        this.f232330d = finderImageBanner;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f232330d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a aVar = (a) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        aVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        FinderImageBanner.c(this.f232330d);
        return f0.f319900a;
    }
}
