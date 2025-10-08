package dt;

import android.util.Base64;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.ah;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.LinkedList;
import pp2.f5;
import wq4.vi2;
import wq4.zs5;

/* loaded from: classes15.dex */
public final class a0 extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(rs.f uiParams, MvvmList<rs.b> mvvmList) {
        super(uiParams, mvvmList);
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
    }

    @Override // dt.m
    public void n(FrameLayout containerView, rs.b item, int i16, int i17) {
        xn4.q qVarA;
        kotlin.jvm.internal.o.g(containerView, "containerView");
        kotlin.jvm.internal.o.g(item, "item");
        View viewFindViewById = containerView.findViewById(R.id.tr_);
        if (viewFindViewById == null || (qVarA = item.f348870e.A()) == null) {
            return;
        }
        vi2 vi2Var = new vi2();
        vi2Var.set(0, qVarA.p());
        vi2Var.set(1, qVarA.getFinderUsername());
        vi2Var.set(2, qVarA.s());
        vi2Var.set(3, qVarA.r());
        vi2Var.set(4, qVarA.A());
        vi2Var.set(5, qVarA.getAppId());
        vi2Var.set(6, qVarA.C());
        vi2Var.set(7, qVarA.K());
        vi2Var.set(8, qVarA.getCoverUrl());
        vi2Var.set(9, qVarA.L());
        vi2Var.set(10, Integer.valueOf(qVarA.B()));
        vi2Var.set(11, Integer.valueOf(qVarA.R()));
        vi2Var.set(12, qVarA.D());
        vi2Var.set(13, qVarA.G());
        vi2Var.set(14, qVarA.U());
        vi2Var.set(15, Integer.valueOf(qVarA.y()));
        vi2Var.set(16, Long.valueOf(qVarA.x()));
        vi2Var.set(17, qVarA.o());
        vi2Var.set(18, qVarA.S());
        vi2Var.set(19, qVarA.E());
        vi2Var.set(20, qVarA.w());
        vi2Var.set(21, Float.valueOf(qVarA.u()));
        vi2Var.set(22, qVarA.Q());
        vi2Var.set(23, Float.valueOf(qVarA.P()));
        vi2Var.set(24, qVarA.t());
        vi2Var.set(25, qVarA.O());
        vi2Var.set(26, qVarA.X());
        vi2Var.set(27, Boolean.valueOf(qVarA.Z()));
        vi2Var.set(28, qVarA.z());
        vi2Var.set(29, qVarA.m());
        vi2Var.set(30, qVarA.M());
        String strW = qVarA.W();
        if (strW == null) {
            strW = "";
        }
        byte[] bArrDecode = Base64.decode(strW, 2);
        zs5 zs5Var = new zs5();
        if (bArrDecode != null) {
            try {
                zs5Var.parseFrom(bArrDecode);
            } catch (Exception e16) {
                m2.e("MicroMsg.FinderShareParser", "parse error! %s", e16.getMessage());
            }
        }
        LinkedList list = vi2Var.getList(31);
        if (list != null) {
            list.add(zs5Var);
        }
        vi2Var.set(32, qVarA.H());
        vi2Var.set(33, qVarA.J());
        vi2Var.set(34, qVarA.Y());
        vi2Var.set(35, qVarA.k());
        ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
        ah.f123806a.b(viewFindViewById, vi2Var);
        View viewFindViewById2 = viewFindViewById.findViewById(R.id.tsy);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setBackgroundResource(R.drawable.f38815d34);
        }
        viewFindViewById.setOnClickListener(new y(this, item));
    }

    @Override // dt.m
    public void o(View view, rs.b item) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        kotlinx.coroutines.l.d(us4.m.a(view), null, null, new z(view, item, null), 3, null);
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        View viewInflate = View.inflate(containerView.getContext(), R.layout.cn6, null);
        viewInflate.setId(R.id.tr_);
        containerView.addView(viewInflate, -2, -2);
    }
}
