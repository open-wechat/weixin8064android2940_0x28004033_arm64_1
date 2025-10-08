package mf2;

import com.tencent.mm.plugin.finder.member.ui.FinderMemberQAVideoUI;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f304767d;

    /* renamed from: e */
    public final /* synthetic */ FinderMemberQAVideoUI f304768e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(FinderMemberQAVideoUI finderMemberQAVideoUI, Continuation continuation) {
        super(2, continuation);
        this.f304768e = finderMemberQAVideoUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f304768e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00a8 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mf2.d0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
