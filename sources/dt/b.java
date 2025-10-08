package dt;

import android.content.Context;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingAppBrandFakeNativeMvvmView;

/* loaded from: classes7.dex */
public final class b extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(rs.f uiParams, MvvmList<rs.b> mvvmList) {
        super(uiParams, mvvmList);
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
    }

    @Override // dt.m
    public void n(FrameLayout containerView, rs.b item, int i16, int i17) {
        String strU;
        String string;
        zm4.d dVar;
        zm4.d dVar2;
        zm4.a aVarO;
        kotlin.jvm.internal.o.g(containerView, "containerView");
        kotlin.jvm.internal.o.g(item, "item");
        MvvmView mvvmView = (MvvmView) containerView.findViewById(R.id.tr_);
        if (mvvmView == null || (strU = item.f348870e.U()) == null) {
            return;
        }
        qn4.c cVar = new qn4.c();
        cVar.fromXml(strU);
        ju0.a aVar = new ju0.a();
        bn4.b bVarM = cVar.m();
        aVar.f284133f = bVarM != null ? (zm4.d) bVarM.getCustom(bVarM.f17155e + 38) : null;
        aVar.f284136i = new a(item, this);
        bn4.b bVarM2 = cVar.m();
        aVar.f284135h = bVarM2 != null ? bVarM2.getString(bVarM2.f437858d + 3) : null;
        aVar.f284137m = R.drawable.d34;
        bn4.b bVarM3 = cVar.m();
        aVar.f284131d = bVarM3 != null ? bVarM3.getString(bVarM3.f437858d + 2) : null;
        bn4.b bVarM4 = cVar.m();
        if (bVarM4 == null || (dVar2 = (zm4.d) bVarM4.getCustom(bVarM4.f17155e + 38)) == null || (aVarO = dVar2.o()) == null || (string = aVarO.getSourceName()) == null) {
            bn4.b bVarM5 = cVar.m();
            string = bVarM5 != null ? bVarM5.getString(bVarM5.f17155e + 12) : null;
        }
        aVar.f284132e = string;
        rs.f fVar = this.f215885e;
        aVar.f284138n = vt0.d.a(fVar.t());
        aVar.f284139o = fVar.r();
        aVar.f284140p = fVar.t();
        bn4.b bVarM6 = cVar.m();
        aVar.f284141q = (bVarM6 == null || (dVar = (zm4.d) bVarM6.getCustom(bVarM6.f17155e + 38)) == null) ? null : dVar.o();
        bn4.b bVarM7 = cVar.m();
        aVar.f284134g = bVarM7 != null ? (bn4.a) bVarM7.getCustom(bVarM7.f17155e + 8) : null;
        mvvmView.setViewModel(aVar);
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        ((yw0.t) ((yw0.r) bv4.n0.c(yw0.r.class))).aa();
        Context context = containerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ChattingAppBrandFakeNativeMvvmView chattingAppBrandFakeNativeMvvmView = new ChattingAppBrandFakeNativeMvvmView(context, null, 0, 6, null);
        chattingAppBrandFakeNativeMvvmView.setId(R.id.tr_);
        containerView.addView(chattingAppBrandFakeNativeMvvmView, -2, -2);
    }
}
