package od2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.a40;
import wq4.a70;
import wq4.wf5;

/* loaded from: classes3.dex */
public final class t2 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final Context f318570d;

    /* renamed from: e */
    public final String f318571e;

    /* renamed from: f */
    public a70 f318572f;

    /* renamed from: g */
    public final oh5.g f318573g;

    /* renamed from: h */
    public int f318574h;

    /* renamed from: i */
    public di5.q f318575i;

    public t2(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f318570d = context;
        this.f318571e = "FinderLiveCustomGiftEditAdapter";
        this.f318573g = oh5.h.a(r2.f318514d);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return v().size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        String string;
        String string2;
        wf5 wf5Var;
        q2 holder = (q2) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        a40 a40Var = (i16 < 0 || i16 >= v().size()) ? null : (a40) v().get(i16);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this);
        sb6.append(" getView position:");
        sb6.append(i16);
        sb6.append(", curPos:");
        sb6.append(this.f318574h);
        sb6.append(", componentValue:");
        String str = "";
        sb6.append(ah0.b0.g(a40Var == null ? "" : a40Var));
        com.tencent.mm.sdk.platformtools.m2.j(this.f318571e, sb6.toString(), null);
        if (a40Var == null || (wf5Var = (wf5) a40Var.getCustom(4)) == null || (string = wf5Var.getString(0)) == null) {
            string = "";
        }
        ((gj0.b) new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.z3(string, f40.f119622f))).c(holder.f318479f);
        if (a40Var != null && (string2 = a40Var.getString(1)) != null) {
            str = string2;
        }
        TextView textView = holder.f318480g;
        textView.setText(str);
        if (str.length() == 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        float f16 = a40Var != null ? a40Var.getFloat(2) : 0.0f;
        if (f16 > 0.0f) {
            View view = holder.f318481h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCustomGiftEditAdapter$FinderLiveCustomGiftItemHolder", "setEditPrice", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCustomGiftEditAdapter$FinderLiveCustomGiftItemHolder", "setEditPrice", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            holder.f318482i.setText(String.valueOf((int) f16));
        } else {
            View view2 = holder.f318481h;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCustomGiftEditAdapter$FinderLiveCustomGiftItemHolder", "setEditPrice", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveCustomGiftEditAdapter$FinderLiveCustomGiftItemHolder", "setEditPrice", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        int i17 = this.f318574h;
        View view3 = holder.f318478e;
        if (i16 == i17) {
            view3.setBackgroundResource(R.drawable.ayy);
        } else {
            view3.setBackgroundResource(0);
        }
        holder.itemView.setOnClickListener(new s2(this, i16, holder));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f318570d).inflate(R.layout.apw, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new q2(viewInflate);
    }

    public final LinkedList v() {
        return (LinkedList) ((oh5.n) this.f318573g).getValue();
    }
}
