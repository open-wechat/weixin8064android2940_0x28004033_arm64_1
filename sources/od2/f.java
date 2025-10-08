package od2;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;
import wq4.by2;
import wq4.cy2;

/* loaded from: classes7.dex */
public final class f extends androidx.recyclerview.widget.c2 {

    /* renamed from: e, reason: collision with root package name */
    public di5.l f318106e;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f318105d = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public String f318107f = "";

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318105d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        String string;
        String string2;
        d holder = (d) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        View view = holder.f318063g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderGameLiveSearchAdapter", "initLines", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderGameLiveSearchAdapter$GameSelectItemHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/adapter/FinderGameLiveSearchAdapter", "initLines", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderGameLiveSearchAdapter$GameSelectItemHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (i16 == 0) {
            View view2 = holder.f318063g;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/adapter/FinderGameLiveSearchAdapter", "initLines", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderGameLiveSearchAdapter$GameSelectItemHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/adapter/FinderGameLiveSearchAdapter", "initLines", "(Lcom/tencent/mm/plugin/finder/live/view/adapter/FinderGameLiveSearchAdapter$GameSelectItemHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        Object obj = this.f318105d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        qd2.k kVar = (qd2.k) obj;
        holder.f318064h = kVar;
        by2 by2Var = (by2) kVar.f335596d.getCustom(1);
        if (by2Var == null || (string = by2Var.getString(1)) == null) {
            string = "";
        }
        SpannableString spannableString = new SpannableString(string);
        int I = wk5.n0.I(spannableString, this.f318107f, 0, false, 6, null);
        if (I > 0 && this.f318107f.length() + I <= spannableString.length()) {
            spannableString.setSpan(new ForegroundColorSpan(is4.a.d(holder.itemView.getContext(), R.color.f35342m)), I, this.f318107f.length() + I, 33);
        }
        holder.f318060d.setText(spannableString);
        cy2 cy2Var = kVar.f335596d;
        by2 by2Var2 = (by2) cy2Var.getCustom(1);
        holder.f318061e.setVisibility(by2Var2 != null && by2Var2.getInteger(10) == 1 ? 0 : 8);
        by2 by2Var3 = (by2) cy2Var.getCustom(1);
        String str = (by2Var3 == null || (string2 = by2Var3.getString(2)) == null) ? "" : string2;
        bv4.m mVarC = bv4.n0.c(v52.d5.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        v52.d5.M8((v52.d5) mVarC, str, holder.f318062f, null, 4, null);
        holder.itemView.setOnClickListener(new e(this, kVar));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.ajw, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new d(viewInflate);
    }
}
