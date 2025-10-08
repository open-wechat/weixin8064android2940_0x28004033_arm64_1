package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import wq4.e54;
import wq4.g54;

/* loaded from: classes.dex */
public final class ys extends ws {

    /* renamed from: f, reason: collision with root package name */
    public final boolean f99342f;

    /* renamed from: g, reason: collision with root package name */
    public final int f99343g;

    public ys(boolean z16) {
        int i16;
        this.f99342f = z16;
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        boolean z17 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i17 = pgVarA.f196354a;
        if (!z17 && i17 > (i16 = pgVarA.f196355b)) {
            i17 = i16;
        }
        this.f99343g = i17;
    }

    @Override // c75.r
    public int e() {
        return R.layout.b7n;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        nj2.e eVar;
        TextView textView;
        int i18;
        LinkedList linkedList;
        nj2.e item = (nj2.e) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.f41436fz0);
        TextView textView2 = (TextView) holder.itemView.findViewById(R.id.f42771lb4);
        TextView textView3 = (TextView) holder.itemView.findViewById(R.id.f42769lb2);
        View viewFindViewById = holder.itemView.findViewById(R.id.qxa);
        e54 e54Var = item.f311863d;
        if (e54Var.f397941n == 26) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            eVar = item;
            textView = textView3;
            i18 = 0;
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileTingSonglistPatchItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/profile/ting/FinderTingSongListItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/convert/FinderProfileTingSonglistPatchItemConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/profile/ting/FinderTingSongListItem;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            eVar = item;
            textView = textView3;
            i18 = 0;
        }
        Context context = holder.f20431e;
        int dimension = (this.f99343g - ((int) context.getResources().getDimension(R.dimen.f36536dg))) / 2;
        if (dimension > 0) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = dimension;
            layoutParams.height = dimension;
            imageView.setLayoutParams(layoutParams);
        }
        kotlin.jvm.internal.o.d(imageView);
        g54 g54Var = e54Var.G;
        String str = (g54Var == null || (linkedList = g54Var.f399633e) == null) ? null : (String) ph5.n0.X(linkedList);
        if (((str == null || str.length() == 0) ? 1 : i18) != 0 && (str = e54Var.f397938h) == null) {
            str = "";
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.e().c(new oe2.z3(str, f40.f119621e), imageView, p1Var.h(oe2.o1.f319025d));
        }
        textView2.setText(e54Var.f397935e);
        int i19 = e54Var.f397947t;
        if (i19 > 0) {
            String string = context.getString(R.string.f07);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String str2 = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i19)}, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            textView.setText(str2);
        } else {
            textView.setVisibility(8);
        }
        View viewFindViewById2 = holder.itemView.findViewById(R.id.q09);
        if (this.f99342f) {
            int i26 = e54Var.f397944q;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i18));
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileTingSonglistPatchItemConvert", "setPlayInfoLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/profile/ting/FinderTingSongListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(i18)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/convert/FinderProfileTingSonglistPatchItemConvert", "setPlayInfoLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/profile/ting/FinderTingSongListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((WeImageView) holder.itemView.findViewById(R.id.q08)).setImageResource(R.drawable.cl7);
            TextView textView4 = (TextView) holder.itemView.findViewById(R.id.q07);
            if (textView4 != null) {
                textView4.setText(n(i26));
            }
        } else {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileTingSonglistPatchItemConvert", "setPlayInfoLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/profile/ting/FinderTingSongListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList3.get(i18)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/convert/FinderProfileTingSonglistPatchItemConvert", "setPlayInfoLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/profile/ting/FinderTingSongListItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(holder.itemView, "song_sheet_content");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(holder.itemView, new xs(holder, eVar));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(holder.itemView, 40, 25496);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
