package t42;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.oj;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.at3;
import wq4.w26;

/* loaded from: classes2.dex */
public final class d4 extends b52.h {

    /* renamed from: v, reason: collision with root package name */
    public final String f360853v = "Finder.FeedJumperJumpButtonObserver";

    public final w26 F(y42.l0 infoEx) {
        Object next;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        w26 w26Var = this.f12660i;
        if (w26Var != null) {
            return w26Var;
        }
        LinkedList<w26> style = infoEx.f429607a.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((w26) next).getInteger(2) == 30) {
                break;
            }
        }
        return (w26) next;
    }

    @Override // b52.h
    public String j() {
        return this.f360853v;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        at3 at3Var;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        w26 w26VarF = F(infoEx);
        String string = (w26VarF == null || (at3Var = (at3) w26VarF.getCustom(38)) == null) ? null : at3Var.getString(2);
        return !(string == null || string.length() == 0);
    }

    @Override // b52.h
    public void p(BaseFinderFeed feed, c75.s0 holder, View jumpView, y42.l0 infoEx, String source) {
        String string;
        at3 at3Var;
        at3 at3Var2;
        at3 at3Var3;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        super.p(feed, holder, jumpView, infoEx, source);
        String string2 = null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f360853v, "bind", null);
        TextView textView = (TextView) holder.n(R.id.qpk);
        ImageView imageView = (ImageView) holder.n(R.id.f41013qp0);
        w26 w26VarF = F(infoEx);
        if (w26VarF == null || (at3Var3 = (at3) w26VarF.getCustom(38)) == null || (string = at3Var3.getString(2)) == null) {
            string = "";
        }
        textView.setText(string);
        if (oj.C()) {
            if (w26VarF != null && (at3Var2 = (at3) w26VarF.getCustom(38)) != null) {
                string2 = at3Var2.getString(1);
            }
        } else if (w26VarF != null && (at3Var = (at3) w26VarF.getCustom(38)) != null) {
            string2 = at3Var.getString(0);
        }
        if (string2 != null) {
            gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.z3(string2, f40.f119621e));
            c4 c4Var = c4.f360826a;
            cVarA.getClass();
            cVarA.f247285d = c4Var;
            kotlin.jvm.internal.o.d(imageView);
            cVarA.c(imageView);
        }
    }
}
