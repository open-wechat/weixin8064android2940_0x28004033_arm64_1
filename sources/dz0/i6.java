package dz0;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class i6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f217221d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(Continuation continuation) {
        super(1);
        this.f217221d = continuation;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "[requestFinderMentionList] errCode = " + (fVar != null ? Integer.valueOf(fVar.f66521b) : null) + ", errType = " + (fVar != null ? Integer.valueOf(fVar.f66520a) : null), null);
        Result.Companion companion = Result.INSTANCE;
        oh5.f0 f0Var = oh5.f0.f319900a;
        this.f217221d.resumeWith(Result.m311constructorimpl(f0Var));
        return f0Var;
    }
}
