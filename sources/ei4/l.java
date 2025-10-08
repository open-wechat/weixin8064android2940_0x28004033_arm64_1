package ei4;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import ji4.y;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class l implements ci4.n {

    /* renamed from: a, reason: collision with root package name */
    public final di4.j f221714a;

    /* renamed from: b, reason: collision with root package name */
    public final fi4.e f221715b;

    /* renamed from: c, reason: collision with root package name */
    public final ci4.m f221716c;

    public l(di4.j delegate, fi4.e data) {
        o.g(delegate, "delegate");
        o.g(data, "data");
        this.f221714a = delegate;
        this.f221715b = data;
        this.f221716c = ci4.m.f23926i;
    }

    @Override // ci4.n
    public void b(h3 holder) {
        Resources resources;
        int i16;
        o.g(holder, "holder");
        m mVar = holder instanceof m ? (m) holder : null;
        if (mVar == null) {
            return;
        }
        y yVar = (y) mVar;
        TextView textView = (TextView) ((oh5.n) yVar.f280318d).getValue();
        fi4.e eVar = this.f221715b;
        if (textView != null) {
            textView.setText(((ki4.h) eVar).f290386c);
        }
        ki4.h hVar = (ki4.h) eVar;
        boolean z16 = hVar.f290391h;
        oh5.g gVar = yVar.f280320f;
        oh5.g gVar2 = yVar.f280321g;
        if (z16) {
            if (hVar.f290392i) {
                View viewH = mVar.h();
                if (viewH != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewH, arrayList.toArray(), "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewH.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewH, "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View view = (View) ((oh5.n) gVar).getValue();
                if (view != null) {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(8);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View view2 = (View) ((oh5.n) gVar2).getValue();
                if (view2 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            } else {
                View viewH2 = mVar.h();
                if (viewH2 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewH2, arrayList4.toArray(), "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewH2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewH2, "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
            }
            View viewI = mVar.i();
            if (viewI == null) {
                return;
            }
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal5 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewI, arrayList5.toArray(), "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewI.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewI, "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (hVar.f290392i) {
            View viewH3 = mVar.h();
            if (viewH3 != null) {
                ArrayList arrayList6 = new ArrayList();
                ThreadLocal threadLocal6 = je0.c.f279565a;
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(viewH3, arrayList6.toArray(), "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewH3.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(viewH3, "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = (View) ((oh5.n) gVar).getValue();
            if (view3 != null) {
                ArrayList arrayList7 = new ArrayList();
                ThreadLocal threadLocal7 = je0.c.f279565a;
                arrayList7.add(0);
                Collections.reverse(arrayList7);
                ie0.a.d(view3, arrayList7.toArray(), "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view4 = (View) ((oh5.n) gVar2).getValue();
            if (view4 != null) {
                ArrayList arrayList8 = new ArrayList();
                ThreadLocal threadLocal8 = je0.c.f279565a;
                arrayList8.add(0);
                Collections.reverse(arrayList8);
                ie0.a.d(view4, arrayList8.toArray(), "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList8.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewI2 = mVar.i();
            if (viewI2 != null) {
                ArrayList arrayList9 = new ArrayList();
                ThreadLocal threadLocal9 = je0.c.f279565a;
                arrayList9.add(8);
                Collections.reverse(arrayList9);
                ie0.a.d(viewI2, arrayList9.toArray(), "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewI2.setVisibility(((Integer) arrayList9.get(0)).intValue());
                ie0.a.f(viewI2, "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view5 = (View) ((oh5.n) yVar.f280322h).getValue();
            if (view5 != null) {
                view5.setOnClickListener(new c(this));
            }
            View view6 = (View) ((oh5.n) gVar2).getValue();
            if (view6 != null) {
                view6.setOnClickListener(new f(this));
            }
            View view7 = (View) ((oh5.n) yVar.f280319e).getValue();
            if (view7 != null) {
                view7.setOnClickListener(new i(this));
                return;
            }
            return;
        }
        View viewH4 = mVar.h();
        if (viewH4 != null) {
            ArrayList arrayList10 = new ArrayList();
            ThreadLocal threadLocal10 = je0.c.f279565a;
            arrayList10.add(8);
            Collections.reverse(arrayList10);
            ie0.a.d(viewH4, arrayList10.toArray(), "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewH4.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(viewH4, "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewI3 = mVar.i();
        if (viewI3 != null) {
            ArrayList arrayList11 = new ArrayList();
            ThreadLocal threadLocal11 = je0.c.f279565a;
            arrayList11.add(0);
            Collections.reverse(arrayList11);
            ie0.a.d(viewI3, arrayList11.toArray(), "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewI3.setVisibility(((Integer) arrayList11.get(0)).intValue());
            ie0.a.f(viewI3, "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view8 = (View) ((oh5.n) yVar.f280327p).getValue();
        if (view8 != null) {
            view8.setOnClickListener(new j(this));
        }
        int i17 = ((ArrayList) hVar.f290387d).size() > hVar.f290389f ? 0 : 8;
        oh5.g gVar3 = yVar.f280323i;
        View view9 = (View) ((oh5.n) gVar3).getValue();
        if (view9 != null) {
            ArrayList arrayList12 = new ArrayList();
            ThreadLocal threadLocal12 = je0.c.f279565a;
            arrayList12.add(Integer.valueOf(i17));
            Collections.reverse(arrayList12);
            ie0.a.d(view9, arrayList12.toArray(), "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view10 = (View) ((oh5.n) yVar.f280326o).getValue();
        if (view10 != null) {
            ArrayList arrayList13 = new ArrayList();
            ThreadLocal threadLocal13 = je0.c.f279565a;
            arrayList13.add(Integer.valueOf(i17));
            Collections.reverse(arrayList13);
            ie0.a.d(view10, arrayList13.toArray(), "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList13.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem", "bindData", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view11 = (View) ((oh5.n) gVar3).getValue();
        if (view11 != null) {
            view11.setOnClickListener(new k(this));
        }
        View view12 = (View) ((oh5.n) yVar.f280324m).getValue();
        if (view12 != null) {
            view12.setRotation(hVar.f290393j ? 180.0f : 0.0f);
        }
        TextView textView2 = (TextView) ((oh5.n) yVar.f280325n).getValue();
        if (textView2 != null) {
            if (hVar.f290393j) {
                resources = textView2.getResources();
                i16 = R.string.nvd;
            } else {
                resources = textView2.getResources();
                i16 = R.string.nue;
            }
            textView2.setText(resources.getString(i16));
        }
    }

    @Override // ci4.n
    public ci4.m getType() {
        return this.f221716c;
    }

    @Override // gi4.g
    public String v() {
        return ((ki4.h) this.f221715b).v();
    }

    @Override // gi4.g
    public void w() {
        ((ki4.h) this.f221715b).w();
    }
}
