package t42;

import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.jo;
import wq4.w26;

/* loaded from: classes2.dex */
public final class m extends b52.h {

    /* renamed from: v, reason: collision with root package name */
    public final String f361077v = "CNYFeedButtonJumperObserver";

    @Override // b52.h
    public void D(c75.s0 holder, View jumpView, y42.l0 infoEx, boolean z16, di5.a aVar) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        f(600L, jumpView, z16, aVar);
        e(true, z16);
    }

    @Override // b52.h
    public hj2.a i(FinderJumpInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        return info.getBusiness_type() == 2 ? info.getExt_type() == 3 ? hj2.a.f262118h : hj2.a.f262120m : super.i(info);
    }

    @Override // b52.h
    public String j() {
        return this.f361077v;
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        return true;
    }

    @Override // b52.h
    public void m(View jumpView, boolean z16, di5.a aVar) {
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        g(600L, jumpView, z16, aVar);
        e(false, z16);
    }

    @Override // b52.h
    public void p(BaseFinderFeed feed, c75.s0 holder, View jumpView, y42.l0 infoEx, String source) {
        jo joVar;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        super.p(feed, holder, jumpView, infoEx, source);
        FinderJumpInfo finderJumpInfo = infoEx.f429607a;
        Object obj = null;
        if (!n(holder, finderJumpInfo)) {
            C(8);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedCardJumperObserver", "[onBindView] priority not ok", null);
            return;
        }
        w26 w26Var = this.f12660i;
        if (w26Var == null) {
            LinkedList<w26> style = finderJumpInfo.getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            Iterator<T> it = style.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((w26) next).getInteger(2) == 12) {
                    obj = next;
                    break;
                }
            }
            w26Var = (w26) obj;
        }
        if (w26Var != null && (joVar = (jo) w26Var.getCustom(18)) != null) {
            TextView textView = (TextView) jumpView.findViewById(R.id.eez);
            View viewFindViewById = jumpView.findViewById(R.id.eey);
            if (textView != null) {
                textView.setText(joVar.getString(0));
            }
            if (viewFindViewById != null) {
                try {
                    viewFindViewById.setBackgroundColor(Color.parseColor(joVar.getString(2)));
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("CNYFeedButtonJumper", th6, "parse color crash, bg_color=" + joVar.getString(2) + "\uff0c font_color=" + joVar.getString(1), new Object[0]);
                }
            }
            if (textView != null) {
                textView.setTextColor(Color.parseColor(joVar.getString(1)));
            }
        }
        hj2.c.f262138a.e(holder, jumpView, i(finderJumpInfo), false);
    }
}
