package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import b52.h;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.sdk.platformtools.x8;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import je0.c;
import kotlin.jvm.internal.o;
import wq4.a30;
import wq4.w26;
import y42.l0;

/* loaded from: classes2.dex */
public final class i extends h {
    public final a30 F(l0 l0Var) {
        Object next;
        w26 w26Var = this.f12660i;
        if (w26Var == null) {
            LinkedList<w26> style = l0Var.f429607a.getStyle();
            if (style != null) {
                Iterator<T> it = style.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((w26) next).getInteger(2) == 42) {
                        break;
                    }
                }
                w26Var = (w26) next;
            } else {
                w26Var = null;
            }
        }
        if (w26Var != null) {
            return (a30) w26Var.getCustom(50);
        }
        return null;
    }

    @Override // b52.h
    public boolean l(l0 infoEx) {
        o.g(infoEx, "infoEx");
        return !x8.K0(F(infoEx) != null ? r2.getString(0) : null);
    }

    @Override // b52.h
    public void p(BaseFinderFeed feed, s0 holder, View jumpView, l0 infoEx, String source) {
        o.g(feed, "feed");
        o.g(holder, "holder");
        o.g(jumpView, "jumpView");
        o.g(infoEx, "infoEx");
        o.g(source, "source");
        super.p(feed, holder, jumpView, infoEx, source);
        View viewN = holder.n(R.id.sxi);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(viewN, arrayList.toArray(), "FinderCommentControversialAlertObserver", "onBindView", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Lcom/tencent/mm/plugin/finder/feed/jumper/FinderJumpInfoEx;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewN, "FinderCommentControversialAlertObserver", "onBindView", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Lcom/tencent/mm/plugin/finder/feed/jumper/FinderJumpInfoEx;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        LinearLayout linearLayout = (LinearLayout) holder.n(R.id.c77);
        linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), 0);
        TextView textView = (TextView) holder.n(R.id.sov);
        a30 a30VarF = F(infoEx);
        textView.setText(a30VarF != null ? a30VarF.getString(0) : null);
    }
}
