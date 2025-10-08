package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.storage.GroupToolItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public class d3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final Context f61185d;

    /* renamed from: e */
    public final boolean f61186e;

    /* renamed from: f */
    public boolean f61187f = true;

    /* renamed from: g */
    public final List f61188g;

    /* renamed from: h */
    public final x2 f61189h;

    public d3(Context context, boolean z16, List list, x2 x2Var) {
        this.f61185d = context;
        this.f61186e = z16;
        this.f61188g = list;
        this.f61189h = x2Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f61188g.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        List list = this.f61188g;
        if (list == null || i16 < 0 || i16 >= list.size()) {
            return;
        }
        y2 y2Var = (y2) h3Var;
        GroupToolItem groupToolItem = (GroupToolItem) list.get(i16);
        View view = y2Var.f61627d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/chatroom/ui/GroupToolsManagereUI$ToolAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/chatroom/ui/GroupToolsManagereUI$ToolAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean z16 = this.f61186e;
        ImageView imageView = y2Var.f61630g;
        ImageView imageView2 = y2Var.f61629f;
        RelativeLayout relativeLayout = y2Var.f61633m;
        if (z16) {
            imageView2.setVisibility(8);
            imageView.setVisibility(0);
            relativeLayout.setVisibility(0);
        } else {
            imageView2.setVisibility(0);
            imageView.setVisibility(8);
            relativeLayout.setVisibility(4);
        }
        boolean zD0 = com.tencent.mm.sdk.platformtools.x8.D0(groupToolItem.f60756d, "roomaa@app.origin");
        TextView textView = y2Var.f61632i;
        ImageView imageView3 = y2Var.f61631h;
        if (zD0) {
            imageView3.setImageResource(R.drawable.bj5);
            textView.setText(R.string.az0);
        } else if (com.tencent.mm.sdk.platformtools.x8.D0(groupToolItem.f60756d, "roomlive@app.origin")) {
            imageView3.setImageDrawable(is4.a.i(this.f61185d, R.drawable.bj6));
            textView.setText(R.string.ty);
        } else {
            h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(groupToolItem.f60756d);
            if (b5VarDa == null) {
                ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).fa(groupToolItem.f60756d, new a3(this, y2Var));
            } else {
                v(y2Var, b5VarDa);
            }
        }
        if (this.f61187f) {
            View view2 = y2Var.f61627d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/chatroom/ui/GroupToolsManagereUI$ToolAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/chatroom/ui/GroupToolsManagereUI$ToolAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        } else {
            View view3 = y2Var.f61627d;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Float.valueOf(0.3f));
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/chatroom/ui/GroupToolsManagereUI$ToolAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/chatroom/ui/GroupToolsManagereUI$ToolAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        RelativeLayout relativeLayout2 = y2Var.f61628e;
        ((ViewGroup) relativeLayout2.getParent()).setTag(Boolean.valueOf(z16));
        relativeLayout2.setTag(groupToolItem);
        relativeLayout2.setOnClickListener(new b3(this, y2Var));
        if (z16) {
            relativeLayout.setOnLongClickListener(new c3(this, y2Var));
        } else {
            relativeLayout.setOnLongClickListener(null);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new y2(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.sq, viewGroup, false));
    }

    public final void v(y2 y2Var, h21.b5 b5Var) {
        vu0.a.b().h(b5Var != null ? b5Var.field_smallHeadURL : "", y2Var.f61631h, y2.f61626n);
        y2Var.f61632i.setText(b5Var != null ? b5Var.field_nickname : "");
    }
}
