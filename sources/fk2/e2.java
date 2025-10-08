package fk2;

import com.tencent.mm.vfs.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class e2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f230295d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(String str, Continuation continuation) {
        super(2, continuation);
        this.f230295d = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e2(this.f230295d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e2 e2Var = (e2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        String strA = k2.a(k2.f230402a);
        if (w6.k(strA)) {
            w6.h(strA);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostReportLogic", "removeLoadingInfoFile source:" + this.f230295d, null);
        }
        return oh5.f0.f319900a;
    }
}
