package uk2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.r4;
import nt0.kc;
import wk2.s5;
import wk2.t5;
import wk2.u5;
import wq4.ao1;
import wq4.hn2;
import wq4.xx0;
import x52.nl;
import zd2.c6;

/* loaded from: classes3.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ao1 f373653d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f373654e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(ao1 ao1Var, h1 h1Var) {
        super(0);
        this.f373653d = ao1Var;
        this.f373654e = h1Var;
    }

    @Override // di5.a
    public Object invoke() {
        long j16;
        kotlinx.coroutines.q2 q2VarD;
        hn2 hn2Var = (hn2) this.f373653d.getCustom(23);
        boolean z16 = false;
        h1 h1Var = this.f373654e;
        if (hn2Var != null) {
            u5 u5VarK = h1Var.k();
            String str = "finder_live_order_unpaid_tips_prefix_" + hn2Var.getString(3);
            r4 r4VarH = r4.H("finder_live_order_unpaid_tips_mmkv");
            long j17 = r4VarH.getLong(str, -1L);
            long jC = kc.c();
            String str2 = u5VarK.f393099h;
            com.tencent.mm.sdk.platformtools.m2.j(str2, "try show bubble, last shown time = " + j17, null);
            if (j17 < 0) {
                tb2.e eVar = u5VarK.f393097f;
                if (((c6) eVar.a(c6.class)).f443657q1) {
                    ((c6) eVar.a(c6.class)).M3(false);
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "try show bubble, but ignored", null);
                } else {
                    kotlinx.coroutines.q2 q2Var = u5VarK.I;
                    if (q2Var != null) {
                        kotlinx.coroutines.o2.a(q2Var, null, 1, null);
                    }
                    zk2.m mVar = u5VarK.G;
                    if (mVar != null) {
                        mVar.dismiss();
                    }
                    kotlinx.coroutines.x0 x0Var = u5VarK.f393098g;
                    if (x0Var != null) {
                        j16 = jC;
                        q2VarD = kotlinx.coroutines.l.d(x0Var, null, null, new s5(r4VarH, str, jC, u5VarK, hn2Var, null), 3, null);
                    } else {
                        j16 = jC;
                        q2VarD = null;
                    }
                    u5VarK.I = q2VarD;
                }
            } else {
                j16 = jC;
            }
            kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new t5(r4VarH, j16, null), 2, null);
        }
        u5 u5VarK2 = h1Var.k();
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FLASH_SALE_TIPS_SHOWN_BOOLEAN_SYNC;
        boolean zO = r2VarD.o(y2Var, false);
        boolean z17 = ((Number) ((o32.g) ((oh5.n) nl.f420552s5).getValue()).p()).intValue() == 1;
        xx0 xx0Var = ((c6) u5VarK2.f393097f.a(c6.class)).X;
        if (xx0Var != null && xx0Var.getInteger(0) == 1) {
            z16 = true;
        }
        if ((z16 && !zO) || z17) {
            zk2.m mVar2 = u5VarK2.H;
            if (mVar2 != null) {
                mVar2.dismiss();
            }
            ViewGroup viewGroup = u5VarK2.f393096e;
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            zk2.m mVar3 = new zk2.m(context);
            TextView textView = new TextView(viewGroup.getContext());
            textView.setTextColor(viewGroup.getContext().getColor(R.color.f35393an));
            textView.setText(viewGroup.getContext().getString(R.string.lr9));
            textView.setTextSize(1, 14.0f);
            ViewGroup viewGroup2 = mVar3.f445647f;
            viewGroup2.removeAllViews();
            viewGroup2.addView(textView);
            u5VarK2.H = mVar3;
            View view = u5VarK2.f393095d.D;
            if (view != null) {
                mVar3.a(view);
                rg0.j1.u().d().x(y2Var, Boolean.TRUE);
            }
        }
        return oh5.f0.f319900a;
    }
}
