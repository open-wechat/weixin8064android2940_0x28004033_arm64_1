package com.tencent.mm.ui.chatting.component;

import androidx.core.widget.NestedScrollView;

/* loaded from: classes7.dex */
public class eb implements androidx.core.widget.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pb f187319a;

    public eb(pb pbVar) {
        this.f187319a = pbVar;
    }

    @Override // androidx.core.widget.o
    public void a(NestedScrollView nestedScrollView, int i16, int i17, int i18, int i19) {
        pb pbVar = this.f187319a;
        if (i17 == 0) {
            pbVar.f187936r.setVisibility(8);
        } else {
            pbVar.f187936r.setVisibility(0);
        }
    }
}
