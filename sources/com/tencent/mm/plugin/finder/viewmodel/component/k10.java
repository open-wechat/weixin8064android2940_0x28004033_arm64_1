package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes.dex */
public final class k10 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f126863d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f126864e;

    public k10(int i16, String str) {
        this.f126863d = i16;
        this.f126864e = str;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) {
        if (g4Var.z()) {
            g4Var.d(1, this.f126863d, this.f126864e);
        }
    }
}
