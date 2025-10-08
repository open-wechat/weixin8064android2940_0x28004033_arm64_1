package dt;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingFinderNameCardMvvmView;
import dz0.w6;
import pp2.f5;

/* loaded from: classes7.dex */
public final class x extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(rs.f uiParams, MvvmList<rs.b> mvvmList) {
        super(uiParams, mvvmList);
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
    }

    @Override // dt.m
    public void n(FrameLayout containerView, rs.b item, int i16, int i17) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        kotlin.jvm.internal.o.g(item, "item");
        MvvmView mvvmView = (MvvmView) containerView.findViewById(R.id.tr_);
        if (mvvmView == null) {
            return;
        }
        ju0.k kVar = new ju0.k();
        kVar.f284226d = q(item);
        kVar.f284227e = R.drawable.f38815d34;
        kVar.f284228f = new w(this, item);
        mvvmView.setViewModel(kVar);
    }

    @Override // dt.m
    public void o(View view, rs.b item) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        dn4.d dVarQ = q(item);
        Intent intent = new Intent();
        rs.f fVar = this.f215885e;
        if (d3.E4(fVar.t())) {
            intent.putExtra("key_finder_teen_mode_scene", 2);
            intent.putExtra("report_scene", 2);
        } else {
            intent.putExtra("key_finder_teen_mode_scene", 1);
            intent.putExtra("report_scene", 1);
        }
        ((w6) ((f5) bv4.n0.c(f5.class))).Rb(d3.E4(fVar.t()) ? 3 : 2, 3, 32, intent);
        intent.putExtra("key_enter_profile_type", 4);
        intent.putExtra("key_entrance_type", 0);
        intent.putExtra("key_ec_source", dVarQ.p());
        intent.putExtra("finder_username", dVarQ.getUsername());
        intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", true);
        intent.putExtra("key_finder_teen_mode_check", true);
        intent.putExtra("key_finder_teen_mode_user_name", dVarQ.getNickname());
        intent.putExtra("key_finder_teen_mode_user_id", dVarQ.getUsername());
        ((f5) bv4.n0.c(f5.class)).getClass();
        b32.a1 a1Var = b32.a1.f11528a;
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        a1Var.t(context, intent);
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        ((yw0.t) ((yw0.r) bv4.n0.c(yw0.r.class))).aa();
        Context context = containerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ChattingFinderNameCardMvvmView chattingFinderNameCardMvvmView = new ChattingFinderNameCardMvvmView(context, null, 0, 6, null);
        chattingFinderNameCardMvvmView.setId(R.id.tr_);
        containerView.addView(chattingFinderNameCardMvvmView, -2, -2);
    }

    public final dn4.d q(rs.b bVar) {
        dn4.d dVar = new dn4.d();
        xn4.r rVarB = bVar.f348870e.B();
        if (rVarB != null) {
            dVar.y(rVarB.getUsername());
            dVar.x(rVarB.getNickname());
            dVar.u(rVarB.o());
            dVar.t(rVarB.m());
            dVar.s(rVarB.k());
            dVar.w(rVarB.p());
        }
        return dVar;
    }
}
