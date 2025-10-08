package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class ii extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f112092d;

    /* renamed from: e */
    public final /* synthetic */ ji f112093e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii(String str, ji jiVar) {
        super(0);
        this.f112092d = str;
        this.f112093e = jiVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        String string = this.f112092d;
        boolean z16 = string == null || string.length() == 0;
        ji jiVar = this.f112093e;
        if (z16) {
            string = jiVar.getContext().getResources().getString(R.string.e_j);
        }
        kotlin.jvm.internal.o.d(string);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(jiVar.getContext());
        r1Var.g(string);
        r1Var.n(jiVar.getContext().getResources().getString(R.string.d34));
        r1Var.o();
        return oh5.f0.f319900a;
    }
}
