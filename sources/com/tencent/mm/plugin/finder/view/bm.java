package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import wq4.jy2;
import wq4.qs3;

/* loaded from: classes.dex */
public final class bm extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f123890e;

    public bm(di5.l isLast) {
        kotlin.jvm.internal.o.g(isLast, "isLast");
        this.f123890e = isLast;
    }

    @Override // c75.r
    public int e() {
        return R.layout.arf;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        View view;
        int i18;
        int i19;
        gi item = (gi) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.ezm);
        View viewN = holder.n(R.id.ezl);
        View viewN2 = holder.n(R.id.ezj);
        TextView textView2 = (TextView) holder.n(R.id.ezk);
        qs3 qs3Var = (qs3) item.f124252d;
        String string = qs3Var.getString(0);
        if (string == null) {
            string = "";
        }
        textView.setText(string);
        int integer = qs3Var.getInteger(1);
        Context context = holder.f20431e;
        if (integer == 7 && item.f124253e) {
            jy2 jy2Var = (jy2) qs3Var.getCustom(2);
            int integer2 = jy2Var != null ? jy2Var.getInteger(1) : 0;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameTeamConditionBottomSheet", "current setting value: " + integer2, null);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            view = viewN2;
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/GameTeamConditionBottomSheet$GameTeamConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/FinderSingleSelectBottomSheet$ConditionData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/view/GameTeamConditionBottomSheet$GameTeamConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/FinderSingleSelectBottomSheet$ConditionData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            textView2.setVisibility(0);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String strValueOf = String.valueOf(integer2);
            Drawable drawableE = com.tencent.mm.ui.gk.e(context, R.raw.coin_icon, context.getResources().getColor(R.color.Link_100));
            drawableE.setBounds(0, 0, is4.a.f(context, R.dimen.f36506cn), is4.a.f(context, R.dimen.f36506cn));
            ((w90.e) xVar).getClass();
            LinkedList linkedList = com.tencent.mm.pluginsdk.ui.span.a0.f180718a;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "\u00a0");
            i18 = 1;
            spannableStringBuilder.setSpan(new y45.n(drawableE, 1), 0, 1, 17);
            spannableStringBuilder.append((CharSequence) "\u00a0");
            spannableStringBuilder.append((CharSequence) strValueOf);
            textView2.setText(spannableStringBuilder);
            i19 = 8;
        } else {
            view = viewN2;
            i18 = 1;
            textView2.setVisibility(8);
            if (item.f124253e) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                i19 = 8;
                ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/GameTeamConditionBottomSheet$GameTeamConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/FinderSingleSelectBottomSheet$ConditionData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/view/GameTeamConditionBottomSheet$GameTeamConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/FinderSingleSelectBottomSheet$ConditionData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                i19 = 8;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewN, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/GameTeamConditionBottomSheet$GameTeamConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/FinderSingleSelectBottomSheet$ConditionData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/view/GameTeamConditionBottomSheet$GameTeamConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/FinderSingleSelectBottomSheet$ConditionData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        if (qs3Var.getInteger(i18) == i18) {
            textView.setTextColor(context.getResources().getColor(R.color.f35836n5));
        } else {
            textView.setTextColor(context.getResources().getColor(R.color.FG_0));
        }
        if (((Boolean) this.f123890e.invoke(Integer.valueOf(i16))).booleanValue()) {
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/finder/view/GameTeamConditionBottomSheet$GameTeamConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/FinderSingleSelectBottomSheet$ConditionData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = view;
            view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/GameTeamConditionBottomSheet$GameTeamConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/FinderSingleSelectBottomSheet$ConditionData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = view;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(Integer.valueOf(i19));
        Collections.reverse(arrayList5);
        ie0.a.d(view3, arrayList5.toArray(), "com/tencent/mm/plugin/finder/view/GameTeamConditionBottomSheet$GameTeamConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/FinderSingleSelectBottomSheet$ConditionData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/view/GameTeamConditionBottomSheet$GameTeamConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/view/FinderSingleSelectBottomSheet$ConditionData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
