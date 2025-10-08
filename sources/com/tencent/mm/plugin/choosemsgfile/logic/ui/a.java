package com.tencent.mm.plugin.choosemsgfile.logic.ui;

import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.choosemsgfile.ui.f0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import rg0.j1;

/* loaded from: classes13.dex */
public abstract class a extends c2 implements w {

    /* renamed from: d, reason: collision with root package name */
    public final f0 f90142d;

    /* renamed from: e, reason: collision with root package name */
    public final List f90143e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f90144f = j1.u().l();

    /* renamed from: g, reason: collision with root package name */
    public v f90145g;

    public a(f0 f0Var, List list) {
        this.f90142d = f0Var;
        this.f90143e = list;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f90143e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return v(i16).h();
    }

    @Override // com.tencent.mm.plugin.choosemsgfile.logic.ui.w
    public boolean n() {
        return false;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List list) {
        v(i16).getClass();
        super.onBindViewHolder(h3Var, i16, list);
    }

    public fo1.a v(int i16) {
        List list = this.f90143e;
        if (list == null || list.size() <= i16) {
            return null;
        }
        return (fo1.a) list.get(i16);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        boolean z16 = this.f90144f;
        if (!z16) {
            m2.e("MicroMsg.BaseChooseFileAdapter", "[onBindViewHolder] isSDCardAvailable:%b", Boolean.valueOf(z16));
        } else {
            v(i16).j(h3Var, i16, v(i16 + 1));
        }
    }
}
