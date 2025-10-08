package dt;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingLocationMvvmView;
import pp2.l8;

/* loaded from: classes7.dex */
public final class e0 extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(rs.f uiParams, MvvmList<rs.b> mvvmList) {
        super(uiParams, mvvmList);
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
    }

    @Override // dt.m
    public void n(FrameLayout containerView, rs.b item, int i16, int i17) {
        tn4.a aVar;
        kotlin.jvm.internal.o.g(containerView, "containerView");
        kotlin.jvm.internal.o.g(item, "item");
        MvvmView mvvmView = (MvvmView) containerView.findViewById(R.id.tr_);
        if (mvvmView == null) {
            return;
        }
        ju0.m mVar = new ju0.m();
        xn4.y yVarH = item.f348870e.H();
        if (yVarH != null) {
            aVar = new tn4.a();
            aVar.H(yVarH.m());
            aVar.J(yVarH.o());
            aVar.G(yVarH.r());
            aVar.B(yVarH.k());
            aVar.E(yVarH.getPoiName());
            aVar.D(yVarH.p());
            aVar.C("0");
        } else {
            aVar = null;
        }
        mVar.f284235d = aVar;
        mVar.f284236e = R.drawable.d34;
        mvvmView.setViewModel(mVar);
    }

    @Override // dt.m
    public void o(View view, rs.b item) {
        tn4.a aVar;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        xn4.y yVarH = item.f348870e.H();
        if (yVarH != null) {
            aVar = new tn4.a();
            aVar.H(yVarH.m());
            aVar.J(yVarH.o());
            aVar.G(yVarH.r());
            aVar.B(yVarH.k());
            aVar.E(yVarH.getPoiName());
            aVar.D(yVarH.p());
            aVar.C("0");
        } else {
            aVar = null;
        }
        if (aVar == null) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("map_view_type", 1);
        intent.putExtra("kwebmap_slat", aVar.y());
        intent.putExtra("kwebmap_lng", aVar.z());
        intent.putExtra("kPoiName", aVar.w());
        intent.putExtra("Kwebmap_locaion", aVar.o());
        intent.putExtra("kShowshare", false);
        intent.putExtra("key_from_type", l8.f329504h);
        oq4.l.j(context, oa.b.LOCATION, ".ui.RedirectUI", intent, null);
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        ((yw0.t) ((yw0.r) bv4.n0.c(yw0.r.class))).aa();
        Context context = containerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ChattingLocationMvvmView chattingLocationMvvmView = new ChattingLocationMvvmView(context, null, 0, 6, null);
        chattingLocationMvvmView.setId(R.id.tr_);
        containerView.addView(chattingLocationMvvmView, -2, -2);
    }
}
