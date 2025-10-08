package com.tencent.mm.plugin.appbrand.widget.recent;

import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes8.dex */
public class e0 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ AppBrandRecentTaskView f86692d;

    public e0(AppBrandRecentTaskView appBrandRecentTaskView) {
        this.f86692d = appBrandRecentTaskView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f86692d.f86625g.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02f9  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r21, int r22) {
        /*
            Method dump skipped, instructions count: 774
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.recent.e0.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new g0(ad.b(this.f86692d.getContext()).inflate(R.layout.dy5, viewGroup, false));
    }
}
