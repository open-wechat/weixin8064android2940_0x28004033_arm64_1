package t42;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ut2;
import wq4.w26;

/* loaded from: classes2.dex */
public final class x3 extends b52.h {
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
        String string;
        Object next;
        ut2 ut2Var;
        kotlin.jvm.internal.o.g(infoEx, "infoEx");
        LinkedList<w26> style = infoEx.f429607a.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            string = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((w26) next).getInteger(2) == 33) {
                break;
            }
        }
        w26 w26Var = (w26) next;
        if (w26Var != null && (ut2Var = (ut2) w26Var.getCustom(42)) != null) {
            string = ut2Var.getString(0);
        }
        return !x8.K0(string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.lang.Object] */
    @Override // b52.h
    public void p(BaseFinderFeed feed, c75.s0 holder, View jumpView, y42.l0 infoEx, String source) throws Resources.NotFoundException {
        ut2 ut2Var;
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
                if (w26Var2.getInteger(1) == infoEx.f429628r && w26Var2.getInteger(2) == 33) {
                    break;
                }
            }
            w26Var = next;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FeedJumperObserver", "[onBindView] hashCode:" + hashCode() + "holder: " + holder.hashCode() + " holder position: " + holder.getPosition() + " feedId=" + ah0.v.t(this.f12657f) + " showPosition=" + infoEx.f429628r + " showStyle=" + infoEx.f429629s + " businessType=" + finderJumpInfo.getBusiness_type() + " jumpType=" + finderJumpInfo.getJumpinfo_type() + ' ', null);
        View viewFindViewById = jumpView.findViewById(R.id.swa);
        ImageView imageView = (ImageView) jumpView.findViewById(R.id.swb);
        TextView textView = (TextView) jumpView.findViewById(R.id.swf);
        WeImageView weImageView = (WeImageView) jumpView.findViewById(R.id.swe);
        View viewFindViewById2 = jumpView.findViewById(R.id.swd);
        if (imageView == null || viewFindViewById == null || w26Var == null || (ut2Var = (ut2) w26Var.getCustom(42)) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        int integer = ut2Var.getInteger(4);
        int integer2 = ut2Var.getInteger(5);
        Context context = holder.f20431e;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.f36480c0);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.f36471bs);
        if (integer > integer2) {
            layoutParams.width = dimensionPixelSize;
            layoutParams.height = dimensionPixelSize2;
        } else {
            layoutParams.width = dimensionPixelSize2;
            layoutParams.height = dimensionPixelSize;
        }
        viewFindViewById.requestLayout();
        oe2.m1 m1Var = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).I).getValue());
        String string = ut2Var.getString(0);
        if (string == null) {
            string = "";
        }
        m1Var.a(new oe2.s0(string)).c(imageView);
        textView.setText(com.tencent.mm.plugin.finder.assist.w2.o(ut2Var.getInteger(3), false));
        if (ut2Var.getBoolean(1)) {
            if (weImageView != null) {
                weImageView.setVisibility(0);
            }
        } else if (weImageView != null) {
            weImageView.setVisibility(8);
        }
        if (ut2Var.getBoolean(2)) {
            if (viewFindViewById2 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedJumperHotVideoObserver", "onBindView", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Lcom/tencent/mm/plugin/finder/feed/jumper/FinderJumpInfoEx;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/component/FeedJumperHotVideoObserver", "onBindView", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Lcom/tencent/mm/plugin/finder/feed/jumper/FinderJumpInfoEx;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (viewFindViewById2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/component/FeedJumperHotVideoObserver", "onBindView", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Lcom/tencent/mm/plugin/finder/feed/jumper/FinderJumpInfoEx;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/component/FeedJumperHotVideoObserver", "onBindView", "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Landroid/view/View;Lcom/tencent/mm/plugin/finder/feed/jumper/FinderJumpInfoEx;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
