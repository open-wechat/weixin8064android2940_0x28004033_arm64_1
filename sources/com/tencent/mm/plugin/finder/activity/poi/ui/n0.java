package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class n0 implements c75.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPoiNormalLbsListUI f96178d;

    public n0(FinderPoiNormalLbsListUI finderPoiNormalLbsListUI) {
        this.f96178d = finderPoiNormalLbsListUI;
    }

    @Override // c75.z
    public boolean f(c2 adapter, View view, int i16, h3 h3Var, MotionEvent event) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(event, "event");
        if (i16 == 0) {
            return false;
        }
        int action = event.getAction();
        FinderPoiNormalLbsListUI finderPoiNormalLbsListUI = this.f96178d;
        if (action == 0) {
            view.setBackgroundColor(finderPoiNormalLbsListUI.getContext().getResources().getColor(R.color.BW_0_Alpha_0_0_5));
            return false;
        }
        if (action != 1 && action != 3) {
            return false;
        }
        view.setBackgroundColor(finderPoiNormalLbsListUI.getContext().getResources().getColor(R.color.f35335f));
        return false;
    }
}
