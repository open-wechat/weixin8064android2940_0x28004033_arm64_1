package com.tencent.mm.plugin.finder.feed;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class yh extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ei f105291d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh(ei eiVar) {
        super(1);
        this.f105291d = eiVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        int i16 = 1;
        if (!(str == null || str.length() == 0)) {
            qb2.d4 d4Var = qb2.d4.f334257a;
            ei eiVar = this.f105291d;
            Activity context = eiVar.getContext();
            tb2.e eVar = new tb2.e(null, i16, 0 == true ? 1 : 0);
            Activity context2 = eiVar.getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context2 instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            qb2.d4.k(d4Var, context, eVar, false, str, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) ((pp2.k9) zVar.a((AppCompatActivity) context2).c(pp2.k9.class))).J3(), false, null, 96, null);
        }
        return oh5.f0.f319900a;
    }
}
