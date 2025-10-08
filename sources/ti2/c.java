package ti2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.playlist.a2;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.o;
import wq4.al2;
import wq4.ss0;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class c extends r {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f364756e;

    /* renamed from: f, reason: collision with root package name */
    public final a2 f364757f;

    /* renamed from: g, reason: collision with root package name */
    public final int f364758g;

    public c(boolean z16, a2 a2Var, int i16, kotlin.jvm.internal.i iVar) {
        int i17;
        boolean z17 = true;
        this.f364756e = (i16 & 1) != 0 ? false : z16;
        this.f364757f = a2Var;
        pg pgVarA = qg.a(a3.f181960a);
        System.nanoTime();
        if (!oj.y() && !oj.Q() && !oj.A()) {
            z17 = false;
        }
        String str = z.f182616a;
        int i18 = pgVarA.f196354a;
        if (!z17 && i18 > (i17 = pgVarA.f196355b)) {
            i18 = i17;
        }
        this.f364758g = i18;
    }

    @Override // c75.r
    public int e() {
        return R.layout.dik;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        ss0 ss0Var;
        a2 item = (a2) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        Context context = holder.f20431e;
        int dimension = (this.f364758g - ((int) context.getResources().getDimension(R.dimen.f36546dr))) / 2;
        if (dimension > 0) {
            ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
            layoutParams.width = dimension;
            holder.itemView.setLayoutParams(layoutParams);
        }
        TextView textView = (TextView) holder.n(R.id.f40666cu2);
        zd2 object_extend = item.getFeedObject().getFeedObject().getObject_extend();
        String string = (object_extend == null || (ss0Var = (ss0) object_extend.getCustom(0)) == null) ? null : a3.f181960a.getString(R.string.lt9, Integer.valueOf(ss0Var.getInteger(6)));
        StringBuilder sb6 = new StringBuilder();
        sb6.append(string);
        sb6.append(' ');
        sb6.append(x8.K0(item.getFeedObject().getDescription()) ? "" : item.getFeedObject().getDescriptionSpan());
        String string2 = sb6.toString();
        if (x8.K0(string2)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(string2);
        }
        if (this.f364756e) {
            textView.setTextColor(context.getColor(R.color.UN_BW_100_Alpha_0_8));
        }
        TextView textView2 = (TextView) holder.n(R.id.nhh);
        a2 a2Var = (a2) holder.f20435i;
        oj.o0(textView2.getPaint(), 0.8f);
        if (a2Var.f115352d) {
            ((TextView) holder.n(R.id.f40666cu2)).setAlpha(0.06f);
            textView2.setVisibility(0);
            View viewN = holder.n(R.id.qn6);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/playlist/horizontal/FinderHorizontalCollectionFeedConvert", "refreshSelectedItem", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/playlist/horizontal/FinderHorizontalCollectionFeedConvert", "refreshSelectedItem", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ((TextView) holder.n(R.id.f40666cu2)).setAlpha(1.0f);
            textView2.setVisibility(8);
            View viewN2 = holder.n(R.id.qn6);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/playlist/horizontal/FinderHorizontalCollectionFeedConvert", "refreshSelectedItem", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/playlist/horizontal/FinderHorizontalCollectionFeedConvert", "refreshSelectedItem", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        View itemView = holder.itemView;
        o.f(itemView, "itemView");
        lq1.a.h(itemView, "biz_feed_collection");
        View itemView2 = holder.itemView;
        o.f(itemView2, "itemView");
        lq1.a.a(itemView2, new b(al2VarJ3, item, this));
        View itemView3 = holder.itemView;
        o.f(itemView3, "itemView");
        lq1.a.k(itemView3, 40, 25496);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
