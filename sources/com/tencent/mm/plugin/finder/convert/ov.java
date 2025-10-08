package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.r82;

/* loaded from: classes2.dex */
public abstract class ov extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final xn f98521e;

    public ov(int i16, xn data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f98521e = data;
    }

    public static final void n(ov ovVar, Context context, gl.dd ddVar) {
        ovVar.getClass();
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(context);
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dqd, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        v1Var.B.addView(viewInflate, 0, new FrameLayout.LayoutParams(-1, (pgVarA.f196355b * 3) / 4));
        TextView textView = (TextView) v1Var.f198618f.findViewById(R.id.obc);
        kotlin.jvm.internal.o.d(textView);
        com.tencent.mm.ui.sj.a(textView);
        String str = ddVar.field_aggregateTitle;
        if (str == null || str.length() == 0) {
            int integer = ddVar.field_svrMention.getInteger(2);
            if (integer == 2) {
                Resources resources = textView.getContext().getResources();
                Object[] objArr = new Object[1];
                r82 r82Var = ddVar.field_aggregatedContacts;
                objArr[0] = Integer.valueOf(r82Var != null ? r82Var.getInteger(1) : 0);
                String string = resources.getString(R.string.mg6, objArr);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                spannableStringBuilder.append((CharSequence) " ");
                Drawable drawableE = com.tencent.mm.ui.gk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.raw.icons_good_detail_outlined, textView.getCurrentTextColor());
                drawableE.setBounds(0, 0, is4.a.b(textView.getContext(), 16), is4.a.b(textView.getContext(), 16));
                spannableStringBuilder.setSpan(new y45.m(drawableE, 2), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 17);
                spannableStringBuilder.append((CharSequence) textView.getContext().getResources().getString(R.string.mg7));
                textView.setText(new SpannableString(spannableStringBuilder));
            } else if (integer != 7) {
                Resources resources2 = textView.getContext().getResources();
                Object[] objArr2 = new Object[1];
                r82 r82Var2 = ddVar.field_aggregatedContacts;
                objArr2[0] = Integer.valueOf(r82Var2 != null ? r82Var2.getInteger(1) : 0);
                String string2 = resources2.getString(R.string.mg6, objArr2);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                textView.setText(string2);
            } else {
                Resources resources3 = textView.getContext().getResources();
                Object[] objArr3 = new Object[1];
                r82 r82Var3 = ddVar.field_aggregatedContacts;
                objArr3[0] = Integer.valueOf(r82Var3 != null ? r82Var3.getInteger(1) : 0);
                String string3 = resources3.getString(R.string.mg8, objArr3);
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(string3);
                spannableStringBuilder2.append((CharSequence) " ");
                Drawable drawableE2 = com.tencent.mm.ui.gk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.raw.icons_filled_channels_like_bold, textView.getCurrentTextColor());
                drawableE2.setBounds(0, 0, is4.a.b(textView.getContext(), 16), is4.a.b(textView.getContext(), 16));
                spannableStringBuilder2.setSpan(new y45.m(drawableE2, 2), spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 17);
                textView.setText(new SpannableString(spannableStringBuilder2));
            }
        } else {
            bv4.m mVarC = bv4.n0.c(pp2.w5.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            String field_aggregateTitle = ddVar.field_aggregateTitle;
            kotlin.jvm.internal.o.f(field_aggregateTitle, "field_aggregateTitle");
            textView.setText(pp2.w5.u5((pp2.w5) mVarC, field_aggregateTitle, (int) textView.getContext().getResources().getDimension(R.dimen.f36492cb), false, null, 0, null, 60, null));
        }
        v1Var.f198618f.findViewById(R.id.bys).setOnClickListener(new iv(v1Var));
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) viewInflate.findViewById(R.id.m6e);
        View viewFindViewById = viewInflate.findViewById(R.id.im7);
        ArrayList arrayList = new ArrayList();
        RecyclerView recyclerView = refreshLoadMoreLayout.getRecyclerView();
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.convert.FinderSupportAggregatedMsgConvert$showAggregatedMentionList$1$2
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                return new j();
            }
        }, arrayList, true);
        wxRecyclerAdapter.setHasStableIds(false);
        wxRecyclerAdapter.f20416o = new jv(arrayList, ovVar);
        recyclerView.setAdapter(wxRecyclerAdapter);
        View viewInflate2 = com.tencent.mm.ui.ad.b(context).inflate(R.layout.bs5, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        refreshLoadMoreLayout.setLoadMoreFooter(viewInflate2);
        refreshLoadMoreLayout.setEnableRefresh(false);
        refreshLoadMoreLayout.setEnableLoadMore(true);
        refreshLoadMoreLayout.setActionCallback(new lv(ovVar, context, ddVar, h0Var, arrayList, refreshLoadMoreLayout));
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderSupportAggregatedMsgConvert", "showAggregatedMentionList", "(Landroid/content/Context;Lcom/tencent/mm/autogen/table/LocalFinderMention;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/convert/FinderSupportAggregatedMsgConvert", "showAggregatedMentionList", "(Landroid/content/Context;Lcom/tencent/mm/autogen/table/LocalFinderMention;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        xn xnVar = ovVar.f98521e;
        new zo.a(xnVar.f99265a, xnVar.f99266b, np2.c.e(context), ddVar.field_svrMentionId, (com.tencent.mm.protobuf.g) h0Var.f292782d).j().K(new nv(h0Var, refreshLoadMoreLayout, viewFindViewById, context, v1Var, arrayList));
        v1Var.q();
    }

    /* renamed from: o */
    public void h(c75.s0 holder, sf2.g item, int i16, int i17, boolean z16, List list) {
        ImageView imageView;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        gl.dd ddVar = item.f355358d;
        if (ddVar.D0() && holder.n(R.id.knh) != null && holder.n(R.id.a_4) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderSupportAggregatedMsgConvert", "overlap " + ddVar.E0() + " content " + com.tencent.mm.sdk.platformtools.x8.G1(ddVar.field_content) + " id " + ddVar.field_id + " time " + ddVar.field_createTime, null);
            View viewN = holder.n(R.id.a_4);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderSupportAggregatedMsgConvert", "refreshAggregatedAvatar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderSupportAggregatedMsgConvert", "refreshAggregatedAvatar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewN2 = holder.n(R.id.knh);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderSupportAggregatedMsgConvert", "refreshAggregatedAvatar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderSupportAggregatedMsgConvert", "refreshAggregatedAvatar", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            r82 r82Var = ddVar.field_aggregatedContacts;
            if (r82Var != null) {
                int size = r82Var.getList(0).size();
                oe2.p1 p1Var = oe2.p1.f319052a;
                if (size > 0 && (imageView = (ImageView) holder.n(R.id.kng)) != null) {
                    imageView.setAdjustViewBounds(true);
                    imageView.setClipToOutline(true);
                    FinderContact finderContact = (FinderContact) r82Var.getList(0).get(0);
                    boolean z17 = finderContact != null && FinderMsgContract.f115902a.k(finderContact);
                    Context context = holder.f20431e;
                    if (z17) {
                        imageView.setOutlineProvider(new ev());
                        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.f36457bh);
                        imageView.setPadding(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
                        p1Var.a().c(new oe2.w(((FinderContact) r82Var.getList(0).get(0)).getHeadUrl(), null, 2, null), imageView, p1Var.h(oe2.o1.f319032n));
                    } else {
                        imageView.setOutlineProvider(new fv(holder));
                        int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.f36457bh);
                        imageView.setPadding(dimensionPixelOffset2, dimensionPixelOffset2, dimensionPixelOffset2, dimensionPixelOffset2);
                        p1Var.l().c(new oe2.w(((FinderContact) r82Var.getList(0).get(0)).getHeadUrl(), null, 2, null), imageView, p1Var.h(oe2.o1.f319033o));
                    }
                }
                if (r82Var.getList(0).size() > 1) {
                    fj0.d dVarL = p1Var.l();
                    oe2.w wVar = new oe2.w(((FinderContact) r82Var.getList(0).get(1)).getHeadUrl(), null, 2, null);
                    View viewN3 = holder.n(R.id.knf);
                    kotlin.jvm.internal.o.f(viewN3, "getView(...)");
                    dVarL.c(wVar, (ImageView) viewN3, p1Var.h(oe2.o1.f319033o));
                }
            }
        }
        View viewN4 = holder.n(R.id.f40853rk2);
        if (viewN4 == null) {
            return;
        }
        View viewN5 = holder.n(R.id.knh);
        if (!ddVar.D0()) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderSupportAggregatedMsgConvert", "refreshExpandAggregatedBtn", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN4.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderSupportAggregatedMsgConvert", "refreshExpandAggregatedBtn", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(viewN4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/convert/FinderSupportAggregatedMsgConvert", "refreshExpandAggregatedBtn", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewN4, "com/tencent/mm/plugin/finder/convert/FinderSupportAggregatedMsgConvert", "refreshExpandAggregatedBtn", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderMsg;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN4.setOnClickListener(new gv(this, holder, item));
        viewN5.setOnClickListener(new hv(this, holder, item));
    }
}
