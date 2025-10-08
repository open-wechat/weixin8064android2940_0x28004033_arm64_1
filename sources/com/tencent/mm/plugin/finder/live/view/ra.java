package com.tencent.mm.plugin.finder.live.view;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.view.TouchableLayout;

/* loaded from: classes.dex */
public final class ra extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ab f110262d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra(ab abVar) {
        super(2);
        this.f110262d = abVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        View view = (View) obj;
        rc2.n2 info = (rc2.n2) obj2;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(info, "info");
        ab abVar = this.f110262d;
        o55.r rVar = new o55.r(abVar.f111497e);
        rVar.g(view, 0, 0L, new pa(abVar), new qa(abVar, info), TouchableLayout.f200170d, TouchableLayout.f200171e);
        rVar.m();
        return oh5.f0.f319900a;
    }
}
