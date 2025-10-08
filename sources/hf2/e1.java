package hf2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.cl;
import com.tencent.mm.plugin.finder.member.area.uic.FinderMemberVideoTabContentUIC;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;

/* loaded from: classes2.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMemberVideoTabContentUIC f261119d;

    /* renamed from: e */
    public final /* synthetic */ Fragment f261120e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(FinderMemberVideoTabContentUIC finderMemberVideoTabContentUIC, Fragment fragment) {
        super(0);
        this.f261119d = finderMemberVideoTabContentUIC;
        this.f261120e = fragment;
    }

    @Override // di5.a
    public Object invoke() {
        cl clVar;
        RefreshLoadMoreLayout refreshLoadMoreLayout;
        FinderMemberVideoTabContentUIC finderMemberVideoTabContentUIC = this.f261119d;
        AppCompatActivity activity = finderMemberVideoTabContentUIC.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        cl clVar2 = new cl((MMActivity) activity, 2, 204, false, finderMemberVideoTabContentUIC.f114192d, finderMemberVideoTabContentUIC.f114193e, finderMemberVideoTabContentUIC.f114195g, finderMemberVideoTabContentUIC.f114194f, finderMemberVideoTabContentUIC.f114196h, 0, 0, finderMemberVideoTabContentUIC.f114197i, 8, null);
        Fragment fragment = this.f261120e;
        View view = fragment.getView();
        if (view == null || (refreshLoadMoreLayout = (RefreshLoadMoreLayout) view.findViewById(R.id.m6e)) == null) {
            clVar = clVar2;
        } else {
            clVar = clVar2;
            clVar.f101166n = refreshLoadMoreLayout;
            refreshLoadMoreLayout.setSuperNestedScroll(true);
        }
        View view2 = fragment.getView();
        clVar.D = view2 != null ? view2.findViewById(R.id.dg3) : null;
        return clVar;
    }
}
