package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.k91;

/* loaded from: classes.dex */
public final class va extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ Context f113408d;

    /* renamed from: e */
    public final /* synthetic */ jb f113409e;

    public va(Context context, jb jbVar) {
        this.f113408d = context;
        this.f113409e = jbVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f113409e.L.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) throws Resources.NotFoundException {
        int i17;
        oh5.f0 f0Var;
        int i18;
        ra holder = (ra) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        jb jbVar = this.f113409e;
        Object obj = jbVar.L.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        k91 k91Var = (k91) obj;
        int integer = k91Var.getInteger(2);
        View view = holder.f113024i;
        if (integer == jbVar.M) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            i17 = 0;
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$RoleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$RoleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setOnClickListener(new ta(this.f113408d, jbVar));
            i18 = 8;
        } else {
            i17 = 0;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$RoleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$RoleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setOnClickListener(null);
            holder.f113020e.setText(k91Var.getString(0));
            String strK1 = md2.k4.f304092a.k1(k91Var.getInteger(2));
            if (!(strK1.length() > 0)) {
                strK1 = null;
            }
            TextView textView = holder.f113021f;
            if (strK1 != null) {
                textView.setVisibility(0);
                textView.setText(strK1);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                i18 = 8;
                textView.setVisibility(8);
            } else {
                i18 = 8;
            }
            int integer2 = k91Var.getInteger(2);
            oe2.p1 p1Var = oe2.p1.f319052a;
            ImageView imageView = holder.f113023h;
            if (integer2 == 3) {
                fj0.d dVarA = p1Var.a();
                oe2.w wVar = new oe2.w(k91Var.getString(1), null, 2, null);
                kotlin.jvm.internal.o.f(imageView, "<get-avatatView>(...)");
                dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
            } else {
                fj0.d dVarL = p1Var.l();
                oe2.w wVar2 = new oe2.w(k91Var.getString(1), null, 2, null);
                kotlin.jvm.internal.o.f(imageView, "<get-avatatView>(...)");
                dVarL.c(wVar2, imageView, p1Var.h(oe2.o1.f319033o));
            }
            View view2 = holder.f113022g;
            int i19 = k91Var.getInteger(2) == jbVar.R ? 0 : i18;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Integer.valueOf(i19));
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$RoleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$RoleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            holder.f113019d.setOnClickListener(new ua(jbVar, k91Var, this));
        }
        View view3 = holder.f113025m;
        int i26 = i17;
        int i27 = i16 == getItemCount() - 1 ? i18 : i26;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Integer.valueOf(i27));
        Collections.reverse(arrayList4);
        ie0.a.d(view3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$RoleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList4.get(i26)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$mAdapter$2$1", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveChooseRolePanel$RoleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f113408d).inflate(R.layout.dqz, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new ra(viewInflate);
    }
}
