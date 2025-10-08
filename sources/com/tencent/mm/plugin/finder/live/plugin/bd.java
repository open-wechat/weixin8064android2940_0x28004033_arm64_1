package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class bd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f106079d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wc f106080e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd(String str, wc wcVar) {
        super(0);
        this.f106079d = str;
        this.f106080e = wcVar;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        String string = this.f106079d;
        boolean z16 = string == null || string.length() == 0;
        wc wcVar = this.f106080e;
        if (z16) {
            string = wcVar.f3734d.getContext().getResources().getString(R.string.d8o);
        }
        kotlin.jvm.internal.o.d(string);
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(wcVar.f3734d.getContext());
        r1Var.g(string);
        r1Var.n(wcVar.f3734d.getContext().getResources().getString(R.string.dhn));
        r1Var.o();
        return oh5.f0.f319900a;
    }
}
