package com.tencent.mm.plugin.emoji.ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.button.WeButton;
import com.tencent.wxmm.v2helper;
import gf5.f7;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes10.dex */
public final class j4 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final androidx.lifecycle.o f92625e;

    /* renamed from: f, reason: collision with root package name */
    public final int f92626f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f92627g;

    /* renamed from: h, reason: collision with root package name */
    public final String f92628h;

    /* renamed from: i, reason: collision with root package name */
    public final int f92629i;

    /* renamed from: m, reason: collision with root package name */
    public final int f92630m;

    /* renamed from: n, reason: collision with root package name */
    public final di5.l f92631n;

    /* renamed from: o, reason: collision with root package name */
    public final di5.l f92632o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f92633p;

    public j4(androidx.lifecycle.o lifecycle, int i16, boolean z16, String sdkRequestID, int i17, int i18, di5.l onClicked, di5.l setActivityCallback, boolean z17) {
        kotlin.jvm.internal.o.g(lifecycle, "lifecycle");
        kotlin.jvm.internal.o.g(sdkRequestID, "sdkRequestID");
        kotlin.jvm.internal.o.g(onClicked, "onClicked");
        kotlin.jvm.internal.o.g(setActivityCallback, "setActivityCallback");
        this.f92625e = lifecycle;
        this.f92626f = i16;
        this.f92627g = z16;
        this.f92628h = sdkRequestID;
        this.f92629i = i17;
        this.f92630m = i18;
        this.f92631n = onClicked;
        this.f92632o = setActivityCallback;
        this.f92633p = z17;
    }

    @Override // c75.r
    public int e() {
        return !this.f92627g ? R.layout.dby : R.layout.agf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v20 */
    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        int i18;
        bq.a0 item = (bq.a0) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        f7 f7Var = ((sf2.n) item).f355479d;
        pt1.i iVar = new pt1.i(f7Var);
        if (f7Var == null ? false : ru1.k.b(f7Var.f239852d)) {
            if (ru1.k.a()) {
                iVar.c(7);
            } else {
                iVar.c(3);
            }
        }
        com.tencent.mm.plugin.emoji.model.p pVar = com.tencent.mm.plugin.emoji.model.q.f92199c;
        iVar.b(pVar.b(), null, pVar.a(f7Var.f239852d));
        mu1.b0 b0Var = new mu1.b0();
        Context context = holder.f20431e;
        b0Var.f306980c = context;
        b0Var.f306983f = this.f92626f;
        b0Var.f306984g = 0L;
        b0Var.f306985h = "";
        ru1.e eVar = ru1.e.f349658a;
        boolean z17 = this.f92627g;
        if (z17) {
            View itemView = holder.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            View viewFindViewById = itemView.findViewById(R.id.hib);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            View viewFindViewById2 = itemView.findViewById(R.id.hhb);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            View viewFindViewById3 = itemView.findViewById(R.id.hhr);
            kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
            View viewFindViewById4 = itemView.findViewById(R.id.hiq);
            kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
            Drawable drawableB = eVar.b(0, is4.a.d(context, R.color.BW_0_Alpha_0_0_5), 0.0f, 0.0f, 0.0f, 0.0f);
            ((TextView) viewFindViewById4).setText(f7Var.f239854f);
            vu0.a aVarB = vu0.a.b();
            String str = f7Var.f239853e;
            aVarB.h(str, (ImageView) viewFindViewById3, cu1.f.b(f7Var.f239852d, str));
            viewFindViewById2.setBackgroundResource(R.drawable.f38115q6);
            viewFindViewById.setBackground(drawableB);
            holder.itemView.setOnClickListener(new f4(this, item));
            return;
        }
        View itemView2 = holder.itemView;
        kotlin.jvm.internal.o.f(itemView2, "itemView");
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        e4 e4Var = new e4(itemView2, context, holder.getAdapterPosition(), this.f92626f, iVar, null, true, false, null, this.f92628h, this.f92629i, this.f92630m, this.f92633p, v2helper.EMethodEhanceHeadsetEC, null);
        e4Var.f92541n = new h4(b0Var, e4Var, this);
        if (!new ArrayList().isEmpty()) {
            e4Var.e();
            i18 = 0;
        } else {
            boolean z18 = e4Var.f92539i;
            pt1.i iVar2 = e4Var.f92538h;
            if (z18) {
                iVar2.f330611j = true;
                iVar2.f330609h = true;
                i18 = 0;
                iVar2.f330610i = false;
            } else {
                i18 = 0;
            }
            iVar2.f330610i = e4Var.f92540m;
            f7 f7Var2 = iVar2.f330604c;
            if (f7Var2 != null) {
                e4Var.f92546s.setText(f7Var2.f239854f);
                Object[] objArr = {Integer.valueOf(f7Var2.E)};
                Context context2 = e4Var.f92535e;
                e4Var.f92547t.setText(context2.getString(R.string.d7s, objArr));
                e4Var.f92548u.post(new b4(e4Var, f7Var2));
                e4Var.E.setText(context2.getString(R.string.d7q, eVar.c(f7Var2.S.f398187e)));
                e4Var.D.setText(context2.getString(R.string.d7q, eVar.c(f7Var2.S.f398186d)));
                LinearLayout linearLayout = e4Var.F;
                boolean z19 = e4Var.f92545r;
                if (z19) {
                    linearLayout.setVisibility(i18 == true ? 1 : 0);
                } else {
                    linearLayout.setVisibility(8);
                }
                e4Var.e();
                c4 c4Var = new c4(e4Var);
                WeButton weButton = e4Var.f92550w;
                weButton.setOnClickListener(c4Var);
                e4Var.f92552y.setOnClickListener(new d4(e4Var));
                String str2 = e4Var.f92542o;
                if ((str2.length() > 0 ? true : i18 == true ? 1 : 0) != false) {
                    kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
                    View view = e4Var.f92534d;
                    aVar.pe(view, "finder_profile_emoticon_cell");
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).xd(view, 40, 10, i18);
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(weButton, "finder_profile_emoticon_cell_add");
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).xd(weButton, 8, 10, i18);
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    if (!(str2.length() != 0 ? i18 == true ? 1 : 0 : true)) {
                        String ProductID = f7Var2.f239852d;
                        kotlin.jvm.internal.o.f(ProductID, "ProductID");
                        map.put("pid", ProductID);
                        map.put("emoticon_type", 2);
                        map.put("emoticon_enter_scene", Integer.valueOf(e4Var.f92544q));
                        map.put("pos_id", Integer.valueOf(e4Var.f92536f));
                        map.put("emoticon_sessionid", str2);
                        map.put("emoticon_user_type", z19 ? "1" : "2");
                        map.put("enter_isred", Integer.valueOf(e4Var.f92543p));
                        map2.put("page_id", 50090);
                        map2.put("page_name", "FinderProfileEmoticonTab");
                        map.put("cur_page", map2);
                    }
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(view, map);
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(weButton, map);
                }
            }
        }
        holder.itemView.setOnClickListener(new i4(this, item));
        if (z17) {
            View view2 = e4Var.f92549v;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/emoji/model/EmotionSummaryData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(i18)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/emoji/model/EmotionSummaryData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = e4Var.f92549v;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i18));
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/emoji/model/EmotionSummaryData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(i18)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/emoji/model/EmotionSummaryData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
