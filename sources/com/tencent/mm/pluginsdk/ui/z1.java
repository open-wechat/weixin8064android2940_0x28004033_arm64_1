package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class z1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiSelectContactView f181645d;

    public z1(MultiSelectContactView multiSelectContactView) {
        this.f181645d = multiSelectContactView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f181645d.f179493e.size() + 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return i16 == getItemCount() - 1 ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        f2 f2Var = (f2) h3Var;
        if (getItemViewType(i16) != 1) {
            String str = (String) this.f181645d.f179493e.get(i16);
            View view = f2Var.itemView;
            View viewFindViewById = view.findViewById(R.id.jbx);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/MultiSelectContactView$ContactAdapter", "onBindViewHolder", "(Lcom/tencent/mm/pluginsdk/ui/MultiSelectContactView$ContactHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/pluginsdk/ui/MultiSelectContactView$ContactAdapter", "onBindViewHolder", "(Lcom/tencent/mm/pluginsdk/ui/MultiSelectContactView$ContactHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((d90.j1) bv4.n0.c(d90.j1.class)).getClass();
            com.tencent.mm.feature.avatar.w wVar = (com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class));
            ImageView imageView = f2Var.f180404d;
            wVar.aa(imageView, str);
            ((d90.j1) bv4.n0.c(d90.j1.class)).getClass();
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            imageView.setContentDescription(nt0.x1.c(str));
            view.setTag(str);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        MultiSelectContactView multiSelectContactView = this.f181645d;
        return (i16 != 1 || multiSelectContactView.f179500o.booleanValue()) ? new f2(multiSelectContactView, multiSelectContactView.f179499n.inflate(R.layout.cjk, (ViewGroup) null, false), i16) : new f2(multiSelectContactView, multiSelectContactView.f179499n.inflate(R.layout.c5i, (ViewGroup) null, false), i16);
    }
}
