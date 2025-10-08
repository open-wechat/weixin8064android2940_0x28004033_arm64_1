package sb2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import oe2.p3;
import oe2.r4;
import pp2.f5;
import qb2.fd;
import qb2.w6;
import wq4.th1;
import wq4.xa1;
import wq4.zb1;

/* loaded from: classes3.dex */
public final class o0 extends r62.h {

    /* renamed from: i, reason: collision with root package name */
    public final String f354546i;

    /* renamed from: j, reason: collision with root package name */
    public final oh5.g f354547j;

    /* renamed from: k, reason: collision with root package name */
    public final oh5.g f354548k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(r62.a liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f354546i = "CommentItemGiftFunding";
        this.f354547j = oh5.h.a(k0.f354507d);
        this.f354548k = oh5.h.a(l0.f354513d);
    }

    @Override // r62.h
    public void c(Context context, od2.b2 holder, fd msg, int i16) throws Exception {
        String str;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        super.c(context, holder, msg, i16);
        Object objB = msg.B();
        boolean z16 = objB instanceof zb1;
        MMNeat7extView mMNeat7extView = holder.f318002e;
        if (z16) {
            View view = holder.itemView;
            StringBuilder sb6 = new StringBuilder();
            zb1 zb1Var = (zb1) objB;
            sb6.append(zb1Var.getString(0));
            sb6.append('_');
            sb6.append(zb1Var.getString(1));
            sb6.append('_');
            sb6.append(zb1Var.getInteger(2));
            view.setTag(sb6.toString());
            Context context2 = holder.itemView.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            String string = zb1Var.getString(1);
            int integer = zb1Var.getInteger(2);
            th1 th1VarP = msg.p();
            LinkedList list = th1VarP != null ? th1VarP.getList(11) : null;
            ud2.c1 c1Var = ud2.c1.f372194a;
            List listQ = ud2.c1.q(c1Var, list, new int[]{2, 4, 6}, null, null, 4, holder.f318002e, null, 0, 0, null, null, 1996, null);
            String str2 = p() + c1Var.n(listQ);
            if (integer == 1) {
                str = str2 + string + ' ';
            } else {
                str = str2 + ' ' + string;
            }
            oh5.l lVar = integer == 1 ? new oh5.l(Integer.valueOf(str.length() - 1), Integer.valueOf(str.length())) : new oh5.l(Integer.valueOf(str2.length()), Integer.valueOf(str2.length() + 1));
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(com.tencent.mm.pluginsdk.ui.span.a0.i(context2, str));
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
                int i17 = length + 1;
                d0Var.b((ImageSpan) it.next(), length, i17, 33);
                length = i17;
            }
            String string2 = zb1Var.getString(0);
            if (string2 == null) {
                string2 = "";
            }
            z52.h hVar = (z52.h) w6.f335066d.get(string2);
            String str3 = hVar != null ? hVar.field_thumbnailFileUrl : null;
            String str4 = str3 != null ? str3 : "";
            Context context3 = holder.itemView.getContext();
            mMNeat7extView.b(d0Var);
            gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new oe2.w(str4, null, 2, null));
            cVarA.f247285d = new n0(zb1Var, holder, this, context3, lVar, d0Var);
            cVarA.f();
            holder.f318003f.setBackground(context3.getResources().getDrawable(R.drawable.a1k));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(this.f354546i, "invalid type", null);
        }
        ViewParent parent = mMNeat7extView.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.widget.RelativeLayout");
        RelativeLayout relativeLayout = (RelativeLayout) parent;
        relativeLayout.setPadding(0, relativeLayout.getPaddingTop(), relativeLayout.getPaddingRight(), relativeLayout.getPaddingBottom());
    }

    @Override // r62.h
    public fd d(xa1 msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        return new t2(msg);
    }

    @Override // r62.h
    public int m() {
        return 20098;
    }

    public final String p() {
        return (String) ((oh5.n) this.f354548k).getValue();
    }
}
