package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class cf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f111437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jf f111438e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf(String str, jf jfVar) {
        super(0);
        this.f111437d = str;
        this.f111438e = jfVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        String string = this.f111437d;
        boolean z16 = string == null || string.length() == 0;
        jf jfVar = this.f111438e;
        if (z16) {
            string = jfVar.getContext().getResources().getString(R.string.ek7);
        }
        kotlin.jvm.internal.o.d(string);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(jfVar.getContext());
        r1Var.p(true);
        r1Var.g(string);
        r1Var.n(jfVar.getContext().getResources().getString(R.string.dhn));
        r1Var.o();
        return oh5.f0.f319900a;
    }
}
