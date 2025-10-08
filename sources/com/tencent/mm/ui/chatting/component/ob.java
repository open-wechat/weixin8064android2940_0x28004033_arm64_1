package com.tencent.mm.ui.chatting.component;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.storage.GroupToolItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public class ob extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f187893d;

    /* renamed from: e, reason: collision with root package name */
    public final List f187894e;

    /* renamed from: f, reason: collision with root package name */
    public final ib f187895f;

    public ob(Context context, List list, ib ibVar) {
        this.f187893d = context;
        this.f187894e = list;
        this.f187895f = ibVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f187894e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        List list = this.f187894e;
        if (list == null || i16 < 0 || i16 >= list.size()) {
            return;
        }
        jb jbVar = (jb) h3Var;
        GroupToolItem groupToolItem = (GroupToolItem) list.get(i16);
        View view = jbVar.f187603d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/GroupToolsComponet$ToolAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/component/GroupToolsComponet$ToolAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean zD0 = com.tencent.mm.sdk.platformtools.x8.D0(groupToolItem.f60756d, "roomaa@app.origin");
        TextView textView = jbVar.f187605f;
        ImageView imageView = jbVar.f187604e;
        if (zD0) {
            imageView.setImageResource(R.drawable.f38642bj5);
            textView.setText(R.string.ftd);
        } else if (com.tencent.mm.sdk.platformtools.x8.D0(groupToolItem.f60756d, "roomlive@app.origin")) {
            imageView.setImageDrawable(is4.a.i(this.f187893d, R.drawable.bj6));
            textView.setText(R.string.f46372ty);
        } else {
            h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(groupToolItem.f60756d);
            if (b5VarDa == null) {
                ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).fa(groupToolItem.f60756d, new mb(this, jbVar));
            } else {
                v(jbVar, b5VarDa);
            }
        }
        View view2 = jbVar.f187603d;
        view2.setTag(groupToolItem);
        view2.setOnClickListener(new nb(this));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new jb(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.f44553tj, viewGroup, false));
    }

    public final void v(jb jbVar, h21.b5 b5Var) {
        vu0.a.b().h(b5Var != null ? b5Var.field_smallHeadURL : "", jbVar.f187604e, jb.f187602g);
        jbVar.f187605f.setText(b5Var != null ? b5Var.field_nickname : "");
    }
}
