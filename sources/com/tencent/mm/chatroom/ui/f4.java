package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class f4 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final Context f61229d;

    /* renamed from: e */
    public final List f61230e;

    /* renamed from: f */
    public final List f61231f;

    /* renamed from: g */
    public final HashMap f61232g;

    /* renamed from: i */
    public final h4 f61234i;

    /* renamed from: h */
    public int f61233h = 0;

    /* renamed from: m */
    public int f61235m = 0;

    /* renamed from: n */
    public int f61236n = 0;

    public f4(Context context, List list, HashMap map, List list2, h4 h4Var) {
        this.f61229d = context;
        this.f61230e = list;
        this.f61232g = map;
        this.f61231f = list2;
        this.f61234i = h4Var;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            map.put(((com.tencent.mm.storage.d3) it.next()).h1(), Boolean.FALSE);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f61230e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        List list = this.f61230e;
        list.size();
        if (list == null || i16 < 0 || i16 >= list.size()) {
            return;
        }
        i4 i4Var = (i4) h3Var;
        com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) list.get(i16);
        list.size();
        d3Var.getClass();
        View view = i4Var.f61291d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI$ChatroomAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/chatroom/ui/ManagerRoomByWeworkUI$ChatroomAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ManagerRoomByWeworkUI.L6(d3Var.h1(), i4Var.f61293f);
        ManagerRoomByWeworkUI.O6(this.f61229d, d3Var.h1(), i4Var.f61294g, i4Var.f61295h, false);
        Boolean bool = (Boolean) this.f61232g.get(d3Var.h1());
        CheckBox checkBox = i4Var.f61292e;
        checkBox.setEnabled(true);
        checkBox.setChecked(bool != null ? bool.booleanValue() : false);
        View view2 = i4Var.f61291d;
        view2.setTag(d3Var);
        view2.setOnClickListener(new e4(this));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new i4(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.sj, viewGroup, false));
    }
}
