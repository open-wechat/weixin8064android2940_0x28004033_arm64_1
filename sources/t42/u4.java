package t42;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.ECProductCardView;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.c15;
import wq4.dd0;
import wq4.w26;

/* loaded from: classes2.dex */
public final class u4 extends b52.h {
    @Override // b52.h, b52.k
    public void c(c75.s0 holder, View jumpView, y42.l0 infoEx, boolean z16, di5.a aVar) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.c(holder, jumpView, infoEx, z16, aVar);
    }

    @Override // b52.h, b52.k
    public void d(c75.s0 holder, View jumpView, y42.l0 infoEx, boolean z16, di5.a aVar) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        super.d(holder, jumpView, infoEx, z16, aVar);
    }

    @Override // b52.h
    public boolean l(y42.l0 infoEx) {
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    @Override // b52.h
    public void p(BaseFinderFeed feed, c75.s0 holder, View jumpView, y42.l0 infoEx, String source) {
        c15 c15Var;
        com.tencent.mm.protobuf.g byteString;
        w26 next;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        kotlin.jvm.internal.o.g(source, "source");
        super.p(feed, holder, jumpView, infoEx, source);
        w26 w26Var = this.f12660i;
        FinderJumpInfo finderJumpInfo = infoEx.f429607a;
        if (w26Var == null) {
            LinkedList<w26> style = finderJumpInfo.getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            Iterator it = style.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = 0;
                    break;
                }
                next = it.next();
                w26 w26Var2 = (w26) next;
                boolean z16 = true;
                if (w26Var2.getInteger(1) != infoEx.f429628r || w26Var2.getInteger(2) != 34) {
                    z16 = false;
                }
                if (z16) {
                    break;
                }
            }
            w26Var = next;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FeedJumperObserver", "[onBindView] hashCode:" + hashCode() + "holder: " + holder.hashCode() + " holder position: " + holder.getPosition() + " feedId=" + ah0.v.t(this.f12657f) + " showPosition=" + infoEx.f429628r + " showStyle=" + infoEx.f429629s + " businessType=" + finderJumpInfo.getBusiness_type() + " jumpType=" + finderJumpInfo.getJumpinfo_type() + ' ', null);
        FrameLayout frameLayout = (FrameLayout) jumpView.findViewById(R.id.sw9);
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        if (w26Var == null || (c15Var = (c15) w26Var.getCustom(43)) == null || (byteString = c15Var.getByteString(0)) == null) {
            return;
        }
        dd0 dd0Var = new dd0();
        dd0Var.parseFrom(byteString.g());
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ECProductCardView eCProductCardView = new ECProductCardView(context);
        eCProductCardView.b(dd0Var);
        if (frameLayout != null) {
            frameLayout.addView(eCProductCardView, new FrameLayout.LayoutParams(-1, -2));
        }
    }
}
