package dt;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingFinderLiveMvvmView;
import vr.s1;

/* loaded from: classes7.dex */
public final class v extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(rs.f uiParams, MvvmList<rs.b> mvvmList) {
        super(uiParams, mvvmList);
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
    }

    @Override // dt.m
    public void n(FrameLayout containerView, rs.b item, int i16, int i17) {
        String xml;
        kotlin.jvm.internal.o.g(containerView, "containerView");
        kotlin.jvm.internal.o.g(item, "item");
        MvvmView mvvmView = (MvvmView) containerView.findViewById(R.id.tr_);
        if (mvvmView == null) {
            return;
        }
        ju0.j jVar = new ju0.j();
        dn4.m mVar = new dn4.m();
        xn4.p pVarY = item.f348870e.y();
        if (pVarY == null || (xml = pVarY.toXml()) == null) {
            xml = "";
        }
        mVar.fromXml(xml);
        jVar.f284224d = mVar;
        mvvmView.setViewModel(jVar);
    }

    @Override // dt.m
    public void o(View view, rs.b item) {
        String xml;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        dn4.m mVar = new dn4.m();
        xn4.p pVarY = item.f348870e.y();
        if (pVarY == null || (xml = pVarY.toXml()) == null) {
            xml = "";
        }
        mVar.fromXml(xml);
        int i16 = s1.f385572d1;
        bv4.m mVarC = bv4.n0.c(s1.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pz4.l.f331996a.e(view, mVar, "");
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        ((yw0.t) ((yw0.r) bv4.n0.c(yw0.r.class))).aa();
        Context context = containerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ChattingFinderLiveMvvmView chattingFinderLiveMvvmView = new ChattingFinderLiveMvvmView(context, null, 0, 6, null);
        chattingFinderLiveMvvmView.setId(R.id.tr_);
        containerView.addView(chattingFinderLiveMvvmView, -2, -2);
    }
}
