package kg3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import rg0.j1;
import wq4.b5;
import wq4.d5;
import wq4.j5;
import wq4.jp1;

/* loaded from: classes13.dex */
public final class p0 extends a {

    /* renamed from: f, reason: collision with root package name */
    public final View f289319f;

    /* renamed from: g, reason: collision with root package name */
    public final String f289320g;

    /* renamed from: h, reason: collision with root package name */
    public final Context f289321h;

    /* renamed from: i, reason: collision with root package name */
    public final View f289322i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(View inputItemView, ig3.j outAdapter, b5 baseInfo) {
        super(inputItemView, outAdapter, baseInfo);
        kotlin.jvm.internal.o.g(inputItemView, "inputItemView");
        kotlin.jvm.internal.o.g(outAdapter, "outAdapter");
        kotlin.jvm.internal.o.g(baseInfo, "baseInfo");
        this.f289319f = inputItemView;
        this.f289320g = "LargeLiveViewHolder";
        this.f289321h = inputItemView.getContext();
        this.f289322i = inputItemView.findViewById(R.id.tle);
    }

    @Override // kg3.a
    public void h(c dataModel, int i16, ig3.f itemStatus, boolean z16) throws Resources.NotFoundException {
        View view;
        j5 j5Var;
        p0 p0Var;
        kotlin.jvm.internal.o.g(dataModel, "dataModel");
        kotlin.jvm.internal.o.g(itemStatus, "itemStatus");
        d5 d5Var = dataModel.f289196b;
        j5 j5Var2 = d5Var.P;
        String str = this.f289320g;
        if (j5Var2 == null) {
            m2.j(str, "detailInfo.finder_live == null", null);
            return;
        }
        ig3.f fVar = ig3.f.f269927g;
        View view2 = this.f289322i;
        if (itemStatus == fVar) {
            bv3.y0.o(view2, true);
        } else {
            bv3.y0.o(view2, false);
        }
        j5 finder_live = d5Var.P;
        kotlin.jvm.internal.o.f(finder_live, "finder_live");
        boolean z17 = (x8.K0(d5Var.f397109n) || x8.K0(d5Var.L)) ? false : true;
        View view3 = this.f289319f;
        View viewFindViewById = view3.findViewById(R.id.caz);
        View viewFindViewById2 = view3.findViewById(R.id.cay);
        if (z17) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/LargeLiveViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/LargeLiveViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/LargeLiveViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/LargeLiveViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById3 = view3.findViewById(R.id.cbn);
            ImageView imageView = (ImageView) view3.findViewById(R.id.cbm);
            FinderLiveOnliveWidget finderLiveOnliveWidget = (FinderLiveOnliveWidget) viewFindViewById3.findViewById(R.id.f4x);
            FinderLiveOnliveWidget finderLiveOnliveWidget2 = (FinderLiveOnliveWidget) viewFindViewById3.findViewById(R.id.exa);
            TextView textView = (TextView) view3.findViewById(R.id.cbo);
            TextView textView2 = (TextView) view3.findViewById(R.id.cbq);
            textView.setText(d5Var.f397101d);
            TextPaint paint = textView.getPaint();
            if (paint != null) {
                paint.setStyle(Paint.Style.FILL_AND_STROKE);
            }
            TextPaint paint2 = textView.getPaint();
            if (paint2 != null) {
                paint2.setStrokeWidth(0.8f);
            }
            textView2.setVisibility(8);
            jp1 jp1VarF = ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).f(finder_live.f402087f);
            xi1.h hVar = xi1.h.f423997a;
            kotlin.jvm.internal.o.d(finderLiveOnliveWidget);
            kotlin.jvm.internal.o.d(finderLiveOnliveWidget2);
            hVar.j(jp1VarF, finderLiveOnliveWidget, finderLiveOnliveWidget2);
            textView.setTag(R.id.bph, finder_live.f402087f);
            view = view3;
            j5Var = finder_live;
            hVar.f(finder_live.f402086e, finder_live.f402087f, new n0(this, finder_live, textView, finderLiveOnliveWidget, finderLiveOnliveWidget2, textView2));
            p0Var = this;
            Context context = p0Var.f289321h;
            int iB = is4.a.B(context) - is4.a.b(context, 16);
            int i17 = (int) (iB * 0.5625d);
            ViewGroup.LayoutParams layoutParams = viewFindViewById3.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).height = i17;
            m2.j(str, "setCover, coverUrl = " + d5Var.L + ", cardHeight = " + i17 + ", cardWidth = " + iB, null);
            kotlin.jvm.internal.o.d(imageView);
            hVar.l(imageView, d5Var.L);
        } else {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/LargeLiveViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/LargeLiveViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/LargeLiveViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/LargeLiveViewHolder", "filling", "(Lcom/tencent/mm/plugin/profile/ui/tab/msg/holder/DataModel;ILcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ImageView imageView2 = (ImageView) view3.findViewById(R.id.cba);
            ImageView imageView3 = (ImageView) view3.findViewById(R.id.cbf);
            TextView textView3 = (TextView) view3.findViewById(R.id.cbg);
            TextView textView4 = (TextView) view3.findViewById(R.id.cbh);
            TextView textView5 = (TextView) view3.findViewById(R.id.cbe);
            FinderLiveOnliveWidget finderLiveOnliveWidget3 = (FinderLiveOnliveWidget) view3.findViewById(R.id.f4x);
            FinderLiveOnliveWidget finderLiveOnliveWidget4 = (FinderLiveOnliveWidget) view3.findViewById(R.id.exa);
            textView3.setText(finder_live.f402090i);
            TextPaint paint3 = textView3.getPaint();
            if (paint3 != null) {
                paint3.setStyle(Paint.Style.FILL_AND_STROKE);
            }
            TextPaint paint4 = textView3.getPaint();
            if (paint4 != null) {
                paint4.setStrokeWidth(0.8f);
            }
            textView4.setText(finder_live.f402097s);
            textView5.setText("");
            jp1 jp1VarF2 = ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).f(finder_live.f402087f);
            xi1.h hVar2 = xi1.h.f423997a;
            kotlin.jvm.internal.o.d(finderLiveOnliveWidget3);
            kotlin.jvm.internal.o.d(finderLiveOnliveWidget4);
            hVar2.j(jp1VarF2, finderLiveOnliveWidget3, finderLiveOnliveWidget4);
            textView3.setTag(R.id.bph, finder_live.f402087f);
            hVar2.f(finder_live.f402086e, finder_live.f402087f, new o0(this, finder_live, textView3, finderLiveOnliveWidget3, finderLiveOnliveWidget4, textView5));
            kotlin.jvm.internal.o.d(imageView3);
            kotlin.jvm.internal.o.d(imageView2);
            hVar2.h(imageView3, imageView2, finder_live.f402096r.f399623d);
            p0Var = this;
            j5Var = finder_live;
            view = view3;
        }
        view.setOnClickListener(new m0(j5Var, p0Var));
    }
}
