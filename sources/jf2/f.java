package jf2;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.member.mine.FinderMemberCardListContract$FinderMemberCardListLoader;
import oh5.f0;

/* loaded from: classes2.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberCardListContract$FinderMemberCardListLoader f279623d;

    /* renamed from: e */
    public final /* synthetic */ IResponse f279624e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(FinderMemberCardListContract$FinderMemberCardListLoader finderMemberCardListContract$FinderMemberCardListLoader, IResponse iResponse) {
        super(0);
        this.f279623d = finderMemberCardListContract$FinderMemberCardListLoader;
        this.f279624e = iResponse;
    }

    @Override // di5.a
    public Object invoke() {
        di5.l lVar = this.f279623d.f114233d;
        if (lVar != null) {
            lVar.invoke(this.f279624e);
        }
        return f0.f319900a;
    }
}
