package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class qj extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.view.m9 f98663e;

    /* renamed from: f, reason: collision with root package name */
    public final int f98664f;

    public qj(com.tencent.mm.plugin.finder.view.m9 controller, int i16) {
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f98663e = controller;
        this.f98664f = i16;
    }

    @Override // c75.r
    public int e() {
        return this.f98664f;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        holder.itemView.setOnClickListener(new nj(this, holder));
        ConstraintLayout.LayoutParams layoutParamsB = this.f98663e.b();
        if (layoutParamsB != null) {
            holder.n(R.id.f43475o70).getLayoutParams().height = ((ViewGroup.MarginLayoutParams) layoutParamsB).height;
            holder.n(R.id.f43475o70).getLayoutParams().width = ((ViewGroup.MarginLayoutParams) layoutParamsB).width;
            holder.itemView.requestLayout();
        }
        ImageView imageView = (ImageView) holder.n(R.id.e_e);
        TextView textView = (TextView) holder.n(R.id.fuv);
        if (textView != null) {
            textView.setOnClickListener(new oj(imageView));
        }
        if (imageView != null) {
            imageView.setOnClickListener(new pj(holder));
        }
    }

    public void n(c75.s0 holder, BaseFinderFeed item, int i16, int i17, boolean z16, List list) {
        int i18;
        FinderAuthInfo finderAuthInfo;
        wq4.mj mjVarA;
        FinderAuthInfo finderAuthInfoE;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ImageView imageView = (ImageView) holder.n(R.id.e_e);
        TextView textView = (TextView) holder.n(R.id.fuv);
        TextView textView2 = (TextView) holder.n(R.id.i1g);
        com.tencent.mm.plugin.finder.view.m9 m9Var = this.f98663e;
        if (m9Var.a() == 1) {
            imageView.setVisibility(0);
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarA = p1Var.a();
            b32.s1 contact = item.getContact();
            String avatarUrl = contact != null ? contact.getAvatarUrl() : null;
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            dVarA.c(new oe2.w(avatarUrl == null ? "" : avatarUrl, null, 2, null), imageView, p1Var.h(oe2.o1.f319029h));
            if (textView != null) {
                textView.setVisibility(0);
                textView.setText(item.getFeedObject().getNickNameSpan());
                com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
            }
            ImageView imageView2 = (ImageView) holder.n(R.id.f40027a85);
            if (imageView2 != null) {
                b32.s1 contact2 = item.getContact();
                if (contact2 == null || (mjVarA = b32.d.a(contact2, false)) == null || (finderAuthInfoE = b32.d.e(mjVarA)) == null) {
                    b32.s1 contact3 = item.getContact();
                    finderAuthInfo = contact3 != null ? contact3.field_authInfo : null;
                } else {
                    finderAuthInfo = finderAuthInfoE;
                }
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                pp2.la.a(b32.g1.f11555a, imageView2, finderAuthInfo, 0, 4, null);
            }
            i18 = 8;
        } else {
            i18 = 8;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView3 = (ImageView) holder.n(R.id.f40027a85);
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
        }
        View viewN = holder.n(R.id.eig);
        if (viewN != null) {
            int likeCount = item.getFeedObject().getLikeCount();
            int i19 = (!m9Var.c() || likeCount <= 0) ? i18 : 0;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i19));
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFoldedConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFoldedConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (m9Var.c() && likeCount > 0) {
                String strG = com.tencent.mm.plugin.finder.assist.w2.g(2, likeCount);
                com.tencent.mm.ui.oj.o0(textView2.getPaint(), 0.8f);
                textView2.setText(strG);
            }
        }
        TextView textView3 = (TextView) holder.n(R.id.ebv);
        if (textView3 != null) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(item.getFeedObject().getDescription())) {
                textView3.setText("");
            } else {
                textView3.setVisibility(0);
                textView3.setText(item.getFeedObject().getDescriptionSpan());
            }
        }
    }
}
