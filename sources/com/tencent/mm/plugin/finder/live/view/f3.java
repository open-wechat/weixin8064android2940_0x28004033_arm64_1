package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class f3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final int f109923d = lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 32);

    /* renamed from: e */
    public final int f109924e = lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 10);

    /* renamed from: f */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulDetailsViewV2 f109925f;

    public f3(FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2) {
        this.f109925f = finderLiveCameraOptBeautyPowerfulDetailsViewV2;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f109925f.getEffectItems().size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        boolean z16;
        int i17;
        l3 holder = (l3) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (i16 >= 0) {
            FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2 = this.f109925f;
            if (i16 >= finderLiveCameraOptBeautyPowerfulDetailsViewV2.getEffectItems().size()) {
                return;
            }
            vi0.i iVar = finderLiveCameraOptBeautyPowerfulDetailsViewV2.getEffectItems().get(i16);
            Integer numValueOf = Integer.valueOf(i16);
            if (!(numValueOf.intValue() > 0)) {
                numValueOf = null;
            }
            vi0.i iVar2 = numValueOf != null ? finderLiveCameraOptBeautyPowerfulDetailsViewV2.getEffectItems().get(numValueOf.intValue() - 1) : null;
            Integer numValueOf2 = Integer.valueOf(i16);
            if (!(numValueOf2.intValue() < finderLiveCameraOptBeautyPowerfulDetailsViewV2.getEffectItems().size() - 1)) {
                numValueOf2 = null;
            }
            vi0.i iVar3 = numValueOf2 != null ? finderLiveCameraOptBeautyPowerfulDetailsViewV2.getEffectItems().get(numValueOf2.intValue() + 1) : null;
            int i18 = this.f109924e;
            if (i16 == 0) {
                i17 = this.f109923d;
                z16 = false;
            } else {
                z16 = !kotlin.jvm.internal.o.b(iVar2 != null ? iVar2.f382009g : null, iVar.f382009g);
                i17 = i18;
            }
            kotlin.jvm.internal.o.b(iVar3 != null ? iVar3.f382009g : null, iVar.f382009g);
            View view = holder.f110086g;
            int i19 = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i19));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$BeautyAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$CameraOptBeautyViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$BeautyAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$CameraOptBeautyViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ViewGroup.LayoutParams layoutParams = holder.f110085f.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.setMargins(i17, 0, i18, 0);
            }
            vi0.i selectedEffect = finderLiveCameraOptBeautyPowerfulDetailsViewV2.getSelectedEffect();
            boolean zB = kotlin.jvm.internal.o.b(selectedEffect != null ? selectedEffect.f382003a : null, iVar.f382003a);
            String str = iVar.f382004b;
            TextView textView = holder.f110083d;
            textView.setText(str);
            textView.setActivated(zB);
            String str2 = iVar.f382020r;
            boolean zK = com.tencent.mm.vfs.w6.k(str2);
            ImageView imageView = holder.f110089m;
            if (zK) {
                imageView.setVisibility(0);
                oe2.p1 p1Var = oe2.p1.f319052a;
                p1Var.e().c(new oe2.z3(str2, f40.f119622f), imageView, p1Var.h(oe2.o1.f319037s));
            } else {
                imageView.setVisibility(8);
            }
            boolean zE = finderLiveCameraOptBeautyPowerfulDetailsViewV2.e(iVar, null);
            View view2 = holder.f110087h;
            int i26 = zE ? 4 : 0;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i26));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$BeautyAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$CameraOptBeautyViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$BeautyAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$CameraOptBeautyViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = holder.f110084e;
            int i27 = zB ? 0 : 4;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Integer.valueOf(i27));
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$BeautyAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$CameraOptBeautyViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$BeautyAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$CameraOptBeautyViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            holder.itemView.setOnClickListener(new e3(holder, iVar, finderLiveCameraOptBeautyPowerfulDetailsViewV2, i16));
            View view4 = holder.f110088i;
            int i28 = vi0.d.f381963a.c(vi0.b.f381950e, iVar.f382008f) ? 0 : 8;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(Integer.valueOf(i28));
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$BeautyAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$CameraOptBeautyViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$BeautyAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$CameraOptBeautyViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.aod, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new l3(viewInflate);
    }
}
