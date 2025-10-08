package dt;

import android.content.Context;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.plugin.mvvmlist.MvvmList;

/* loaded from: classes7.dex */
public final class i1 extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(rs.f uiParams, MvvmList<rs.b> mvvmList) {
        super(uiParams, mvvmList);
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
    }

    @Override // dt.m
    public void n(FrameLayout containerView, rs.b item, int i16, int i17) {
        String string;
        String string2;
        kotlin.jvm.internal.o.g(containerView, "containerView");
        kotlin.jvm.internal.o.g(item, "item");
        MvvmView mvvmView = (MvvmView) containerView.findViewById(R.id.tr_);
        if (mvvmView == null) {
            return;
        }
        ju0.q qVar = new ju0.q();
        xn4.h hVar = item.f348870e;
        xn4.g0 g0VarH0 = hVar.h0();
        if (g0VarH0 == null || (string = g0VarH0.getTitle()) == null) {
            string = hVar.getString(hVar.f329097d + 0);
        }
        qVar.f284253d = string;
        xn4.g0 g0VarH02 = hVar.h0();
        if (g0VarH02 == null || (string2 = g0VarH02.k()) == null) {
            string2 = hVar.getString(hVar.f329097d + 1);
        }
        qVar.f284254e = string2;
        qVar.f284255f = R.drawable.f38815d34;
        qVar.f284257h = new f1(item, this);
        qVar.f284256g = new g1(item, containerView);
        qVar.f284258i = new h1(this, mvvmView, item);
        mvvmView.setViewModel(qVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    @Override // dt.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(android.view.View r17, rs.b r18) {
        /*
            Method dump skipped, instructions count: 629
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dt.i1.o(android.view.View, rs.b):void");
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        zw0.n nVarAa = ((yw0.t) ((yw0.r) bv4.n0.c(yw0.r.class))).aa();
        Context context = containerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        MvvmView mvvmViewB = ((xz4.a) nVarAa).b(context);
        mvvmViewB.setId(R.id.tr_);
        containerView.addView(mvvmViewB, -2, -2);
    }
}
