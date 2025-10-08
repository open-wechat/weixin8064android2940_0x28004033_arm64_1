package com.tencent.mm.plugin.finder.view;

import android.view.View;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class i4 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderColumnFrameLayout f124335d;

    public i4(FinderColumnFrameLayout finderColumnFrameLayout) {
        this.f124335d = finderColumnFrameLayout;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        FinderColumnFrameLayout.a(this.f124335d, i16, view);
    }
}
