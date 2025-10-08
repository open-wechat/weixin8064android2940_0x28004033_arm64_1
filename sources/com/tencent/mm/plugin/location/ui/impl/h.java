package com.tencent.mm.plugin.location.ui.impl;

import android.view.View;
import android.widget.Button;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mapsdk.raster.model.IndoorLevel;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.List;

/* loaded from: classes12.dex */
public final class h extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CustomIndoorPicker f136147e;

    public h(CustomIndoorPicker customIndoorPicker) {
        this.f136147e = customIndoorPicker;
    }

    @Override // c75.r
    public int e() {
        return R.layout.a3f;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        i indoorLevelItem = (i) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(indoorLevelItem, "indoorLevelItem");
        View view = holder.itemView;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.Button");
        Button button = (Button) view;
        IndoorLevel indoorLevel = indoorLevelItem.f136151d;
        button.setText(indoorLevel.getName());
        oj.o0(button.getPaint(), 0.8f);
        if (indoorLevel.getName().equals(this.f136147e.f136028h2)) {
            button.setBackgroundResource(R.drawable.f38142qu);
            button.setTextColor(button.getResources().getColor(R.color.BW_100_Alpha_0_9));
        } else {
            button.setBackground(null);
            button.setTextColor(button.getResources().getColor(R.color.BW_0_Alpha_0_9));
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
