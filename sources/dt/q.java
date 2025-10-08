package dt;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.z5;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingEmojiMvvmView;
import nt0.kc;
import vr.s1;

/* loaded from: classes7.dex */
public final class q extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(rs.f uiParams, MvvmList<rs.b> mvvmList) {
        super(uiParams, mvvmList);
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
    }

    @Override // dt.m
    public void n(FrameLayout containerView, rs.b item, int i16, int i17) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(containerView, "containerView");
        kotlin.jvm.internal.o.g(item, "item");
        MvvmView mvvmView = (MvvmView) containerView.findViewById(R.id.tr_);
        if (mvvmView == null) {
            return;
        }
        ju0.f fVar = new ju0.f();
        xn4.h hVar = item.f348870e;
        xn4.j jVarU = hVar.u();
        if (jVarU != null) {
            ((com.tencent.mm.feature.emoji.q0) ((z5) bv4.n0.c(z5.class))).sa(jVarU);
            fVar.y(jVarU.getMd5());
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            return;
        }
        fVar.u(kc.c());
        fVar.s(hVar.getAppId());
        mvvmView.setViewModel(fVar);
    }

    @Override // dt.m
    public void o(View view, rs.b item) {
        String md52;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        int i16 = s1.f385572d1;
        bv4.m mVarC = bv4.n0.c(s1.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = view.getContext();
        xn4.h hVar = item.f348870e;
        xn4.j jVarU = hVar.u();
        if (jVarU == null || (md52 = jVarU.getMd5()) == null) {
            md52 = "";
        }
        pz4.l.f331996a.f(context, md52, hVar.getAppId(), "");
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        ((yw0.t) ((yw0.r) bv4.n0.c(yw0.r.class))).aa();
        Context context = containerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ChattingEmojiMvvmView chattingEmojiMvvmView = new ChattingEmojiMvvmView(context, null, 0, 6, null);
        chattingEmojiMvvmView.setId(R.id.tr_);
        containerView.addView(chattingEmojiMvvmView, -2, -2);
    }
}
