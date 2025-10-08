package dt;

import android.content.Context;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingAppBrandMvvmView;

/* loaded from: classes7.dex */
public final class d extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(rs.f uiParams, MvvmList<rs.b> mvvmList) {
        super(uiParams, mvvmList);
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
    }

    @Override // dt.m
    public void n(FrameLayout containerView, rs.b item, int i16, int i17) {
        zm4.d dVar;
        kotlin.jvm.internal.o.g(containerView, "containerView");
        kotlin.jvm.internal.o.g(item, "item");
        MvvmView mvvmView = (MvvmView) containerView.findViewById(R.id.tr_);
        if (mvvmView == null) {
            return;
        }
        ju0.b bVar = new ju0.b();
        bVar.f284153r = 1096;
        xn4.h hVar = item.f348870e;
        xn4.e eVarK = hVar.k();
        if (eVarK != null) {
            dVar = new zm4.d();
            dVar.B(eVarK.getAppId());
            dVar.O(eVarK.getUsername());
            dVar.M(2);
            dVar.P(eVarK.r());
            dVar.Q(eVarK.getIconUrl());
            dVar.K(eVarK.getSubType());
            dVar.J(eVarK.p());
            dVar.D(eVarK.k());
            dVar.G(eVarK.m());
            zm4.e eVar = new zm4.e();
            eVar.m(eVarK.o());
            dVar.H(eVar);
        } else {
            dVar = null;
        }
        bVar.f284145g = dVar;
        bVar.f284147i = new c(item, this);
        bVar.f284148m = R.drawable.d34;
        bVar.f284142d = hVar.getString(hVar.f329097d + 0);
        rs.f fVar = this.f215885e;
        bVar.f284143e = ct.a.d(item, fVar.t(), fVar.p(), fVar.s());
        xn4.e eVarK2 = hVar.k();
        bVar.f284144f = eVarK2 != null ? eVarK2.getUsername() : null;
        bVar.f284150o = vt0.d.a(fVar.t());
        bVar.f284151p = fVar.r();
        bVar.f284152q = fVar.t();
        mvvmView.setViewModel(bVar);
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        ((yw0.t) ((yw0.r) bv4.n0.c(yw0.r.class))).aa();
        Context context = containerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ChattingAppBrandMvvmView chattingAppBrandMvvmView = new ChattingAppBrandMvvmView(context, null, 0, 6, null);
        chattingAppBrandMvvmView.setId(R.id.tr_);
        containerView.addView(chattingAppBrandMvvmView, -2, -2);
    }
}
