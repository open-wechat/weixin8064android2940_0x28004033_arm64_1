package com.tencent.mm.plugin.finder.convert;

import android.text.SpannableString;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FinderTimelineMoreFeedExposeStruct;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public class yj extends c75.r {

    /* renamed from: f, reason: collision with root package name */
    public static final SparseArray f99328f;

    /* renamed from: e, reason: collision with root package name */
    public final int f99329e;

    static {
        new wj(null);
        f99328f = new SparseArray();
    }

    public yj(int i16) {
        this.f99329e = i16;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f43952t;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.a2 item = (sf2.a2) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        SparseArray sparseArray = f99328f;
        Integer numValueOf = Integer.valueOf(i16);
        int i18 = this.f99329e;
        sparseArray.put(i18, numValueOf);
        SpannableString spannableString = item.f355247f;
        int i19 = item.f355248g;
        if (i19 != 1) {
            if (i19 == 2) {
                View viewN = holder.n(R.id.f43046mh2);
                View viewN2 = holder.n(R.id.e0g);
                holder.q(R.id.e0g, spannableString);
                if (viewN2 != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(viewN2, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderHistoryDividerConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderHistoryDivider;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewN2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewN2, "com/tencent/mm/plugin/finder/convert/FinderHistoryDividerConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/model/FinderHistoryDivider;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                viewN.setOnClickListener(new xj(this, holder));
                return;
            }
            return;
        }
        holder.s(R.id.f43046mh2, 8);
        holder.s(R.id.e0g, 0);
        holder.q(R.id.e0g, spannableString);
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        int iJg = ((fk2.f3) bv4.n0.c(fk2.f3.class)).Jg(i18);
        f3Var.getClass();
        FinderTimelineMoreFeedExposeStruct finderTimelineMoreFeedExposeStruct = new FinderTimelineMoreFeedExposeStruct();
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        finderTimelineMoreFeedExposeStruct.f55082d = finderTimelineMoreFeedExposeStruct.b("sessionid", strYa, true);
        finderTimelineMoreFeedExposeStruct.f55083e = 2;
        finderTimelineMoreFeedExposeStruct.f55084f = 1;
        finderTimelineMoreFeedExposeStruct.f55085g = 0;
        finderTimelineMoreFeedExposeStruct.f55086h = iJg;
        finderTimelineMoreFeedExposeStruct.k();
        f3Var.Dg(finderTimelineMoreFeedExposeStruct);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        ((TextView) holder.n(R.id.e0h)).setText(holder.f20431e.getString(R.string.f8b, a20.f118939a.c1(4, "")));
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode()) {
            ((TextView) holder.n(R.id.e0h)).setVisibility(8);
        } else {
            ((TextView) holder.n(R.id.e0h)).setVisibility(0);
        }
    }
}
