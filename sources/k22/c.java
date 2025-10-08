package k22;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.RoundLinearLayout;
import com.tencent.mm.plugin.finder.feed.m10;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oe2.o1;
import oe2.p1;
import oe2.z3;

/* loaded from: classes2.dex */
public final class c extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final Intent f285812e;

    /* renamed from: f, reason: collision with root package name */
    public final String f285813f;

    public c(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        this.f285812e = intent;
        this.f285813f = "Finder.FinderDishesDetailConvert";
    }

    @Override // c75.r
    public int e() {
        return R.layout.d2y;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        l22.a item = (l22.a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        if (i17 != 0) {
            if (i17 == 1) {
                TextView textView = (TextView) holder.n(R.id.qi_);
                if (textView != null) {
                    textView.setText(item.f295294g);
                }
                View viewN = holder.n(R.id.qi9);
                if (viewN != null) {
                    viewN.setOnClickListener(new a(item, this, holder));
                    kq1.a aVar = (kq1.a) ((lq1.v) n0.c(lq1.v.class));
                    aVar.pe(viewN, "come_from_popular_review");
                    aVar.xd(viewN, 2, 4, false);
                    aVar.da(viewN, new b(holder, this));
                    return;
                }
                return;
            }
            return;
        }
        ImageView imageView = (ImageView) holder.n(R.id.f40712qi3);
        TextView textView2 = (TextView) holder.n(R.id.f40714qi5);
        TextView textView3 = (TextView) holder.n(R.id.qi8);
        ImageView imageView2 = (ImageView) holder.n(R.id.qi7);
        TextView textView4 = (TextView) holder.n(R.id.qi6);
        Context context = holder.f20431e;
        if (textView2 != null) {
            ((w90.e) ((x90.x) n0.c(x90.x.class))).getClass();
            textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, item.f295292e));
        }
        if (textView2 != null) {
            h12.f.f257991a.k(textView2, 14.0f, false);
        }
        if (textView3 != null) {
            x90.x xVar = (x90.x) n0.c(x90.x.class);
            String strValueOf = String.valueOf(item.f295295h);
            ((w90.e) xVar).getClass();
            textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strValueOf));
        }
        if (textView4 != null) {
            ((w90.e) ((x90.x) n0.c(x90.x.class))).getClass();
            textView4.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, item.f295293f));
        }
        if (imageView2 != null) {
            imageView2.setImageResource(R.raw.finder_poi_thumb);
        }
        if (imageView2 != null) {
            imageView2.setColorFilter(a3.a(R.color.abw));
        }
        p1 p1Var = p1.f319052a;
        gj0.c cVarB = p1Var.e().b(new z3(item.f295291d, f40.f119622f), p1Var.h(o1.f319036r));
        kotlin.jvm.internal.o.d(imageView);
        cVarB.c(imageView);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        RoundLinearLayout roundLinearLayout = (RoundLinearLayout) holder.n(R.id.f40713qi4);
        if (roundLinearLayout != null) {
            float dimension = holder.f20431e.getResources().getDimension(R.dimen.f36464bn);
            roundLinearLayout.setCornerRadius(new m10(dimension, dimension, dimension, dimension));
        }
        if (i16 == 1) {
            RoundLinearLayout roundLinearLayout2 = (RoundLinearLayout) holder.n(R.id.f40713qi4);
            if (roundLinearLayout2 != null) {
                roundLinearLayout2.setVisibility(8);
            }
            View viewN = holder.n(R.id.f40685qi0);
            if (viewN != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderDishesDetailConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderDishesDetailConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewN2 = holder.n(R.id.qi9);
            if (viewN2 == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderDishesDetailConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderDishesDetailConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
