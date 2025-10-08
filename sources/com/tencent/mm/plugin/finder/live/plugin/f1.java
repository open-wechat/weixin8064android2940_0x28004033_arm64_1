package com.tencent.mm.plugin.finder.live.plugin;

import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class f1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f106586d;

    public f1(ArrayList dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        this.f106586d = dataList;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f106586d.size();
    }
}
