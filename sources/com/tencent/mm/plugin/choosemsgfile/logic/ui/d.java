package com.tencent.mm.plugin.choosemsgfile.logic.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class d extends a {
    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        if (i16 != 0) {
            int i17 = fo1.r.f232316t;
            return new fo1.r(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.f44717yf, viewGroup, false));
        }
        int i18 = fo1.l.f232297g;
        return new fo1.l(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.f44715yd, viewGroup, false));
    }
}
