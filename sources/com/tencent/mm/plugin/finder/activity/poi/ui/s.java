package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.widget.ImageView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public final class s extends WxRecyclerAdapter {
    public final /* synthetic */ FinderPoiLbsListUI H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(ArrayList arrayList, FinderPoiLbsListUI finderPoiLbsListUI, c75.s sVar) {
        super(sVar, arrayList, false);
        this.H = finderPoiLbsListUI;
    }

    @Override // c75.n0, com.tencent.mm.ui.recyclerview.SynchronizedAdapter, androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List payloads) {
        ImageView imageView;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        super.onBindViewHolder(holder, i16, payloads);
        if (i16 == 0 || (imageView = (ImageView) holder.n(R.id.qvk)) == null) {
            return;
        }
        Integer num = this.H.f96117w;
        imageView.setVisibility((num != null && num.intValue() == i16) ? 0 : 8);
    }
}
