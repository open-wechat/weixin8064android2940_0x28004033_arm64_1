package com.tencent.mm.plugin.setting.ui.setting;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class h3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f151624d;

    /* renamed from: e, reason: collision with root package name */
    public final i3 f151625e;

    public h3(ArrayList compositionList, i3 iRingtoneChooseCallback) {
        kotlin.jvm.internal.o.g(compositionList, "compositionList");
        kotlin.jvm.internal.o.g(iRingtoneChooseCallback, "iRingtoneChooseCallback");
        this.f151624d = compositionList;
        this.f151625e = iRingtoneChooseCallback;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f151624d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        j3 viewHolderLongClick = (j3) h3Var;
        kotlin.jvm.internal.o.g(viewHolderLongClick, "viewHolderLongClick");
        Object obj = this.f151624d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        ho.k kVar = (ho.k) obj;
        viewHolderLongClick.f151692g = kVar;
        viewHolderLongClick.f151690e.setText(kVar.f263487b);
        viewHolderLongClick.f151691f.setVisibility(viewHolderLongClick.f151689d.N1(kVar) ? 0 : 8);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        kotlin.jvm.internal.o.g(viewGroup, "viewGroup");
        View viewInflate = com.tencent.mm.ui.ad.b(viewGroup.getContext()).inflate(R.layout.cln, viewGroup, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new j3(viewInflate, this.f151625e);
    }
}
