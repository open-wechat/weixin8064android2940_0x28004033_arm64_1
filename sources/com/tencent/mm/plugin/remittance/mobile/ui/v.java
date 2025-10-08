package com.tencent.mm.plugin.remittance.mobile.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.xm3;

/* loaded from: classes10.dex */
public class v extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f147415d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f147416e;

    /* renamed from: f, reason: collision with root package name */
    public final List f147417f;

    /* renamed from: g, reason: collision with root package name */
    public final int f147418g;

    /* renamed from: h, reason: collision with root package name */
    public final int f147419h;

    /* renamed from: i, reason: collision with root package name */
    public final int f147420i;

    /* renamed from: m, reason: collision with root package name */
    public final x f147421m;

    public v(Context context, boolean z16, List list, x xVar) {
        this.f147416e = context;
        this.f147415d = z16;
        this.f147417f = list;
        this.f147421m = xVar;
        this.f147418g = context.getResources().getColor(R.color.f35557fa);
        this.f147419h = context.getResources().getColor(R.color.BW_0_Alpha_0_5);
        this.f147420i = context.getResources().getColor(R.color.BW_0_Alpha_0_3);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        boolean z16 = this.f147415d;
        List list = this.f147417f;
        return z16 ? list.size() : list.size() + 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return (!this.f147415d && i16 == getItemCount() - 1) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        if (!(h3Var instanceof y)) {
            r rVar = (r) h3Var;
            if (this.f147415d) {
                View view = rVar.f147401d;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitHistoryRecodUI$HistoryRecordAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitHistoryRecodUI$HistoryRecordAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            View view2 = rVar.f147401d;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitHistoryRecodUI$HistoryRecordAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitHistoryRecodUI$HistoryRecordAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        List list = this.f147417f;
        if (list == null || i16 < 0 || i16 >= list.size()) {
            return;
        }
        y yVar = (y) h3Var;
        xm3 xm3Var = (xm3) list.get(i16);
        int i17 = xm3Var.f414475i;
        View view3 = yVar.f147433d;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitHistoryRecodUI$HistoryRecordAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/remittance/mobile/ui/MobileRemitHistoryRecodUI$HistoryRecordAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        yVar.f147434e.post(new s(this, yVar, xm3Var));
        String str = xm3Var.f414473g;
        TextView textView = yVar.f147437h;
        textView.setText(str);
        int i18 = xm3Var.f414475i;
        TextView textView2 = yVar.f147438i;
        TextView textView3 = yVar.f147436g;
        TextView textView4 = yVar.f147435f;
        if (i18 == 0) {
            int i19 = this.f147418g;
            textView4.setTextColor(i19);
            textView3.setTextColor(i19);
            textView.setTextColor(this.f147419h);
            textView2.setVisibility(8);
        } else {
            int i26 = this.f147420i;
            textView4.setTextColor(i26);
            textView3.setTextColor(i26);
            textView.setTextColor(i26);
            textView2.setVisibility(0);
        }
        View view4 = yVar.f147433d;
        view4.setTag(xm3Var);
        view4.setOnClickListener(new t(this));
        view4.setOnLongClickListener(new u(this));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return i16 == 0 ? new y(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.f45326c25, viewGroup, false)) : new r(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.c26, viewGroup, false));
    }
}
