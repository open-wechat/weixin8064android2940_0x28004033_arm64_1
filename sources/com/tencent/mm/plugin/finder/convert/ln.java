package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.storage.v30;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.q04;

/* loaded from: classes2.dex */
public final class ln extends c75.r {

    /* renamed from: e */
    public final com.tencent.mm.plugin.finder.feed.qr f98285e;

    /* renamed from: f */
    public final float f98286f;

    public ln(com.tencent.mm.plugin.finder.feed.qr presenter) {
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f98285e = presenter;
        this.f98286f = 1.1666666f;
    }

    @Override // c75.r
    public int e() {
        return R.layout.akt;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String string;
        String str;
        String headUrl;
        Iterator it;
        int i18;
        int i19;
        FinderAuthInfo finderAuthInfo;
        wq4.mj mjVarB;
        sf2.i item = (sf2.i) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        v30 v30Var = item.f355402d.f120263b;
        if (v30Var == null) {
            return;
        }
        ImageView imageView = (ImageView) holder.n(R.id.mgh);
        TextView textView = (TextView) holder.n(R.id.mgu);
        TextView textView2 = (TextView) holder.n(R.id.mgt);
        TextView textView3 = (TextView) holder.n(R.id.mgf);
        View viewN = holder.n(R.id.mgs);
        kotlin.jvm.internal.o.d(imageView);
        int i26 = 0;
        imageView.setVisibility(0);
        int integer = v30Var.c().getInteger(8);
        String str2 = "";
        Context context = holder.f20431e;
        switch (integer) {
            case 1:
                imageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.icons_filled_me, context.getResources().getColor(R.color.BW_70)));
                break;
            case 2:
                imageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.icons_filled_location, context.getResources().getColor(R.color.BW_70)));
                break;
            case 3:
                imageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.finder_filled_fire, context.getResources().getColor(R.color.BW_70)));
                break;
            case 4:
                if (!com.tencent.mm.ui.oj.C() ? (string = v30Var.c().getString(6)) == null : (string = v30Var.c().getString(7)) == null) {
                    string = "";
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                    imageView.setVisibility(8);
                } else {
                    imageView.setVisibility(0);
                }
                q04 q04Var = new q04();
                char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
                q04Var.set(9, com.tencent.mm.sdk.platformtools.z2.b(string.getBytes()));
                q04Var.set(0, string);
                q04Var.set(1, string);
                String strK = j42.k.k(string);
                q04Var.set(46, strK);
                q04Var.set(47, strK);
                ((gj0.b) new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.l1(q04Var, f40.f119622f, null, null, 12, null))).c(imageView);
                break;
            case 5:
                imageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.finder_icons_filled_topic, context.getResources().getColor(R.color.BW_70)));
                break;
            case 6:
                imageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.finder_icons_filled_sight, context.getResources().getColor(R.color.BW_70)));
                break;
            case 7:
                imageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.finder_icons_filled_food, context.getResources().getColor(R.color.BW_70)));
                break;
            case 8:
            default:
                imageView.setVisibility(8);
                break;
            case 9:
                imageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.icons_filled_nearby, context.getResources().getColor(R.color.BW_70)));
                break;
        }
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String strD = v30Var.d();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strD));
        String string2 = v30Var.c().getString(5);
        if (string2 == null) {
            string2 = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            String string3 = v30Var.c().getString(5);
            if (string3 == null) {
                string3 = "";
            }
            textView2.setText(string3);
        }
        int i27 = 2;
        String string4 = v30Var.c().getString(2);
        if (string4 == null) {
            string4 = "";
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(string4)) {
            textView3.setVisibility(8);
        } else {
            textView3.setVisibility(0);
            String string5 = v30Var.c().getString(2);
            if (string5 == null) {
                string5 = "";
            }
            textView3.setText(string5);
        }
        if (!z16) {
            ArrayList arrayList = new ArrayList();
            arrayList.clear();
            View viewN2 = holder.n(R.id.mgn);
            kotlin.jvm.internal.o.f(viewN2, "getView(...)");
            arrayList.add(viewN2);
            View viewN3 = holder.n(R.id.mgo);
            kotlin.jvm.internal.o.f(viewN3, "getView(...)");
            arrayList.add(viewN3);
            View viewN4 = holder.n(R.id.mgp);
            kotlin.jvm.internal.o.f(viewN4, "getView(...)");
            arrayList.add(viewN4);
            int iB = (context.getResources().getDisplayMetrics().widthPixels - is4.a.b(context, 32)) / 3;
            int i28 = (int) (iB * this.f98286f);
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                View view = (View) it5.next();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = iB;
                layoutParams.height = i28;
                view.setLayoutParams(layoutParams);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMixLbsSectionFeedConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseMixFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/convert/FinderMixLbsSectionFeedConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseMixFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            Iterator it6 = arrayList.iterator();
            int i29 = 0;
            while (it6.hasNext()) {
                Object next = it6.next();
                int i36 = i29 + 1;
                if (i29 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                View view2 = (View) next;
                LinkedList linkedList = v30Var.f120538b;
                if (i29 >= linkedList.size()) {
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(8);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMixLbsSectionFeedConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseMixFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList3.get(i26)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/convert/FinderMixLbsSectionFeedConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseMixFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    i18 = i27;
                    str = str2;
                    it = it6;
                    i19 = i26;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    ThreadLocal threadLocal3 = je0.c.f279565a;
                    arrayList4.add(Integer.valueOf(i26));
                    Collections.reverse(arrayList4);
                    ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMixLbsSectionFeedConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseMixFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList4.get(i26)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/finder/convert/FinderMixLbsSectionFeedConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseMixFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    ImageView imageView2 = (ImageView) view2.findViewById(R.id.mgr);
                    ImageView imageView3 = (ImageView) view2.findViewById(R.id.mgj);
                    TextView textView4 = (TextView) view2.findViewById(R.id.mgq);
                    ImageView imageView4 = (ImageView) view2.findViewById(R.id.mgi);
                    Object obj = linkedList.get(i29);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    BaseFinderFeed baseFinderFeed = (BaseFinderFeed) obj;
                    q04 q04Var2 = (q04) ph5.n0.X(baseFinderFeed.getFeedObject().getMediaList());
                    imageView2.setImageResource(R.color.BW_97);
                    oe2.p1 p1Var = oe2.p1.f319052a;
                    str = str2;
                    if (q04Var2 != null) {
                        if (q04Var2.getInteger(i27) != 4) {
                            p1Var.e().c(new oe2.l1(q04Var2, f40.f119622f, null, null, 12, null), imageView2, p1Var.h(oe2.o1.f319025d));
                        } else if (com.tencent.mm.sdk.platformtools.x8.K0(q04Var2.getString(16))) {
                            p1Var.e().c(new oe2.l1(q04Var2, f40.f119622f, null, null, 12, null), imageView2, p1Var.h(oe2.o1.f319025d));
                        } else {
                            p1Var.e().c(new oe2.a4(q04Var2, f40.f119621e, null, 4, null), imageView2, p1Var.h(oe2.o1.f319025d));
                        }
                    }
                    FinderContact contact = baseFinderFeed.getFeedObject().getFeedObject().getContact();
                    imageView3.setImageResource(R.color.BW_97);
                    fj0.d dVarA = p1Var.a();
                    if (contact == null || (headUrl = contact.getHeadUrl()) == null) {
                        headUrl = str;
                    }
                    it = it6;
                    i18 = 2;
                    dVarA.c(new oe2.w(headUrl, null, 2, null), imageView3, p1Var.h(oe2.o1.f319029h));
                    CharSequence nickNameSpan = baseFinderFeed.getFeedObject().getNickNameSpan();
                    if (nickNameSpan == null) {
                        nickNameSpan = str;
                    }
                    textView4.setText(nickNameSpan);
                    kotlin.jvm.internal.o.d(imageView4);
                    i19 = 0;
                    if (contact != null && (mjVarB = b32.d.b(contact, false)) != null && (authInfo = b32.d.e(mjVarB)) != null) {
                        finderAuthInfo = authInfo;
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        pp2.la.a(b32.g1.f11555a, imageView4, finderAuthInfo, 0, 4, null);
                        view2.setOnClickListener(new jn(v30Var, i29, view2, baseFinderFeed, holder, this));
                    } else if (contact != null) {
                        FinderAuthInfo authInfo = contact.getAuthInfo();
                        finderAuthInfo = authInfo;
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        pp2.la.a(b32.g1.f11555a, imageView4, finderAuthInfo, 0, 4, null);
                        view2.setOnClickListener(new jn(v30Var, i29, view2, baseFinderFeed, holder, this));
                    } else {
                        finderAuthInfo = null;
                        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                        pp2.la.a(b32.g1.f11555a, imageView4, finderAuthInfo, 0, 4, null);
                        view2.setOnClickListener(new jn(v30Var, i29, view2, baseFinderFeed, holder, this));
                    }
                }
                str2 = str;
                i27 = i18;
                i26 = i19;
                i29 = i36;
                it6 = it;
            }
        }
        int i37 = i26;
        if (v30Var.a() == 0) {
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(viewN, arrayList5.toArray(), "com/tencent/mm/plugin/finder/convert/FinderMixLbsSectionFeedConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseMixFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList5.get(i37)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderMixLbsSectionFeedConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseMixFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        holder.n(R.id.mgg).setOnClickListener(new kn(v30Var, holder, this));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
