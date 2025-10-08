package oz2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.label.ui.AbsLabelUserDialog;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.ad;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class e extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ AbsLabelUserDialog f323295d;

    /* renamed from: e */
    public final /* synthetic */ Context f323296e;

    public e(AbsLabelUserDialog absLabelUserDialog, Context context) {
        this.f323295d = absLabelUserDialog;
        this.f323296e = context;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f323295d.f134712w.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((v4) this.f323295d.f134712w.get(i16)).f323455a;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        holder.itemView.setOnClickListener(c.f323281d);
        boolean z16 = holder instanceof o5;
        AbsLabelUserDialog absLabelUserDialog = this.f323295d;
        if (z16) {
            o5 o5Var = (o5) holder;
            String str = ((v4) absLabelUserDialog.f134712w.get(i16)).f323456b;
            kotlin.jvm.internal.o.d(str);
            o5Var.itemView.setClickable(false);
            View view = o5Var.itemView;
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) view).setText(str);
            return;
        }
        if (!(holder instanceof n5)) {
            if (holder instanceof u0) {
                u0 u0Var = (u0) holder;
                u0Var.h(((v4) absLabelUserDialog.f134712w.get(i16)).f323458d);
                if (getItemViewType(i16) == 6) {
                    if (absLabelUserDialog.f134713x == 0 && i16 == 0) {
                        u0Var.itemView.setBackgroundResource(R.drawable.b21);
                        return;
                    } else {
                        u0Var.itemView.setBackgroundResource(R.drawable.b1y);
                        return;
                    }
                }
                if (getItemViewType(i16) == 5) {
                    if (absLabelUserDialog.f134713x == 0 && i16 == 0) {
                        u0Var.itemView.setBackgroundResource(R.drawable.b20);
                        return;
                    } else {
                        u0Var.itemView.setBackgroundResource(R.drawable.b1z);
                        return;
                    }
                }
                return;
            }
            return;
        }
        n5 n5Var = (n5) holder;
        k5 k5Var = ((v4) absLabelUserDialog.f134712w.get(i16)).f323457c;
        Object value = ((oh5.n) n5Var.f323383d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((TextView) value).setText(com.tencent.mm.smiley.w1.ga().sa(k5Var != null ? k5Var.f323354b : null, true));
        int i17 = k5Var != null ? k5Var.f323355c : 0;
        Object value2 = ((oh5.n) n5Var.f323384e).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        String strR = is4.a.r(n5Var.itemView.getContext(), R.string.jb7);
        kotlin.jvm.internal.o.f(strR, "getString(...)");
        String str2 = String.format(strR, Arrays.copyOf(new Object[]{Integer.valueOf(i17)}, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        ((TextView) value2).setText(str2);
        if (getItemViewType(i16) == 3) {
            n5Var.itemView.setBackgroundResource(R.drawable.b1y);
        } else if (getItemViewType(i16) == 2) {
            n5Var.itemView.setBackgroundResource(R.drawable.b1z);
        }
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        AbsLabelUserDialog absLabelUserDialog2 = this.f323295d;
        SnsMethodCalculate.markStartTimeMs("setThrottleOnClickListener", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
        itemView.setOnClickListener(new b(itemView, 1000L, absLabelUserDialog2, i16));
        SnsMethodCalculate.markEndTimeMs("setThrottleOnClickListener", "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        AbsLabelUserDialog absLabelUserDialog = this.f323295d;
        switch (i16) {
            case 1:
                View viewInflate = ad.b(absLabelUserDialog.getContext()).inflate(R.layout.cs0, parent, false);
                kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
                return new o5(viewInflate);
            case 2:
            case 3:
                View viewInflate2 = ad.b(absLabelUserDialog.getContext()).inflate(R.layout.cs1, parent, false);
                kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
                return new n5(viewInflate2);
            case 4:
                return new d(ad.b(absLabelUserDialog.getContext()).inflate(R.layout.cry, parent, false));
            case 5:
            case 6:
                View viewInflate3 = ad.b(absLabelUserDialog.getContext()).inflate(R.layout.crz, parent, false);
                kotlin.jvm.internal.o.f(viewInflate3, "inflate(...)");
                return new u0(viewInflate3, this.f323296e, absLabelUserDialog.f134709t);
            default:
                return new n5(new TextView(absLabelUserDialog.getContext()));
        }
    }
}
