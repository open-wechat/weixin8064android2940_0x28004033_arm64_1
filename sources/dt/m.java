package dt;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.feature.appmsg.ui.quote.RecordQuoteView;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class m extends c75.r {

    /* renamed from: g */
    public static final int f215884g = is4.a.h(a3.f181960a, R.dimen.db);

    /* renamed from: e */
    public final rs.f f215885e;

    /* renamed from: f */
    public final MvvmList f215886f;

    public m(rs.f uiParams, MvvmList mvvmList) {
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
        this.f215885e = uiParams;
        this.f215886f = mvvmList;
    }

    @Override // c75.r
    public int e() {
        return R.layout.eac;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        rs.b item = (rs.b) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View view = holder.itemView;
        hl.l1 l1Var = new hl.l1(view);
        boolean z17 = !wk5.n0.K(item.f348871f);
        xn4.h hVar = item.f348870e;
        if (z17) {
            l1Var.a().setVisibility(0);
            rt.b0 b0Var = (rt.b0) bv4.n0.c(rt.b0.class);
            ImageView imageViewA = l1Var.a();
            kotlin.jvm.internal.o.f(imageViewA, "getAvatarIv(...)");
            ((wf1.p) b0Var).da(imageViewA, item.f348871f);
        } else if (!wk5.n0.K(item.f348872g)) {
            l1Var.a().setVisibility(0);
            int i18 = f215884g;
            pe0.k kVar = new pe0.k(i18, i18);
            pe0.h hVar2 = new pe0.h(hVar.R());
            String strGa = ((qy2.g) ((pe0.n0) bv4.n0.c(pe0.n0.class))).ga(hVar2, kVar);
            bv4.m mVarC = bv4.n0.c(pe0.n0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ct4.z zVarBb = pe0.n0.bb((pe0.n0) mVarC, strGa, kVar, l1Var.a(), null, 8, null);
            zVarBb.l("Common_HttpParams", hVar2);
            pe0.j.b(((qy2.g) ((pe0.n0) bv4.n0.c(pe0.n0.class))).sa(), zVarBb, null, 2, null);
        } else {
            l1Var.a().setVisibility(4);
        }
        if (l1Var.f262770c == null) {
            l1Var.f262770c = (TextView) view.findViewById(R.id.gze);
        }
        l1Var.f262770c.setText(item.f348873h);
        if (l1Var.f262772e == null) {
            l1Var.f262772e = (TextView) view.findViewById(R.id.t8m);
        }
        l1Var.f262772e.setText(item.f348874i);
        xn4.i iVarS = hVar.s();
        if (((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).ga(iVarS != null ? iVarS.k() : null)) {
            if (l1Var.f262771d == null) {
                l1Var.f262771d = (WeImageView) view.findViewById(R.id.sj1);
            }
            WeImageView weImageView = l1Var.f262771d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(weImageView, arrayList.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList2);
            ie0.a.d(weImageView, arrayList2.toArray(), "com/tencent/mm/feature/appmsg/ui/item/RecordDetailBaseItemConvert", "checkChatBotView", "(Lcom/tencent/mm/autogen/viewbinding/RecordDetailListItemVB;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(weImageView, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailBaseItemConvert", "checkChatBotView", "(Lcom/tencent/mm/autogen/viewbinding/RecordDetailListItemVB;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(weImageView, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            String strQ = hVar.Q();
            TextView textViewB = l1Var.b();
            Boolean boolValueOf = Boolean.valueOf(!wk5.n0.K(strQ));
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(textViewB, arrayList3.toArray(), "com/tencent/mm/kt/CommonKt", "visibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue2 = ((Integer) arrayList3.get(0)).intValue();
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Integer.valueOf(iIntValue2));
            Collections.reverse(arrayList4);
            ie0.a.d(textViewB, arrayList4.toArray(), "com/tencent/mm/feature/appmsg/ui/item/RecordDetailBaseItemConvert", "checkChatBotView", "(Lcom/tencent/mm/autogen/viewbinding/RecordDetailListItemVB;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textViewB.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(textViewB, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailBaseItemConvert", "checkChatBotView", "(Lcom/tencent/mm/autogen/viewbinding/RecordDetailListItemVB;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(textViewB, "com/tencent/mm/kt/CommonKt", "visibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (((View) ah0.v.D(boolValueOf, textViewB)) == null) {
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(textViewB, arrayList5.toArray(), "com/tencent/mm/kt/CommonKt", "visibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                int iIntValue3 = ((Integer) arrayList5.get(0)).intValue();
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(Integer.valueOf(iIntValue3));
                Collections.reverse(arrayList6);
                ie0.a.d(textViewB, arrayList6.toArray(), "com/tencent/mm/feature/appmsg/ui/item/RecordDetailBaseItemConvert", "checkChatBotView", "(Lcom/tencent/mm/autogen/viewbinding/RecordDetailListItemVB;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textViewB.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(textViewB, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailBaseItemConvert", "checkChatBotView", "(Lcom/tencent/mm/autogen/viewbinding/RecordDetailListItemVB;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ie0.a.f(textViewB, "com/tencent/mm/kt/CommonKt", "visibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            l1Var.b().setText(strQ);
        } else {
            if (l1Var.f262771d == null) {
                l1Var.f262771d = (WeImageView) view.findViewById(R.id.sj1);
            }
            WeImageView weImageView2 = l1Var.f262771d;
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(weImageView2, arrayList7.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue4 = ((Integer) arrayList7.get(0)).intValue();
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(Integer.valueOf(iIntValue4));
            Collections.reverse(arrayList8);
            ie0.a.d(weImageView2, arrayList8.toArray(), "com/tencent/mm/feature/appmsg/ui/item/RecordDetailBaseItemConvert", "checkChatBotView", "(Lcom/tencent/mm/autogen/viewbinding/RecordDetailListItemVB;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView2.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(weImageView2, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailBaseItemConvert", "checkChatBotView", "(Lcom/tencent/mm/autogen/viewbinding/RecordDetailListItemVB;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(weImageView2, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textViewB2 = l1Var.b();
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(textViewB2, arrayList9.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue5 = ((Integer) arrayList9.get(0)).intValue();
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(Integer.valueOf(iIntValue5));
            Collections.reverse(arrayList10);
            ie0.a.d(textViewB2, arrayList10.toArray(), "com/tencent/mm/feature/appmsg/ui/item/RecordDetailBaseItemConvert", "checkChatBotView", "(Lcom/tencent/mm/autogen/viewbinding/RecordDetailListItemVB;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textViewB2.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(textViewB2, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailBaseItemConvert", "checkChatBotView", "(Lcom/tencent/mm/autogen/viewbinding/RecordDetailListItemVB;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(textViewB2, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (l1Var.f262774g == null) {
            l1Var.f262774g = (FrameLayout) view.findViewById(R.id.cgz);
        }
        FrameLayout frameLayout = l1Var.f262774g;
        kotlin.jvm.internal.o.f(frameLayout, "getContentContainer(...)");
        n(frameLayout, item, i16, i17);
        if (l1Var.f262773f == null) {
            l1Var.f262773f = (FrameLayout) view.findViewById(R.id.tqe);
        }
        FrameLayout frameLayout2 = l1Var.f262773f;
        kotlin.jvm.internal.o.f(frameLayout2, "getQuoteContainer(...)");
        Context context = frameLayout2.getContext();
        xn4.c0 c0VarM = hVar.M();
        if (c0VarM == null) {
            ArrayList arrayList11 = new ArrayList();
            arrayList11.add(8);
            Collections.reverse(arrayList11);
            ie0.a.d(frameLayout2, arrayList11.toArray(), "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue6 = ((Integer) arrayList11.get(0)).intValue();
            ArrayList arrayList12 = new ArrayList();
            arrayList12.add(Integer.valueOf(iIntValue6));
            Collections.reverse(arrayList12);
            ie0.a.d(frameLayout2, arrayList12.toArray(), "com/tencent/mm/feature/appmsg/ui/item/RecordDetailBaseItemConvert", "onBindQuoteView", "(Landroid/widget/FrameLayout;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            frameLayout2.setVisibility(((Integer) arrayList12.get(0)).intValue());
            ie0.a.f(frameLayout2, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailBaseItemConvert", "onBindQuoteView", "(Landroid/widget/FrameLayout;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(frameLayout2, "com/tencent/mm/kt/CommonKt", "gone", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList13 = new ArrayList();
        arrayList13.add(0);
        Collections.reverse(arrayList13);
        ie0.a.d(frameLayout2, arrayList13.toArray(), "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue7 = ((Integer) arrayList13.get(0)).intValue();
        ArrayList arrayList14 = new ArrayList();
        arrayList14.add(Integer.valueOf(iIntValue7));
        Collections.reverse(arrayList14);
        ie0.a.d(frameLayout2, arrayList14.toArray(), "com/tencent/mm/feature/appmsg/ui/item/RecordDetailBaseItemConvert", "onBindQuoteView", "(Landroid/widget/FrameLayout;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        frameLayout2.setVisibility(((Integer) arrayList14.get(0)).intValue());
        ie0.a.f(frameLayout2, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailBaseItemConvert", "onBindQuoteView", "(Landroid/widget/FrameLayout;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.f(frameLayout2, "com/tencent/mm/kt/CommonKt", "visible", "(Landroid/view/View;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        kotlin.jvm.internal.o.d(context);
        RecordQuoteView recordQuoteView = new RecordQuoteView(context, null);
        frameLayout2.removeAllViews();
        frameLayout2.addView(recordQuoteView, -2, -2);
        k kVar2 = new k(c0VarM);
        boolean z18 = !wk5.n0.K(hVar.getString(hVar.f329097d + 4));
        boolean z19 = c0VarM.getType() == 43;
        l lVar = new l(item, this);
        hl.n1 n1Var = recordQuoteView.f62032d;
        TextView textView = n1Var.f262816d;
        View view2 = n1Var.f262813a;
        if (textView == null) {
            n1Var.f262816d = (TextView) view2.findViewById(R.id.tqk);
        }
        TextView textView2 = n1Var.f262816d;
        kotlin.jvm.internal.o.f(textView2, "getQuoteTitle(...)");
        kVar2.invoke(textView2);
        if (n1Var.f262815c == null) {
            n1Var.f262815c = (WeImageView) view2.findViewById(R.id.tqi);
        }
        WeImageView weImageView3 = n1Var.f262815c;
        Boolean boolValueOf2 = Boolean.valueOf(z19);
        ArrayList arrayList15 = new ArrayList();
        arrayList15.add(0);
        Collections.reverse(arrayList15);
        ie0.a.d(weImageView3, arrayList15.toArray(), "com/tencent/mm/kt/CommonKt", "visibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue8 = ((Integer) arrayList15.get(0)).intValue();
        ArrayList arrayList16 = new ArrayList();
        arrayList16.add(Integer.valueOf(iIntValue8));
        Collections.reverse(arrayList16);
        ie0.a.d(weImageView3, arrayList16.toArray(), "com/tencent/mm/feature/appmsg/ui/quote/RecordQuoteView", "update", "(Lcom/tencent/mm/feature/appmsg/ui/quote/RecordQuoteView$ViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        weImageView3.setVisibility(((Integer) arrayList16.get(0)).intValue());
        ie0.a.f(weImageView3, "com/tencent/mm/feature/appmsg/ui/quote/RecordQuoteView", "update", "(Lcom/tencent/mm/feature/appmsg/ui/quote/RecordQuoteView$ViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.f(weImageView3, "com/tencent/mm/kt/CommonKt", "visibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (((View) ah0.v.D(boolValueOf2, weImageView3)) == null) {
            ArrayList arrayList17 = new ArrayList();
            arrayList17.add(8);
            Collections.reverse(arrayList17);
            ie0.a.d(weImageView3, arrayList17.toArray(), "com/tencent/mm/kt/CommonKt", "visibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue9 = ((Integer) arrayList17.get(0)).intValue();
            ArrayList arrayList18 = new ArrayList();
            arrayList18.add(Integer.valueOf(iIntValue9));
            Collections.reverse(arrayList18);
            ie0.a.d(weImageView3, arrayList18.toArray(), "com/tencent/mm/feature/appmsg/ui/quote/RecordQuoteView", "update", "(Lcom/tencent/mm/feature/appmsg/ui/quote/RecordQuoteView$ViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView3.setVisibility(((Integer) arrayList18.get(0)).intValue());
            ie0.a.f(weImageView3, "com/tencent/mm/feature/appmsg/ui/quote/RecordQuoteView", "update", "(Lcom/tencent/mm/feature/appmsg/ui/quote/RecordQuoteView$ViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(weImageView3, "com/tencent/mm/kt/CommonKt", "visibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (n1Var.f262814b == null) {
            n1Var.f262814b = (FrameLayout) view2.findViewById(R.id.tqj);
        }
        FrameLayout frameLayout3 = n1Var.f262814b;
        Boolean boolValueOf3 = Boolean.valueOf(z18);
        ArrayList arrayList19 = new ArrayList();
        arrayList19.add(0);
        Collections.reverse(arrayList19);
        ie0.a.d(frameLayout3, arrayList19.toArray(), "com/tencent/mm/kt/CommonKt", "visibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int iIntValue10 = ((Integer) arrayList19.get(0)).intValue();
        ArrayList arrayList20 = new ArrayList();
        arrayList20.add(Integer.valueOf(iIntValue10));
        Collections.reverse(arrayList20);
        ie0.a.d(frameLayout3, arrayList20.toArray(), "com/tencent/mm/feature/appmsg/ui/quote/RecordQuoteView", "update", "(Lcom/tencent/mm/feature/appmsg/ui/quote/RecordQuoteView$ViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        frameLayout3.setVisibility(((Integer) arrayList20.get(0)).intValue());
        ie0.a.f(frameLayout3, "com/tencent/mm/feature/appmsg/ui/quote/RecordQuoteView", "update", "(Lcom/tencent/mm/feature/appmsg/ui/quote/RecordQuoteView$ViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.f(frameLayout3, "com/tencent/mm/kt/CommonKt", "visibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (((View) ah0.v.D(boolValueOf3, frameLayout3)) == null) {
            ArrayList arrayList21 = new ArrayList();
            arrayList21.add(8);
            Collections.reverse(arrayList21);
            ie0.a.d(frameLayout3, arrayList21.toArray(), "com/tencent/mm/kt/CommonKt", "visibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            int iIntValue11 = ((Integer) arrayList21.get(0)).intValue();
            ArrayList arrayList22 = new ArrayList();
            arrayList22.add(Integer.valueOf(iIntValue11));
            Collections.reverse(arrayList22);
            ie0.a.d(frameLayout3, arrayList22.toArray(), "com/tencent/mm/feature/appmsg/ui/quote/RecordQuoteView", "update", "(Lcom/tencent/mm/feature/appmsg/ui/quote/RecordQuoteView$ViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            frameLayout3.setVisibility(((Integer) arrayList22.get(0)).intValue());
            ie0.a.f(frameLayout3, "com/tencent/mm/feature/appmsg/ui/quote/RecordQuoteView", "update", "(Lcom/tencent/mm/feature/appmsg/ui/quote/RecordQuoteView$ViewModel;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ie0.a.f(frameLayout3, "com/tencent/mm/kt/CommonKt", "visibleIf", "(Landroid/view/View;Ljava/lang/Boolean;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (z18) {
            if (n1Var.f262817e == null) {
                n1Var.f262817e = (ImageView) view2.findViewById(R.id.tqg);
            }
            ImageView imageView = n1Var.f262817e;
            kotlin.jvm.internal.o.f(imageView, "getQuoteImage(...)");
            lVar.invoke(imageView);
        }
        recordQuoteView.setOnClickListener(new j(this, c0VarM, context));
        recordQuoteView.requestLayout();
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        FrameLayout frameLayout = (FrameLayout) holder.itemView.findViewById(R.id.cgz);
        kotlin.jvm.internal.o.f(frameLayout, "getContentContainer(...)");
        p(frameLayout, i16);
    }

    public abstract void n(FrameLayout frameLayout, rs.b bVar, int i16, int i17);

    public void o(View view, rs.b item) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
    }

    public abstract void p(FrameLayout frameLayout, int i16);
}
