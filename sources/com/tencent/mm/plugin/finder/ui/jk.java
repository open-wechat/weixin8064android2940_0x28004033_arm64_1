package com.tencent.mm.plugin.finder.ui;

import java.util.List;

/* loaded from: classes.dex */
public final class jk implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f121734d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f121735e;

    public jk(List list, List list2) {
        this.f121734d = list;
        this.f121735e = list2;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        List list = this.f121734d;
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            g4Var.f(((Number) this.f121735e.get(i16)).intValue(), (CharSequence) list.get(i16));
        }
    }
}
