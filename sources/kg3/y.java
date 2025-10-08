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
import wq4.h5;
import wq4.j5;
import wq4.jp1;

/* loaded from: classes13.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ b0 f289393d;

    /* renamed from: e */
    public final /* synthetic */ h5 f289394e;

    /* renamed from: f */
    public final /* synthetic */ ig3.f f289395f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(b0 b0Var, h5 h5Var, ig3.f fVar, boolean z16) {
        super(1);
        this.f289393d = b0Var;
        this.f289394e = h5Var;
        this.f289395f = fVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        j5 j5Var;
        if (((Boolean) obj).booleanValue()) {
            ig3.f fVar = this.f289395f;
            b0 b0Var = this.f289393d;
            View view = b0Var.f289185g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSingleFinderLiveViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSingleFinderLiveViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = b0Var.f289186h;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSingleFinderLiveViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSingleFinderLiveViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ig3.f fVar2 = ig3.f.f269927g;
            View view3 = b0Var.f289189n;
            if (fVar == fVar2) {
                bv3.y0.o(view3, true);
            } else {
                bv3.y0.o(view3, false);
            }
            h5 h5Var = this.f289394e;
            d5 d5Var = (d5) h5Var.f400534i.f397930e.get(0);
            b5 b5Var = h5Var.f400534i.f397929d;
            j5 j5Var2 = d5Var.P;
            String str = b0Var.f289183e;
            if (j5Var2 == null) {
                m2.j(str, "detailInfo.finder_live == null", null);
            } else {
                t tVar = t.f289346a;
                Context context = b0Var.f289184f;
                TextView textView = b0Var.f289187i;
                kotlin.jvm.internal.o.d(textView);
                ImageView imageView = b0Var.f289188m;
                kotlin.jvm.internal.o.d(imageView);
                tVar.d(context, textView, imageView, h5Var, fVar);
                boolean z16 = (x8.K0(d5Var.f397109n) || x8.K0(d5Var.L)) ? false : true;
                View viewFindViewById = b0Var.itemView.findViewById(R.id.cb7);
                View viewFindViewById2 = b0Var.itemView.findViewById(R.id.cb8);
                if (z16) {
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSingleFinderLiveViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSingleFinderLiveViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(0);
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSingleFinderLiveViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSingleFinderLiveViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View viewFindViewById3 = b0Var.itemView.findViewById(R.id.cbn);
                    ImageView imageView2 = (ImageView) b0Var.itemView.findViewById(R.id.cbm);
                    FinderLiveOnliveWidget finderLiveOnliveWidget = (FinderLiveOnliveWidget) viewFindViewById3.findViewById(R.id.f4x);
                    FinderLiveOnliveWidget finderLiveOnliveWidget2 = (FinderLiveOnliveWidget) viewFindViewById3.findViewById(R.id.exa);
                    TextView textView2 = (TextView) b0Var.itemView.findViewById(R.id.cbo);
                    TextView textView3 = (TextView) b0Var.itemView.findViewById(R.id.cbq);
                    textView2.setText(d5Var.f397101d);
                    textView3.setVisibility(8);
                    jp1 jp1VarF = ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).f(j5Var2.f402087f);
                    xi1.h hVar = xi1.h.f423997a;
                    kotlin.jvm.internal.o.d(finderLiveOnliveWidget);
                    kotlin.jvm.internal.o.d(finderLiveOnliveWidget2);
                    hVar.j(jp1VarF, finderLiveOnliveWidget, finderLiveOnliveWidget2);
                    textView2.setTag(R.id.bph, j5Var2.f402087f);
                    j5Var = j5Var2;
                    hVar.f(j5Var2.f402086e, j5Var2.f402087f, new z(b0Var, j5Var2, textView2, finderLiveOnliveWidget, finderLiveOnliveWidget2, textView3));
                    Context context2 = b0Var.f289184f;
                    int iB = is4.a.B(context2) - is4.a.b(context2, 16);
                    int i16 = (int) (iB * 0.5625d);
                    ViewGroup.LayoutParams layoutParams = viewFindViewById3.getLayoutParams();
                    kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).height = i16;
                    m2.j(str, "setCover, coverUrl = " + d5Var.L + ", cardHeight = " + i16 + ", cardWidth = " + iB, null);
                    kotlin.jvm.internal.o.d(imageView2);
                    hVar.l(imageView2, d5Var.L);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(0);
                    Collections.reverse(arrayList5);
                    ie0.a.d(viewFindViewById, arrayList5.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSingleFinderLiveViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSingleFinderLiveViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(8);
                    Collections.reverse(arrayList6);
                    ie0.a.d(viewFindViewById2, arrayList6.toArray(), "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSingleFinderLiveViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewFindViewById2.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/profile/ui/tab/msg/holder/FeaturedMsgSingleFinderLiveViewHolder", "fillingMain", "(Lcom/tencent/mm/protocal/protobuf/AffBizMessage;Lcom/tencent/mm/plugin/profile/ui/tab/list/BizProfileTabFeaturedMsgAdapter$ItemStatus;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    View viewFindViewById4 = b0Var.itemView.findViewById(R.id.cb7);
                    ImageView imageView3 = (ImageView) b0Var.itemView.findViewById(R.id.cba);
                    ImageView imageView4 = (ImageView) b0Var.itemView.findViewById(R.id.cbf);
                    TextView textView4 = (TextView) b0Var.itemView.findViewById(R.id.cbg);
                    TextView textView5 = (TextView) b0Var.itemView.findViewById(R.id.cbh);
                    TextView textView6 = (TextView) b0Var.itemView.findViewById(R.id.cbe);
                    FinderLiveOnliveWidget finderLiveOnliveWidget3 = (FinderLiveOnliveWidget) viewFindViewById4.findViewById(R.id.f4x);
                    FinderLiveOnliveWidget finderLiveOnliveWidget4 = (FinderLiveOnliveWidget) viewFindViewById4.findViewById(R.id.exa);
                    textView4.setText(j5Var2.f402090i);
                    TextPaint paint = textView4.getPaint();
                    if (paint != null) {
                        paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    }
                    TextPaint paint2 = textView4.getPaint();
                    if (paint2 != null) {
                        paint2.setStrokeWidth(0.8f);
                    }
                    textView5.setText(j5Var2.f402097s);
                    textView6.setText("");
                    jp1 jp1VarF2 = ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).f(j5Var2.f402087f);
                    xi1.h hVar2 = xi1.h.f423997a;
                    kotlin.jvm.internal.o.d(finderLiveOnliveWidget3);
                    kotlin.jvm.internal.o.d(finderLiveOnliveWidget4);
                    hVar2.j(jp1VarF2, finderLiveOnliveWidget3, finderLiveOnliveWidget4);
                    textView4.setTag(R.id.bph, j5Var2.f402087f);
                    hVar2.f(j5Var2.f402086e, j5Var2.f402087f, new a0(b0Var, j5Var2, textView4, finderLiveOnliveWidget3, finderLiveOnliveWidget4, textView6));
                    kotlin.jvm.internal.o.d(imageView4);
                    kotlin.jvm.internal.o.d(imageView3);
                    hVar2.h(imageView4, imageView3, j5Var2.f402096r.f399623d);
                    j5Var = j5Var2;
                }
                b0Var.itemView.setOnClickListener(new x(j5Var, b0Var));
            }
        }
        return oh5.f0.f319900a;
    }
}
