package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.thanksbutton.FinderThanksButton;
import com.tencent.mm.plugin.finder.view.FinderInteractionLabelGroupView;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.a81;
import wq4.i86;
import wq4.l61;
import wq4.md2;
import wq4.p61;
import wq4.rd2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class hg extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f97944e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.a f97945f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.a f97946g;

    /* renamed from: h, reason: collision with root package name */
    public final di5.l f97947h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.a f97948i;

    public hg(boolean z16, di5.a getFinderObj, di5.a isSelfLike, di5.l selfLikeClick, di5.a onRefresh) {
        kotlin.jvm.internal.o.g(getFinderObj, "getFinderObj");
        kotlin.jvm.internal.o.g(isSelfLike, "isSelfLike");
        kotlin.jvm.internal.o.g(selfLikeClick, "selfLikeClick");
        kotlin.jvm.internal.o.g(onRefresh, "onRefresh");
        this.f97944e = z16;
        this.f97945f = getFinderObj;
        this.f97946g = isSelfLike;
        this.f97947h = selfLikeClick;
        this.f97948i = onRefresh;
    }

    @Override // c75.r
    public int e() {
        return R.layout.b8v;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.e1 item = (sf2.e1) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        if (!(list == null || list.isEmpty())) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.o.b(it.next(), 1)) {
                    o(item, holder, i16);
                }
            }
            return;
        }
        TextView textView = (TextView) holder.n(R.id.ein);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        bv4.m mVarC = bv4.n0.c(dz0.pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        dz0.pa paVar = (dz0.pa) mVarC;
        a81 a81Var = item.f355321d;
        String strQ4 = dz0.pa.q4(paVar, a81Var.getString(5), a81Var.getString(0), false, 4, null);
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(holder.f20431e, strQ4));
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        FlexboxLayout.LayoutParams layoutParams2 = layoutParams instanceof FlexboxLayout.LayoutParams ? (FlexboxLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.f25823i = (int) textView.getPaint().measureText(j42.q0.e(textView.getText().toString(), 4));
        }
        ImageView imageView = (ImageView) holder.n(R.id.eii);
        if (kotlin.jvm.internal.o.b(a81Var.getString(5), nt0.w1.s())) {
            x05.a.a(imageView, nt0.w1.s());
        } else {
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarL = p1Var.l();
            oe2.w wVar = new oe2.w(a81Var.getString(1), null, 2, null);
            kotlin.jvm.internal.o.d(imageView);
            dVarL.c(wVar, imageView, p1Var.h(oe2.o1.f319033o));
        }
        n(item, holder, i16);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    public final void n(sf2.e1 e1Var, c75.s0 s0Var, int i16) {
        String string;
        rd2 rd2Var;
        md2 md2Var;
        i86 i86Var = e1Var.f355326i;
        a81 a81Var = e1Var.f355321d;
        if (i86Var != null) {
            View viewN = s0Var.n(R.id.i1t);
            if (viewN != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewN2 = s0Var.n(R.id.prb);
            if (viewN2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewN3 = s0Var.n(R.id.t4g);
            if (viewN3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewN3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewN3, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                FinderMsgContract.p(FinderMsgContract.f115902a, viewN3, e1Var.f355326i, "like_panel_red_envelope_banner", e1Var.f355322e, 1, null, 32, null);
            }
        } else if (this.f97944e && kotlin.jvm.internal.o.b(a81Var.getString(5), nt0.w1.s())) {
            if (((Boolean) this.f97946g.invoke()).booleanValue()) {
                View viewN4 = s0Var.n(R.id.f42562kn0);
                if (viewN4 != null) {
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal4 = je0.c.f279565a;
                    arrayList4.add(8);
                    Collections.reverse(arrayList4);
                    ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                    ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewN5 = s0Var.n(R.id.mkw);
                if (viewN5 != null) {
                    ArrayList arrayList5 = new ArrayList();
                    ThreadLocal threadLocal5 = je0.c.f279565a;
                    arrayList5.add(0);
                    Collections.reverse(arrayList5);
                    ie0.a.d(viewN5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                    ie0.a.f(viewN5, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewN6 = s0Var.n(R.id.i1t);
                if (viewN6 != null) {
                    ArrayList arrayList6 = new ArrayList();
                    ThreadLocal threadLocal6 = je0.c.f279565a;
                    arrayList6.add(0);
                    Collections.reverse(arrayList6);
                    ie0.a.d(viewN6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                    ie0.a.f(viewN6, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewN7 = s0Var.n(R.id.prb);
                if (viewN7 != null) {
                    ArrayList arrayList7 = new ArrayList();
                    ThreadLocal threadLocal7 = je0.c.f279565a;
                    arrayList7.add(8);
                    Collections.reverse(arrayList7);
                    ie0.a.d(viewN7, arrayList7.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                    ie0.a.f(viewN7, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewN8 = s0Var.n(R.id.f41028ec3);
                if (viewN8 != null) {
                    viewN8.setOnClickListener(new dg(this, e1Var, s0Var, i16));
                }
            } else {
                View viewN9 = s0Var.n(R.id.i1t);
                if (viewN9 != null) {
                    ArrayList arrayList8 = new ArrayList();
                    ThreadLocal threadLocal8 = je0.c.f279565a;
                    arrayList8.add(8);
                    Collections.reverse(arrayList8);
                    ie0.a.d(viewN9, arrayList8.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN9.setVisibility(((Integer) arrayList8.get(0)).intValue());
                    ie0.a.f(viewN9, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewN10 = s0Var.n(R.id.prb);
                if (viewN10 != null) {
                    ArrayList arrayList9 = new ArrayList();
                    ThreadLocal threadLocal9 = je0.c.f279565a;
                    arrayList9.add(0);
                    Collections.reverse(arrayList9);
                    ie0.a.d(viewN10, arrayList9.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN10.setVisibility(((Integer) arrayList9.get(0)).intValue());
                    ie0.a.f(viewN10, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View viewN11 = s0Var.n(R.id.prb);
                if (viewN11 != null) {
                    viewN11.setOnClickListener(new eg(this, e1Var, s0Var, i16));
                }
                TextView textView = (TextView) s0Var.n(R.id.pra);
                if (textView != null) {
                    textView.setText(s0Var.f20431e.getString(R.string.f3o));
                }
                WeImageView weImageView = (WeImageView) s0Var.n(R.id.prc);
                pp2.w5 w5Var = (pp2.w5) bv4.n0.c(pp2.w5.class);
                kotlin.jvm.internal.o.d(weImageView);
                pp2.t5 t5Var = new pp2.t5();
                t5Var.f329584a = (FinderObject) this.f97945f.invoke();
                jk2.m0 m0Var = (jk2.m0) w5Var;
                m0Var.getClass();
                FinderObject finderObject = t5Var.f329584a;
                if (finderObject != null) {
                    weImageView.setLayerPaint(null);
                    weImageView.setIconColor(weImageView.getContext().getResources().getColor(R.color.f35954qk));
                    m0Var.vb(finderObject);
                    zd2 object_extend = finderObject.getObject_extend();
                    if (object_extend == null || (rd2Var = (rd2) object_extend.getCustom(27)) == null || (md2Var = (md2) rd2Var.getCustom(0)) == null || (string = md2Var.getString(1)) == null) {
                        string = "";
                    }
                    if (string.length() > 0) {
                        weImageView.setImageDrawable(null);
                        m0Var.Ma(string, false, new jk2.l(weImageView, m0Var, t5Var));
                    } else {
                        weImageView.setImageDrawable(fv4.a.e(weImageView.getContext().getResources(), R.raw.icon_outlined_awesome, 0.0f));
                    }
                }
                this.f97948i.invoke();
            }
            View viewN12 = s0Var.n(R.id.t4g);
            if (viewN12 != null) {
                ArrayList arrayList10 = new ArrayList();
                ThreadLocal threadLocal10 = je0.c.f279565a;
                arrayList10.add(8);
                Collections.reverse(arrayList10);
                ie0.a.d(viewN12, arrayList10.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN12.setVisibility(((Integer) arrayList10.get(0)).intValue());
                ie0.a.f(viewN12, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View viewN13 = s0Var.n(R.id.f42562kn0);
            if (viewN13 != null) {
                ArrayList arrayList11 = new ArrayList();
                ThreadLocal threadLocal11 = je0.c.f279565a;
                arrayList11.add(0);
                Collections.reverse(arrayList11);
                ie0.a.d(viewN13, arrayList11.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN13.setVisibility(((Integer) arrayList11.get(0)).intValue());
                ie0.a.f(viewN13, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewN14 = s0Var.n(R.id.mkw);
            if (viewN14 != null) {
                ArrayList arrayList12 = new ArrayList();
                ThreadLocal threadLocal12 = je0.c.f279565a;
                arrayList12.add(8);
                Collections.reverse(arrayList12);
                ie0.a.d(viewN14, arrayList12.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN14.setVisibility(((Integer) arrayList12.get(0)).intValue());
                ie0.a.f(viewN14, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewN15 = s0Var.n(R.id.i1t);
            if (viewN15 != null) {
                ArrayList arrayList13 = new ArrayList();
                ThreadLocal threadLocal13 = je0.c.f279565a;
                arrayList13.add(0);
                Collections.reverse(arrayList13);
                ie0.a.d(viewN15, arrayList13.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN15.setVisibility(((Integer) arrayList13.get(0)).intValue());
                ie0.a.f(viewN15, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewN16 = s0Var.n(R.id.prb);
            if (viewN16 != null) {
                ArrayList arrayList14 = new ArrayList();
                ThreadLocal threadLocal14 = je0.c.f279565a;
                arrayList14.add(8);
                Collections.reverse(arrayList14);
                ie0.a.d(viewN16, arrayList14.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN16.setVisibility(((Integer) arrayList14.get(0)).intValue());
                ie0.a.f(viewN16, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewN17 = s0Var.n(R.id.f41028ec3);
            if (viewN17 != null) {
                ArrayList arrayList15 = new ArrayList();
                ThreadLocal threadLocal15 = je0.c.f279565a;
                arrayList15.add(8);
                Collections.reverse(arrayList15);
                ie0.a.d(viewN17, arrayList15.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN17.setVisibility(((Integer) arrayList15.get(0)).intValue());
                ie0.a.f(viewN17, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewN18 = s0Var.n(R.id.t4g);
            if (viewN18 != null) {
                ArrayList arrayList16 = new ArrayList();
                ThreadLocal threadLocal16 = je0.c.f279565a;
                arrayList16.add(8);
                Collections.reverse(arrayList16);
                ie0.a.d(viewN18, arrayList16.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN18.setVisibility(((Integer) arrayList16.get(0)).intValue());
                ie0.a.f(viewN18, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        WeImageView weImageView2 = (WeImageView) s0Var.n(R.id.frp);
        if (weImageView2 != null) {
            l61 l61Var = (l61) a81Var.getCustom(19);
            int i17 = l61Var != null && l61Var.getInteger(0) == 1 ? 0 : 8;
            ArrayList arrayList17 = new ArrayList();
            ThreadLocal threadLocal17 = je0.c.f279565a;
            arrayList17.add(Integer.valueOf(i17));
            Collections.reverse(arrayList17);
            ie0.a.d(weImageView2, arrayList17.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView2.setVisibility(((Integer) arrayList17.get(0)).intValue());
            ie0.a.f(weImageView2, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "refresh", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        boolean zB = kotlin.jvm.internal.o.b(a81Var.getString(5), nt0.w1.s());
        LinkedList list = a81Var.getList(18);
        kotlin.jvm.internal.o.f(list, "getInteraction_label_list(...)");
        ArrayList arrayList18 = new ArrayList();
        for (Object obj : list) {
            int integer = ((p61) obj).getInteger(1);
            com.tencent.mm.plugin.finder.assist.c3 c3Var = com.tencent.mm.plugin.finder.assist.c3.f96574e;
            if (integer == 1) {
                arrayList18.add(obj);
            }
        }
        FinderInteractionLabelGroupView finderInteractionLabelGroupView = (FinderInteractionLabelGroupView) s0Var.n(R.id.e5y);
        if (finderInteractionLabelGroupView != null) {
            int i18 = !zB && (arrayList18.isEmpty() ^ true) ? 0 : 8;
            ArrayList arrayList19 = new ArrayList();
            ThreadLocal threadLocal18 = je0.c.f279565a;
            arrayList19.add(Integer.valueOf(i18));
            Collections.reverse(arrayList19);
            ie0.a.d(finderInteractionLabelGroupView, arrayList19.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "updateInteractionLabelGroup", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            finderInteractionLabelGroupView.setVisibility(((Integer) arrayList19.get(0)).intValue());
            ie0.a.f(finderInteractionLabelGroupView, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "updateInteractionLabelGroup", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (finderInteractionLabelGroupView.getVisibility() == 0) {
                finderInteractionLabelGroupView.a(arrayList18);
            }
        }
        LinkedList list2 = a81Var.getList(18);
        kotlin.jvm.internal.o.f(list2, "getInteraction_label_list(...)");
        ArrayList arrayList20 = new ArrayList();
        for (Object obj2 : list2) {
            int integer2 = ((p61) obj2).getInteger(1);
            com.tencent.mm.plugin.finder.assist.c3 c3Var2 = com.tencent.mm.plugin.finder.assist.c3.f96574e;
            if (integer2 == 2) {
                arrayList20.add(obj2);
            }
        }
        FinderInteractionLabelGroupView finderInteractionLabelGroupView2 = (FinderInteractionLabelGroupView) s0Var.n(R.id.rdn);
        if (finderInteractionLabelGroupView2 != null) {
            int i19 = !zB && (arrayList20.isEmpty() ^ true) ? 0 : 8;
            ArrayList arrayList21 = new ArrayList();
            ThreadLocal threadLocal19 = je0.c.f279565a;
            arrayList21.add(Integer.valueOf(i19));
            Collections.reverse(arrayList21);
            ie0.a.d(finderInteractionLabelGroupView2, arrayList21.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "updateInteractionLabelGroup", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            finderInteractionLabelGroupView2.setVisibility(((Integer) arrayList21.get(0)).intValue());
            ie0.a.f(finderInteractionLabelGroupView2, "com/tencent/mm/plugin/finder/convert/FinderFeedLikeConvert", "updateInteractionLabelGroup", "(Lcom/tencent/mm/plugin/finder/model/FinderFeedLike;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (finderInteractionLabelGroupView2.getVisibility() == 0) {
                finderInteractionLabelGroupView2.a(arrayList20);
            }
        }
        o(e1Var, s0Var, i16);
        View itemView = s0Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        com.tencent.mm.plugin.finder.assist.o3 o3Var = com.tencent.mm.plugin.finder.assist.o3.f96956f;
        p(itemView, e1Var, s0Var, o3Var, x61.r0.CTRL_INDEX, 0);
        View viewN19 = s0Var.n(R.id.eii);
        kotlin.jvm.internal.o.f(viewN19, "getView(...)");
        p(viewN19, e1Var, s0Var, o3Var, 8, 1);
        View viewN20 = s0Var.n(R.id.ein);
        kotlin.jvm.internal.o.f(viewN20, "getView(...)");
        p(viewN20, e1Var, s0Var, o3Var, 8, 2);
    }

    public final void o(sf2.e1 item, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderThanksButton finderThanksButton = (FinderThanksButton) holder.n(R.id.o5q);
        if (finderThanksButton == null) {
            return;
        }
        a81 a81Var = item.f355321d;
        boolean zB = kotlin.jvm.internal.o.b(a81Var.getString(5), nt0.w1.s());
        Integer numA = hl2.o.a();
        int iIntValue = numA != null ? numA.intValue() : a81Var.getInteger(16);
        a20 a20Var = a20.f118939a;
        finderThanksButton.setVisibility((zB || !(((Number) ((o32.g) ((oh5.n) a20.R9).getValue()).p()).intValue() == 1 || iIntValue == 1 || iIntValue == 2)) ? 8 : 0);
        if (finderThanksButton.getVisibility() == 8) {
            return;
        }
        String string = a81Var.getString(5);
        if (string == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderFeedLikeConvert", "likeObj.wxUsername is null", null);
            return;
        }
        long jY = ah0.v.Y(item.f355322e);
        boolean z16 = a81Var.getInteger(15) == 1;
        FinderThanksButton.F(finderThanksButton, jY, string, z16, 2, new hl2.n(iIntValue, i16, null, null, null, Float.valueOf(12.0f), null, null, null, null, com.tencent.mm.plugin.appbrand.jsapi.r6.CTRL_INDEX, null), null, null, 0, null, null, 992, null);
        finderThanksButton.setListener(new fg(holder));
        p(finderThanksButton, item, holder, com.tencent.mm.plugin.finder.assist.o3.f96955e, 8, z16 ? 4 : 3);
    }

    public final void p(View view, sf2.e1 e1Var, c75.s0 s0Var, com.tencent.mm.plugin.finder.assist.o3 o3Var, int i16, int i17) {
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(view, "profile_feed_like_tabulation");
        ((kq1.a) aVar.ae(view, i16, 25496)).da(view, new gg(this, e1Var, s0Var, o3Var, i17));
    }
}
