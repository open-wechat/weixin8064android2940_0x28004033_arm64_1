package sb2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import oe2.p3;
import oe2.r4;
import pp2.f5;
import qb2.fd;
import qb2.x6;
import wq4.jo1;
import wq4.lc1;
import wq4.rc1;
import wq4.th1;
import wq4.xa1;

/* loaded from: classes3.dex */
public abstract class t0 extends r62.h {

    /* renamed from: i, reason: collision with root package name */
    public final String f354591i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f354592j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f354593k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(r62.a liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f354591i = "CommentItemGiftWall";
        this.f354592j = oh5.h.a(p0.f354557d);
        this.f354593k = oh5.h.a(q0.f354563d);
    }

    @Override // r62.h
    public void c(Context context, od2.b2 holder, fd msg, int i16) throws Exception {
        String string;
        String string2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        super.c(context, holder, msg, i16);
        Object objB = msg.B();
        String str = "";
        if (objB instanceof lc1) {
            StringBuilder sb6 = new StringBuilder();
            lc1 lc1Var = (lc1) objB;
            jo1 jo1Var = (jo1) lc1Var.getCustom(0);
            if (jo1Var != null && (string2 = jo1Var.getString(0)) != null) {
                str = string2;
            }
            sb6.append(str);
            sb6.append('_');
            sb6.append(lc1Var.getString(1));
            String string3 = sb6.toString();
            holder.itemView.setTag(string3);
            Context context2 = holder.itemView.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            q((jo1) lc1Var.getCustom(0), r(context2, lc1Var.getString(1), msg, holder), holder, string3);
        } else if (objB instanceof rc1) {
            StringBuilder sb7 = new StringBuilder();
            rc1 rc1Var = (rc1) objB;
            jo1 jo1Var2 = (jo1) rc1Var.getCustom(0);
            if (jo1Var2 != null && (string = jo1Var2.getString(0)) != null) {
                str = string;
            }
            sb7.append(str);
            sb7.append('_');
            sb7.append(rc1Var.getString(1));
            String string4 = sb7.toString();
            holder.itemView.setTag(string4);
            Context context3 = holder.itemView.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            q((jo1) rc1Var.getCustom(0), r(context3, rc1Var.getString(1), msg, holder), holder, string4);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(this.f354591i, "invalid type", null);
        }
        ViewParent parent = holder.f318002e.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.widget.RelativeLayout");
        RelativeLayout relativeLayout = (RelativeLayout) parent;
        relativeLayout.setPadding(0, relativeLayout.getPaddingTop(), relativeLayout.getPaddingRight(), relativeLayout.getPaddingBottom());
        holder.f318003f.setBackground(context.getResources().getDrawable(R.drawable.a1k));
    }

    @Override // r62.h
    public fd d(xa1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new x6(msg);
    }

    public final String p() {
        return (String) ((oh5.n) this.f354593k).getValue();
    }

    public final void q(jo1 jo1Var, com.tencent.mm.pluginsdk.ui.span.d0 d0Var, od2.b2 b2Var, String str) throws Exception {
        String string;
        if (jo1Var == null || (string = jo1Var.getString(2)) == null) {
            string = "";
        }
        Context context = b2Var.itemView.getContext();
        b2Var.f318002e.b(d0Var);
        gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new oe2.w(string, null, 2, null));
        s0 s0Var = new s0(b2Var, str, this, context, d0Var);
        cVarA.getClass();
        cVarA.f247285d = s0Var;
        cVarA.f();
    }

    public final com.tencent.mm.pluginsdk.ui.span.d0 r(Context context, String str, fd fdVar, od2.b2 b2Var) throws Resources.NotFoundException {
        th1 th1VarP = fdVar.p();
        LinkedList list = th1VarP != null ? th1VarP.getList(11) : null;
        ud2.c1 c1Var = ud2.c1.f372194a;
        List listQ = ud2.c1.q(c1Var, list, new int[]{2, 4, 6}, null, null, 4, b2Var.f318002e, null, 0, 0, null, null, 1996, null);
        String str2 = p() + c1Var.n(listQ);
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str2 + str + ' '));
        ud2.u uVar = ud2.v.f372356f;
        String strP = p();
        kotlin.jvm.internal.o.f(strP, "<get-giftStr>(...)");
        Drawable drawableA = ud2.u.a(uVar, strP, 0.0f, 0.0f, 6, null);
        String strP2 = p();
        kotlin.jvm.internal.o.f(strP2, "<get-giftStr>(...)");
        float f16 = ud2.w.f372362k;
        d0Var.b(new ud2.v(drawableA, new ud2.w(strP2, f16, f16, a3.f181960a.getResources().getColor(R.color.BW_100_Alpha_0_3), ud2.w.f372360i, a3.f181960a.getResources().getColor(R.color.f36366ab0), ud2.w.f372361j, 0.0f, 128, null)), 0, p().length() + 0, 33);
        int length = p().length();
        Iterator it = listQ.iterator();
        while (it.hasNext()) {
            int i16 = length + 1;
            d0Var.b((ImageSpan) it.next(), length, i16, 33);
            length = i16;
        }
        return d0Var;
    }
}
