package uk2;

import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.view.FinderLiveShoppingCouponView;
import com.tencent.mm.plugin.finder.view.gc;
import com.tencent.mm.ui.MMActivity;
import java.util.LinkedList;
import md2.k4;
import org.json.JSONException;
import qb2.dd;
import qb2.e4;
import wq4.b60;
import yc2.u3;

/* loaded from: classes3.dex */
public final class d0 implements gc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f373636a;

    public d0(h1 h1Var) {
        this.f373636a = h1Var;
    }

    @Override // com.tencent.mm.plugin.finder.view.gc
    public void a(qd2.k0 item, FinderLiveShoppingCouponView view) throws JSONException {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(view, "view");
        h1 h1Var = this.f373636a;
        boolean zV = h1Var.v();
        dd ddVar = h1Var.f373699g;
        ViewGroup viewGroup = h1Var.f373696d;
        String str = item.f335600x;
        if (zV) {
            boolean z16 = !item.G;
            if (h1Var.w()) {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).lb(1, 4, 0);
            } else {
                r2.f373824a.a(h1Var.f373698f, z16);
            }
            qp2.c cVar = qp2.f.f338740d;
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            qp2.f fVarA = qp2.c.a(cVar, context, null, 0L, null, 14, null);
            fVarA.a();
            if (ddVar != null) {
                Context context2 = viewGroup.getContext();
                kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                MMActivity mMActivity = (MMActivity) context2;
                String str2 = str == null ? "" : str;
                int i16 = z16 ? 1 : 2;
                int i17 = item.f335598v.getInteger(26) == 1 ? 1 : 0;
                b60 b60Var = (b60) item.f335598v.getCustom(24);
                ((e4) ddVar).V(mMActivity, str2, i16, i17, b60Var != null ? b60Var.getLong(0) : 0L, new a0(fVarA, h1Var, z16, item));
                return;
            }
            return;
        }
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.hc((yc2.p0) mVarC, u3.f434624u, item, null, null, 12, null);
        int integer = item.f335598v.getInteger(21);
        if (integer == 1) {
            com.tencent.mm.plugin.finder.live.plugin.i iVar = h1Var.f373700h;
            if (iVar != null) {
                kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
                ld2.u.n(iVar, kotlinx.coroutines.internal.b0.f293133a, null, new b0(h1Var, item, null), 2, null);
                return;
            }
            return;
        }
        if (integer != 2) {
            if (integer != 3) {
                return;
            }
            h1Var.s(true, true);
            bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.p0.hc((yc2.p0) mVarC2, u3.D, item, "0", null, 8, null);
            return;
        }
        k4 k4Var = k4.f304092a;
        Context context3 = viewGroup.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        k4Var.g3(context3, true);
        if (ddVar != null) {
            Context context4 = viewGroup.getContext();
            kotlin.jvm.internal.o.e(context4, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            MMActivity mMActivity2 = (MMActivity) context4;
            LinkedList linkedList = new LinkedList();
            linkedList.add(str != null ? str : "");
            ((e4) ddVar).h0(mMActivity2, linkedList, true, new c0(h1Var, item, view));
        }
    }
}
