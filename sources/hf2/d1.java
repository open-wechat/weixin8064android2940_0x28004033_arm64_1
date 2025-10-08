package hf2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.bl;
import com.tencent.mm.plugin.finder.feed.model.FinderMemberFeedLoader;
import com.tencent.mm.plugin.finder.member.area.uic.FinderMemberVideoTabContentUIC;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberVideoTabContentUIC f261116d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(FinderMemberVideoTabContentUIC finderMemberVideoTabContentUIC) {
        super(0);
        this.f261116d = finderMemberVideoTabContentUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderMemberVideoTabContentUIC finderMemberVideoTabContentUIC = this.f261116d;
        AppCompatActivity activity = finderMemberVideoTabContentUIC.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        return new bl((MMActivity) activity, 2, 204, (FinderMemberFeedLoader) ((oh5.n) finderMemberVideoTabContentUIC.f114201p).getValue(), kotlin.jvm.internal.o.b(np2.c.e(finderMemberVideoTabContentUIC.getContext()), finderMemberVideoTabContentUIC.f114192d), finderMemberVideoTabContentUIC.f114194f);
    }
}
