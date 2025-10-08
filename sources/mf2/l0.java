package mf2;

import com.tencent.mm.plugin.finder.member.ui.FinderMemberSearchUI;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f304806d;

    /* renamed from: e, reason: collision with root package name */
    public int f304807e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderMemberSearchUI f304808f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f304809g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f304810h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(FinderMemberSearchUI finderMemberSearchUI, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f304808f = finderMemberSearchUI;
        this.f304809g = str;
        this.f304810h = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(this.f304808f, this.f304809g, this.f304810h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ea  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: mf2.l0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
