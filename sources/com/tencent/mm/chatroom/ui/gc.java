package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class gc extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f61261d;

    /* renamed from: e, reason: collision with root package name */
    public final List f61262e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f61263f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f61264g;

    public gc(Context context, ArrayList arrayList, ArrayList arrayList2) {
        this.f61261d = context;
        this.f61263f = arrayList;
        this.f61264g = arrayList2;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f61262e.add(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n((String) it.next(), true));
        }
        Iterator it5 = this.f61264g.iterator();
        while (it5.hasNext()) {
            this.f61262e.add(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n((String) it5.next(), true));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f61262e).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        List list = this.f61262e;
        if (list == null || i16 < 0 || i16 >= ((ArrayList) list).size()) {
            return;
        }
        hc hcVar = (hc) h3Var;
        com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) ((ArrayList) list).get(i16);
        d3Var.getClass();
        View view = hcVar.f61281d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/chatroom/ui/WeworkRoomUpgradeResultUI$ChatroomAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/chatroom/ui/WeworkRoomUpgradeResultUI$ChatroomAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ManagerRoomByWeworkUI.L6(d3Var.h1(), hcVar.f61282e);
        boolean zContains = this.f61263f.contains(d3Var.h1());
        Context context = this.f61261d;
        TextView textView = hcVar.f61285h;
        TextView textView2 = hcVar.f61284g;
        TextView textView3 = hcVar.f61283f;
        if (zContains) {
            ManagerRoomByWeworkUI.O6(context, d3Var.h1(), textView2, textView, true);
            textView3.setVisibility(8);
        } else {
            ManagerRoomByWeworkUI.O6(context, d3Var.h1(), textView2, textView, false);
            textView3.setVisibility(0);
            textView3.setText(R.string.k4x);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new hc(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.d_e, viewGroup, false));
    }
}
