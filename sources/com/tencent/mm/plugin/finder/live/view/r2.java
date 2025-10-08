package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;

/* loaded from: classes13.dex */
public final class r2 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulDetailsView f110253d;

    public r2(FinderLiveCameraOptBeautyPowerfulDetailsView finderLiveCameraOptBeautyPowerfulDetailsView) {
        this.f110253d = finderLiveCameraOptBeautyPowerfulDetailsView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f110253d.getEffectItems().size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        s2 holder = (s2) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (i16 >= 0) {
            FinderLiveCameraOptBeautyPowerfulDetailsView finderLiveCameraOptBeautyPowerfulDetailsView = this.f110253d;
            if (i16 >= finderLiveCameraOptBeautyPowerfulDetailsView.getEffectItems().size()) {
                return;
            }
            boolean z16 = false;
            int iA = i16 == 0 ? lk.a(holder.itemView.getContext(), 32) : 0;
            View view = holder.itemView;
            view.setPadding(iA, view.getPaddingTop(), holder.itemView.getPaddingRight(), holder.itemView.getPaddingBottom());
            String str = finderLiveCameraOptBeautyPowerfulDetailsView.getEffectItems().get(i16).f422268b;
            TextView textView = holder.f110269d;
            textView.setText(str);
            xb5.c selectedEffect = finderLiveCameraOptBeautyPowerfulDetailsView.getSelectedEffect();
            if (selectedEffect != null) {
                if (selectedEffect.f422267a == finderLiveCameraOptBeautyPowerfulDetailsView.getEffectItems().get(i16).f422267a) {
                    z16 = true;
                }
            }
            textView.setActivated(z16);
            holder.itemView.setOnClickListener(new q2(finderLiveCameraOptBeautyPowerfulDetailsView, i16));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.ae_, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new s2(viewInflate);
    }
}
