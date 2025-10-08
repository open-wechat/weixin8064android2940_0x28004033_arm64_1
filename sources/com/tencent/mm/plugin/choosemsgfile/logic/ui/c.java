package com.tencent.mm.plugin.choosemsgfile.logic.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class c extends a {

    /* renamed from: h, reason: collision with root package name */
    public boolean f90149h;

    @Override // com.tencent.mm.plugin.choosemsgfile.logic.ui.a, com.tencent.mm.plugin.choosemsgfile.logic.ui.w
    public boolean n() {
        return this.f90149h;
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        if (i16 != 0) {
            int i17 = fo1.o.f232302s;
            return new fo1.o(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.f44716ye, viewGroup, false));
        }
        int i18 = fo1.l.f232297g;
        return new fo1.l(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.f44715yd, viewGroup, false));
    }
}
