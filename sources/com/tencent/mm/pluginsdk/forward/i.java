package com.tencent.mm.pluginsdk.forward;

import android.view.MenuItem;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.h4;
import tw4.s4;

/* loaded from: classes3.dex */
public final class i implements s4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f178497a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f178498b;

    public i(m mVar, i1 i1Var) {
        this.f178497a = mVar;
        this.f178498b = i1Var;
    }

    @Override // tw4.s4
    public final void a(MenuItem menuItem, int i16) {
        kotlin.jvm.internal.o.e(menuItem, "null cannot be cast to non-null type com.tencent.mm.ui.base.MMMenuItem");
        this.f178497a.Ia(this.f178498b, (h4) menuItem);
    }
}
