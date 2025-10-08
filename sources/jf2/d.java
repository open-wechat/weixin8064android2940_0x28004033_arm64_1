package jf2;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.feed.model.internal.b1;
import com.tencent.mm.plugin.finder.member.mine.FinderMemberCardListContract$FinderMemberCardListLoader;
import oh5.f0;
import s65.q3;

/* loaded from: classes2.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f279616d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b1 f279617e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q3 f279618f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderMemberCardListContract$FinderMemberCardListLoader f279619g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f279620h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ IResponse f279621i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, b1 b1Var, q3 q3Var, FinderMemberCardListContract$FinderMemberCardListLoader finderMemberCardListContract$FinderMemberCardListLoader, di5.l lVar, IResponse iResponse) {
        super(0);
        this.f279616d = eVar;
        this.f279617e = b1Var;
        this.f279618f = q3Var;
        this.f279619g = finderMemberCardListContract$FinderMemberCardListLoader;
        this.f279620h = lVar;
        this.f279621i = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        e eVar = this.f279616d;
        b1 b1Var = this.f279617e;
        q3 q3Var = this.f279618f;
        eVar.convertOpToReason(b1Var, q3Var);
        this.f279619g.getDispatcher().g(q3Var);
        di5.l lVar = this.f279620h;
        if (lVar != null) {
            lVar.invoke(this.f279621i);
        }
        return f0.f319900a;
    }
}
