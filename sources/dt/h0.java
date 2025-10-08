package dt;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OpenNoteFromSessionEvent;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingNoteMvvmView;
import dl.un;

/* loaded from: classes7.dex */
public final class h0 extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(rs.f uiParams, MvvmList<rs.b> mvvmList) {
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
        ju0.o oVar = new ju0.o();
        xn4.h0 h0VarL = item.f348870e.L();
        oVar.f284242g = h0VarL != null ? h0VarL.k() : null;
        rs.f fVar = this.f215885e;
        oVar.f284239d = fVar.p();
        String strT = fVar.t();
        kotlin.jvm.internal.o.g(strT, "<set-?>");
        oVar.f284240e = strT;
        oVar.f284241f = R.drawable.f38815d34;
        oVar.f284244i = new g0(this, item);
        mvvmView.setViewModel(oVar);
    }

    @Override // dt.m
    public void o(View view, rs.b item) {
        String xml;
        xn4.w wVarK;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        rs.f fVar = this.f215885e;
        if (fVar.p() == 0 || wk5.n0.K(fVar.t())) {
            m2.e("MicroMsg.RecordDetailNoteItemConvert", "empty msgId", null);
            return;
        }
        OpenNoteFromSessionEvent openNoteFromSessionEvent = new OpenNoteFromSessionEvent();
        openNoteFromSessionEvent.f51947g.f214266c = view.getContext();
        openNoteFromSessionEvent.f51947g.f214264a = fVar.p();
        openNoteFromSessionEvent.f51947g.f214269f = fVar.t();
        un unVar = openNoteFromSessionEvent.f51947g;
        unVar.f214267d = false;
        xn4.h0 h0VarL = item.f348870e.L();
        if (h0VarL == null || (wVarK = h0VarL.k()) == null || (xml = wVarK.toXml()) == null) {
            xml = "";
        }
        unVar.f214265b = xml;
        openNoteFromSessionEvent.f51947g.f214270g = 10;
        openNoteFromSessionEvent.e();
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        ((yw0.t) ((yw0.r) bv4.n0.c(yw0.r.class))).aa();
        Context context = containerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ChattingNoteMvvmView chattingNoteMvvmView = new ChattingNoteMvvmView(context, null, 0, 6, null);
        chattingNoteMvvmView.setId(R.id.tr_);
        containerView.addView(chattingNoteMvvmView, -2, -2);
    }
}
