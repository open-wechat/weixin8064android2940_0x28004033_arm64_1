package t42;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.vo3;
import wq4.w26;

/* loaded from: classes2.dex */
public final class a4 extends b52.h {
    public final w26 F(y42.l0 infoEx) {
        Object next;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        LinkedList<w26> style = infoEx.f429607a.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((w26) next).getInteger(2) == 29) {
                break;
            }
        }
        return (w26) next;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        vo3 vo3Var;
        String string;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        w26 w26VarF = F(infoEx);
        if (w26VarF == null || (vo3Var = (vo3) w26VarF.getCustom(37)) == null || (string = vo3Var.getString(1)) == null) {
            return false;
        }
        return string.length() > 0;
    }

    @Override // b52.h
    public void p(BaseFinderFeed feed, c75.s0 holder, View jumpView, y42.l0 infoEx, String source) {
        String string;
        vo3 vo3Var;
        String string2;
        vo3 vo3Var2;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        super.p(feed, holder, jumpView, infoEx, source);
        com.tencent.mm.sdk.platformtools.m2.j("FeedJumperObserver", "bind", null);
        if (!n(holder, infoEx.f429607a)) {
            C(8);
            com.tencent.mm.sdk.platformtools.m2.j("FeedJumperObserver", "[onBindView] priority not ok", null);
            return;
        }
        TextView textView = (TextView) holder.n(R.id.qjg);
        ImageView imageView = (ImageView) holder.n(R.id.qje);
        w26 w26VarF = F(infoEx);
        if (w26VarF == null || (vo3Var2 = (vo3) w26VarF.getCustom(37)) == null || (string = vo3Var2.getString(1)) == null) {
            string = "";
        }
        textView.setText(string);
        if (w26VarF == null || (vo3Var = (vo3) w26VarF.getCustom(37)) == null || (string2 = vo3Var.getString(0)) == null) {
            return;
        }
        gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.z3(string2, f40.f119621e));
        z3 z3Var = z3.f361400a;
        cVarA.getClass();
        cVarA.f247285d = z3Var;
        kotlin.jvm.internal.o.d(imageView);
        cVarA.c(imageView);
    }
}
