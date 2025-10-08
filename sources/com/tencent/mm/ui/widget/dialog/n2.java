package com.tencent.mm.ui.widget.dialog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class n2 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public m2 f198523d;

    /* renamed from: e, reason: collision with root package name */
    public s2 f198524e;

    public n2(i2 i2Var) {
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        m2 m2Var = this.f198523d;
        if (m2Var == null) {
            return 0;
        }
        return m2Var.a();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        o2 o2Var = (o2) h3Var;
        o2Var.f198531d.setText(this.f198523d.c(i16));
        CharSequence charSequenceB = this.f198523d.b(i16);
        TextView textView = o2Var.f198532e;
        if (charSequenceB != null) {
            textView.setVisibility(0);
            textView.setText(charSequenceB);
        } else {
            textView.setVisibility(8);
        }
        boolean z16 = this.f198523d.f198517c == i16;
        ImageView imageView = o2Var.f198533f;
        if (z16) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.byf, viewGroup, false);
        final o2 o2Var = new o2(viewInflate);
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.ui.widget.dialog.n2$$a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s2 s2Var;
                n2 n2Var = this.f198525d;
                n2Var.getClass();
                ArrayList arrayList = new ArrayList();
                o2 o2Var2 = o2Var;
                arrayList.add(o2Var2);
                arrayList.add(view);
                Object[] array = arrayList.toArray();
                arrayList.clear();
                ie0.a.b("com/tencent/mm/ui/widget/dialog/MMFilterDialog$DropdownAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", n2Var, array);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(o2Var2);
                arrayList2.add(view);
                Object[] array2 = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/ui/widget/dialog/MMFilterDialog$DropdownAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", n2Var, array2);
                int adapterPosition = o2Var2.getAdapterPosition();
                if (adapterPosition == -1 || (s2Var = n2Var.f198524e) == null) {
                    ie0.a.h(n2Var, "com/tencent/mm/ui/widget/dialog/MMFilterDialog$DropdownAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    ie0.a.h(n2Var, "com/tencent/mm/ui/widget/dialog/MMFilterDialog$DropdownAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                } else {
                    s2Var.a(adapterPosition, n2Var.f198523d);
                    ie0.a.h(n2Var, "com/tencent/mm/ui/widget/dialog/MMFilterDialog$DropdownAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    ie0.a.h(n2Var, "com/tencent/mm/ui/widget/dialog/MMFilterDialog$DropdownAdapter", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            }
        });
        return o2Var;
    }
}
