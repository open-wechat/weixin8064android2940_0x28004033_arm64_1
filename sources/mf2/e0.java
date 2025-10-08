package mf2;

import com.tencent.mm.plugin.finder.member.ui.FinderMemberSearchUI;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class e0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f304771d;

    /* renamed from: e */
    public final /* synthetic */ FinderMemberSearchUI f304772e;

    /* renamed from: f */
    public int f304773f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(FinderMemberSearchUI finderMemberSearchUI, Continuation continuation) {
        super(continuation);
        this.f304772e = finderMemberSearchUI;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f304771d = obj;
        this.f304773f |= Integer.MIN_VALUE;
        Object objT6 = FinderMemberSearchUI.T6(this.f304772e, null, this);
        return objT6 == uh5.a.f373049d ? objT6 : Result.m310boximpl(objT6);
    }
}
