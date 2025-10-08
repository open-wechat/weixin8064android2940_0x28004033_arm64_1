package com.tencent.mm.ui.chatting.component;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public class pa extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f187923d;

    /* renamed from: e, reason: collision with root package name */
    public final List f187924e;

    /* renamed from: f, reason: collision with root package name */
    public final ha f187925f;

    public pa(Context context, List list, ha haVar) {
        this.f187923d = context;
        this.f187924e = list;
        this.f187925f = haVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f187924e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        List list = this.f187924e;
        if (list == null || i16 < 0 || i16 >= list.size()) {
            return;
        }
        ja jaVar = (ja) h3Var;
        rm.c cVar = (rm.c) list.get(i16);
        View view = jaVar.f187595d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/GroupTodoComponent$ToDoAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/component/GroupTodoComponent$ToDoAdapter", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean zE0 = cVar.E0();
        Context context = this.f187923d;
        ImageView imageView = jaVar.f187597f;
        TextView textView = jaVar.f187598g;
        if (zE0) {
            imageView.setImageResource(R.drawable.f37975bh1);
            textView.setText(context.getString(R.string.ayn));
        } else {
            h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(cVar.field_username);
            if (b5VarDa == null) {
                ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).fa(cVar.field_username, new la(this, jaVar, cVar));
                if (!com.tencent.mm.sdk.platformtools.x8.K0(cVar.field_title)) {
                    String str = cVar.field_title;
                    if (str == null) {
                        str = "";
                    }
                    textView.setText(str);
                }
            } else {
                vu0.a.b().h(b5VarDa.field_smallHeadURL, imageView, ja.f187594n);
                String str2 = cVar.field_title;
                String str3 = b5VarDa.field_nickname;
                if (str2 == null) {
                    str2 = str3;
                }
                textView.setText(str2);
            }
        }
        RelativeLayout relativeLayout = jaVar.f187596e;
        if (i16 == 0) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
            if (layoutParams.leftMargin == 0) {
                layoutParams.leftMargin = is4.a.b(context, 2);
                relativeLayout.setLayoutParams(layoutParams);
            }
        } else {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
            if (layoutParams2.leftMargin != 0) {
                layoutParams2.leftMargin = 0;
                relativeLayout.setLayoutParams(layoutParams2);
            }
        }
        int i17 = cVar.field_state;
        RelativeLayout relativeLayout2 = jaVar.f187600i;
        RelativeLayout relativeLayout3 = jaVar.f187599h;
        if (i17 == 0) {
            relativeLayout3.setVisibility(8);
            if (cVar.field_nreply > 0) {
                relativeLayout2.setVisibility(0);
                jaVar.f187601m.setText("" + cVar.field_nreply);
            } else {
                relativeLayout2.setVisibility(8);
            }
        } else if (i17 == 1) {
            relativeLayout3.setVisibility(0);
            relativeLayout2.setVisibility(8);
            relativeLayout3.setTag(cVar);
            relativeLayout3.setOnClickListener(new ma(this, jaVar));
        }
        relativeLayout.setTag(cVar);
        relativeLayout.setOnClickListener(new na(this, jaVar));
        relativeLayout.setOnLongClickListener(new oa(this, jaVar));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new ja(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.f44545tb, viewGroup, false));
    }
}
