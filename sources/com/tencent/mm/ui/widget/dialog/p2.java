package com.tencent.mm.ui.widget.dialog;

import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class p2 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public s2 f198559d;

    /* renamed from: e, reason: collision with root package name */
    public final List f198560e;

    /* renamed from: f, reason: collision with root package name */
    public int f198561f = -1;

    /* renamed from: g, reason: collision with root package name */
    public v2 f198562g;

    public p2(List list, v2 v2Var) {
        this.f198560e = list;
        this.f198562g = v2Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f198560e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        final r2 r2Var = new r2(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.e_h, viewGroup, false));
        r2Var.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.ui.widget.dialog.p2$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s2 s2Var;
                p2 p2Var = this.f198563d;
                p2Var.getClass();
                ArrayList arrayList = new ArrayList();
                r2 r2Var2 = r2Var;
                arrayList.add(r2Var2);
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/ui/widget/dialog/MMFilterDialog$FilterAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", p2Var, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(r2Var2);
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/ui/widget/dialog/MMFilterDialog$FilterAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", p2Var, array2);
                int adapterPosition = r2Var2.getAdapterPosition();
                if (adapterPosition == -1 || (s2Var = p2Var.f198559d) == null) {
                    ie0.a.h(p2Var, "com/tencent/mm/ui/widget/dialog/MMFilterDialog$FilterAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    ie0.a.h(p2Var, "com/tencent/mm/ui/widget/dialog/MMFilterDialog$FilterAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                } else {
                    s2Var.a(adapterPosition, p2Var.f198560e.get(adapterPosition));
                    ie0.a.h(p2Var, "com/tencent/mm/ui/widget/dialog/MMFilterDialog$FilterAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    ie0.a.h(p2Var, "com/tencent/mm/ui/widget/dialog/MMFilterDialog$FilterAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            }
        });
        WeImageView weImageView = r2Var.f198594e;
        weImageView.setIconColor(weImageView.getContext().getColor(R.color.agc));
        return r2Var;
    }

    @Override // androidx.recyclerview.widget.c2
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(r2 r2Var, int i16) {
        r2Var.f198593d.setText(((m2) this.f198560e.get(i16)).f198516b);
        r2Var.f198594e.setRotation(i16 == this.f198561f ? 270.0f : 90.0f);
        v2 v2Var = this.f198562g;
        if (v2Var == v2.Border) {
            r2Var.itemView.setBackgroundResource(R.drawable.d4b);
        } else if (v2Var == v2.Grey) {
            r2Var.itemView.setBackgroundResource(R.drawable.d1f);
        } else {
            r2Var.itemView.setBackground(null);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16, List list) {
        r2 r2Var = (r2) h3Var;
        if (list.isEmpty()) {
            onBindViewHolder(r2Var, i16);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            Object obj = pair.first;
            if (obj == q2.IsExpand) {
                boolean zBooleanValue = ((Boolean) pair.second).booleanValue();
                if (zBooleanValue) {
                    this.f198561f = i16;
                } else if (this.f198561f == i16) {
                    this.f198561f = -1;
                }
                ViewPropertyAnimator viewPropertyAnimatorAnimate = r2Var.f198594e.animate();
                viewPropertyAnimatorAnimate.cancel();
                viewPropertyAnimatorAnimate.rotation(zBooleanValue ? 270.0f : 90.0f);
                viewPropertyAnimatorAnimate.setDuration(300L);
                viewPropertyAnimatorAnimate.start();
            } else if (obj == q2.UpdateTitle) {
                r2Var.f198593d.setText((String) pair.second);
            } else {
                onBindViewHolder(r2Var, i16);
            }
        }
    }
}
