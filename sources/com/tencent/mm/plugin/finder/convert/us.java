package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.wxmm.v2helper;
import gf5.fz;
import gf5.vc0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import wq4.f54;
import wq4.h54;
import wq4.l54;

/* loaded from: classes2.dex */
public class us extends ws {

    /* renamed from: f, reason: collision with root package name */
    public final boolean f99032f;

    /* renamed from: g, reason: collision with root package name */
    public View f99033g;

    public us(boolean z16) {
        this.f99032f = z16;
    }

    public static final void o(us usVar, View view, nj2.c cVar) {
        usVar.getClass();
        vc0 vc0Var = vc0.TingScene_FinderProfileAudio;
        fz fzVarD = nj2.d.a(cVar.f311859d).d();
        bv4.m mVarC = bv4.n0.c(vj.d8.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        vj.d8 d8Var = (vj.d8) mVarC;
        Context context = view.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        kotlin.jvm.internal.o.d(fzVarD);
        vj.d8.F7(d8Var, (MMActivity) context, vc0Var, fzVarD, null, 0, 0, view, null, null, v2helper.EMethodSetSendToNetworkOn, null);
    }

    @Override // c75.r
    public int e() {
        return R.layout.b7j;
    }

    @Override // c75.r
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public void h(c75.s0 holder, nj2.c item, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        ProgressBar progressBar;
        int i18;
        WeImageView weImageView;
        String str;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.f41436fz0);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.l_x);
        TextView textView2 = (TextView) holder.itemView.findViewById(R.id.l_o);
        LinearLayout linearLayout = (LinearLayout) holder.itemView.findViewById(R.id.l_v);
        TextView textView3 = (TextView) holder.itemView.findViewById(R.id.l_w);
        WeImageView weImageView2 = (WeImageView) holder.itemView.findViewById(R.id.l_p);
        ProgressBar progressBar2 = (ProgressBar) holder.itemView.findViewById(R.id.l_y);
        View viewFindViewById = holder.itemView.findViewById(R.id.jyc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f99033g = viewFindViewById;
        View viewFindViewById2 = holder.itemView.findViewById(R.id.f42411k01);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        l54 l54Var = item.f311859d;
        String str2 = l54Var.f403775u;
        kotlin.jvm.internal.o.d(imageView);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.e().c(new oe2.z3(str2, f40.f119622f), imageView, p1Var.h(oe2.o1.f319035q));
        }
        View viewFindViewById3 = holder.itemView.findViewById(R.id.qnw);
        if (viewFindViewById3 == null) {
            weImageView = weImageView2;
            progressBar = progressBar2;
            i18 = 0;
        } else if (this.f99032f) {
            progressBar = progressBar2;
            i18 = 0;
            f54 f54Var = l54Var.f403764g;
            int i19 = f54Var != null ? f54Var.f398790i : 0;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            weImageView = weImageView2;
            ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileTingAudioPatchItemConvert", "setSelfScenePlayInfoLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/profile/ting/FinderTingAudioListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/convert/FinderProfileTingAudioPatchItemConvert", "setSelfScenePlayInfoLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/profile/ting/FinderTingAudioListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((WeImageView) holder.itemView.findViewById(R.id.q08)).setImageResource(R.drawable.cl7);
            TextView textView4 = (TextView) holder.itemView.findViewById(R.id.q07);
            if (textView4 != null) {
                textView4.setText(n(i19));
            }
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            progressBar = progressBar2;
            i18 = 0;
            ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileTingAudioPatchItemConvert", "setSelfScenePlayInfoLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/profile/ting/FinderTingAudioListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/convert/FinderProfileTingAudioPatchItemConvert", "setSelfScenePlayInfoLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/profile/ting/FinderTingAudioListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView = weImageView2;
        }
        WeImageView weImageView3 = (WeImageView) holder.itemView.findViewById(R.id.qnv);
        if (weImageView3 != null) {
            weImageView3.setImageResource(((pa0.q1) ((vj.d8) bv4.n0.c(vj.d8.class))).ga() ? R.raw.star_heavy : R.raw.icons_outlined_listen_later_medium);
            View viewFindViewById4 = holder.itemView.findViewById(R.id.tbl);
            com.tencent.mm.ui.tools.l6.a(weImageView3);
            weImageView3.setVisibility(i18);
            weImageView3.setOnClickListener(new rs(this, holder, item));
            viewFindViewById4.setOnClickListener(new ss(this, holder, item));
        }
        textView.setText(l54Var.f403773s);
        int i26 = (l54Var.f403776v / 1000) / 60;
        Context context = holder.f20431e;
        if (i26 > 0) {
            String string = context.getResources().getString(R.string.f8c);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf((l54Var.f403776v / 1000) / 60)}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
        } else {
            String string2 = context.getResources().getString(R.string.f8d);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            str = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(l54Var.f403776v / 1000)}, 1));
            kotlin.jvm.internal.o.f(str, "format(...)");
        }
        textView2.setText(str);
        if (linearLayout != null) {
            h54 h54Var = l54Var.B;
            int i27 = h54Var != null ? h54Var.f400554r : i18;
            if (i27 != 0) {
                linearLayout.setVisibility(i18);
                textView2.setVisibility(8);
                if (i27 == 1) {
                    textView3.setText(context.getResources().getString(R.string.ey9));
                    textView3.setTextColor(context.getResources().getColor(R.color.FG_1));
                    weImageView.setVisibility(8);
                    progressBar.setVisibility(i18);
                } else if (i27 != 2) {
                    linearLayout.setVisibility(8);
                } else {
                    textView3.setText(context.getResources().getString(R.string.ey8));
                    textView3.setTextColor(context.getResources().getColor(R.color.f35389aj));
                    weImageView.setVisibility(i18);
                    progressBar.setVisibility(8);
                }
            } else {
                linearLayout.setVisibility(8);
                textView2.setVisibility(i18);
            }
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(holder.itemView, "audio_content");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(holder.itemView, new ts(holder, item));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(holder.itemView, 40, 25496);
    }
}
