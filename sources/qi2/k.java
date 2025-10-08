package qi2;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import kotlin.coroutines.Continuation;
import sf2.q6;

/* loaded from: classes2.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f337367d;

    /* renamed from: e, reason: collision with root package name */
    public int f337368e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f337369f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q6 f337370g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderRefreshLayout f337371h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, q6 q6Var, FinderRefreshLayout finderRefreshLayout, Continuation continuation) {
        super(2, continuation);
        this.f337369f = lVar;
        this.f337370g = q6Var;
        this.f337371h = finderRefreshLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f337369f, this.f337370g, this.f337371h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00e9  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qi2.k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
