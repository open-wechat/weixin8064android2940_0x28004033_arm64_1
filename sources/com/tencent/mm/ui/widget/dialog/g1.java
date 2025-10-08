package com.tencent.mm.ui.widget.dialog;

import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class g1 extends androidx.recyclerview.widget.h3 implements View.OnClickListener, View.OnLongClickListener {

    /* renamed from: d */
    public final TextView f198421d;

    /* renamed from: e */
    public final TextView f198422e;

    /* renamed from: f */
    public final WeImageView f198423f;

    /* renamed from: g */
    public final ImageView f198424g;

    /* renamed from: h */
    public final ImageView f198425h;

    /* renamed from: i */
    public final RadioButton f198426i;

    /* renamed from: m */
    public final ImageView f198427m;

    /* renamed from: n */
    public final LinearLayout f198428n;

    /* renamed from: o */
    public final View f198429o;

    /* renamed from: p */
    public final View f198430p;

    /* renamed from: q */
    public final View f198431q;

    /* renamed from: r */
    public final View f198432r;

    /* renamed from: s */
    public final View f198433s;

    /* renamed from: t */
    public final Button f198434t;

    /* renamed from: u */
    public final WeImageView f198435u;

    /* renamed from: v */
    public final /* synthetic */ h1 f198436v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(h1 h1Var, View view) {
        super(view);
        this.f198436v = h1Var;
        this.f198424g = null;
        view.setOnClickListener(this);
        view.setOnLongClickListener(this);
        this.f198421d = (TextView) view.findViewById(R.id.obc);
        this.f198423f = (WeImageView) view.findViewById(R.id.h5n);
        this.f198428n = (LinearLayout) view.findViewById(R.id.m7g);
        this.f198429o = view.findViewById(R.id.k_2);
        this.f198430p = view.findViewById(R.id.lqe);
        this.f198431q = view.findViewById(R.id.s8z);
        View viewFindViewById = view.findViewById(R.id.tub);
        this.f198433s = viewFindViewById;
        Button button = (Button) view.findViewById(R.id.tu3);
        this.f198434t = button;
        this.f198435u = (WeImageView) view.findViewById(R.id.sh0);
        boolean z16 = h1Var.f198444h.f198474s1;
        i1 i1Var = h1Var.f198444h;
        if (z16) {
            ImageView imageView = (ImageView) view.findViewById(R.id.h62);
            this.f198425h = imageView;
            h1 h1Var2 = i1Var.f198462l1;
            if (h1Var2 != null && h1Var2.getItemCount() > 0) {
                imageView.setLongClickable(true);
                imageView.setOnLongClickListener(this);
                imageView.setOnClickListener(this);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(this);
                }
                if (button != null) {
                    button.setOnClickListener(this);
                }
            }
            this.f198424g = (ImageView) view.findViewById(R.id.h61);
            this.f198432r = (ImageView) view.findViewById(R.id.t9h);
        }
        if (i1Var.f198470q1) {
            this.f198426i = (RadioButton) view.findViewById(R.id.lhs);
        }
        if (i1Var.f198470q1 || i1Var.f198472r1) {
            this.f198422e = (TextView) view.findViewById(R.id.cu2);
            this.f198427m = (ImageView) view.findViewById(R.id.d0v);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMBottomSheet$RecycleViewAdapter$ViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AdapterView.OnItemClickListener onItemClickListener = this.f198436v.f198441e;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(null, view, getPosition(), getPosition());
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/dialog/MMBottomSheet$RecycleViewAdapter$ViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/dialog/MMBottomSheet$RecycleViewAdapter$ViewHolder", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        AdapterView.OnItemLongClickListener onItemLongClickListener = this.f198436v.f198442f;
        if (onItemLongClickListener == null) {
            ie0.a.i(false, this, "com/tencent/mm/ui/widget/dialog/MMBottomSheet$RecycleViewAdapter$ViewHolder", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return false;
        }
        onItemLongClickListener.onItemLongClick(null, view, getPosition(), getPosition());
        ie0.a.i(true, this, "com/tencent/mm/ui/widget/dialog/MMBottomSheet$RecycleViewAdapter$ViewHolder", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
