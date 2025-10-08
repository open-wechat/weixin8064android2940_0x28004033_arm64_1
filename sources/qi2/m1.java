package qi2;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import pp2.f5;
import pp2.la;

/* loaded from: classes2.dex */
public class m1 extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.di7;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        m item = (m) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        ImageView imageView = (ImageView) holder.n(R.id.qey);
        boolean z17 = item.c().length() == 0;
        p1 p1Var = p1.f319052a;
        if (z17) {
            imageView.setImageResource(R.color.BW_0_Alpha_0_1);
        } else {
            fj0.d dVarE = p1Var.e();
            z3 z3Var = new z3(item.c(), f40.f119622f);
            kotlin.jvm.internal.o.d(imageView);
            dVarE.c(z3Var, imageView, p1Var.h(o1.f319035q));
        }
        TextView textView = (TextView) holder.n(R.id.f41021qf1);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String strK = item.k();
        ((w90.e) xVar).getClass();
        Context context = holder.f20431e;
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strK));
        StringBuilder sb6 = new StringBuilder();
        if (item.p()) {
            sb6.append(context.getString(R.string.f47239lq0));
            if (item.f() != 0) {
                sb6.append(" ");
                sb6.append(context.getString(R.string.f47240lq1, String.valueOf(item.f())));
            }
        } else {
            sb6.append(context.getString(R.string.mgv));
            if (item.f() != 0) {
                sb6.append(" ");
                sb6.append(context.getString(R.string.mgw, String.valueOf(item.f())));
            }
        }
        ((TextView) holder.n(R.id.f41020qf0)).setText(sb6);
        fj0.d dVarA = p1Var.a();
        FinderContact finderContactB = item.b();
        String headUrl = finderContactB != null ? finderContactB.getHeadUrl() : null;
        boolean z18 = x8.f182599a;
        if (headUrl == null) {
            headUrl = "";
        }
        oe2.w wVar = new oe2.w(headUrl, f40.X);
        View viewN = holder.n(R.id.qew);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        dVarA.c(wVar, (ImageView) viewN, p1Var.h(o1.f319029h));
        ((f5) bv4.n0.c(f5.class)).getClass();
        b32.g1 g1Var = b32.g1.f11555a;
        View viewN2 = holder.n(R.id.qev);
        kotlin.jvm.internal.o.f(viewN2, "getView(...)");
        ImageView imageView2 = (ImageView) viewN2;
        FinderContact finderContactB2 = item.b();
        la.a(g1Var, imageView2, finderContactB2 != null ? finderContactB2.getAuthInfo() : null, 0, 4, null);
        TextView textView2 = (TextView) holder.n(R.id.qex);
        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
        FinderContact finderContactB3 = item.b();
        String nickname = finderContactB3 != null ? finderContactB3.getNickname() : null;
        ((w90.e) xVar2).getClass();
        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, nickname));
    }
}
