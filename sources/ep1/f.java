package ep1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public final class f extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final Context f222735d;

    /* renamed from: e */
    public List f222736e;

    /* renamed from: f */
    public a f222737f;

    /* renamed from: g */
    public b f222738g;

    public f(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f222735d = context;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        List list = this.f222736e;
        kotlin.jvm.internal.o.d(list);
        return list.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        c viewHolder = (c) h3Var;
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        List list = this.f222736e;
        if (list == null || i16 < 0 || i16 >= list.size()) {
            return;
        }
        List list2 = this.f222736e;
        kotlin.jvm.internal.o.d(list2);
        hx2.a aVar = (hx2.a) list2.get(i16);
        Context context = this.f222735d;
        int iB = is4.a.b(context, 12);
        int iB2 = is4.a.b(context, 64);
        View view = viewHolder.f222713d;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
        List list3 = this.f222736e;
        kotlin.jvm.internal.o.d(list3);
        if (i16 == list3.size() - 1) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = iB2;
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = iB;
        }
        view.setLayoutParams(layoutParams2);
        String string = context.getString(R.string.fc5, " ");
        kotlin.jvm.internal.o.f(string, "getString(...)");
        hx2.b bVar = (hx2.b) aVar.N.get(1);
        Long lValueOf = bVar != null ? Long.valueOf(bVar.f265587d * 1000) : null;
        String strR = lValueOf != null ? com.tencent.mm.wallet_core.ui.r1.r(string, lValueOf.longValue()) : null;
        View view2 = viewHolder.f222713d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/collect/model/AAGroupSolitatireEntranceInfoAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/collect/model/AAGroupSolitatireEntranceInfoAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/collect/model/AAGroupSolitatireEntranceInfoAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/collect/model/AAGroupSolitatireEntranceInfoAdapter$NormalViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setOnClickListener(new d(this, aVar));
        viewHolder.f222714e.setText(aVar.H);
        viewHolder.f222715f.setText(strR);
        viewHolder.f222716g.setText(context.getString(R.string.ga4, Integer.valueOf(iz0.o.h(aVar).size())));
        String string2 = viewHolder.f222717h.getText().toString();
        com.tencent.mm.wallet_core.ui.r1.y0(viewHolder.f222717h, string2, 0, string2.length(), new com.tencent.mm.wallet_core.ui.a0((com.tencent.mm.wallet_core.ui.z) new e(this, aVar), true), this.f222735d);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        kotlin.jvm.internal.o.g(viewGroup, "viewGroup");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.a1, viewGroup, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new c(viewInflate);
    }
}
