package hf2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.model.FinderMemberFeedLoader;
import com.tencent.mm.plugin.finder.member.area.uic.FinderMemberVideoTabContentUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;

/* loaded from: classes2.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberVideoTabContentUIC f261110d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(FinderMemberVideoTabContentUIC finderMemberVideoTabContentUIC) {
        super(0);
        this.f261110d = finderMemberVideoTabContentUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderMemberVideoTabContentUIC finderMemberVideoTabContentUIC = this.f261110d;
        AppCompatActivity activity = finderMemberVideoTabContentUIC.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        return new FinderMemberFeedLoader(((jz) d05.z.f207384a.a(activity).a(jz.class)).J3(), finderMemberVideoTabContentUIC.f114192d, finderMemberVideoTabContentUIC.f114193e, null, finderMemberVideoTabContentUIC.f114194f);
    }
}
