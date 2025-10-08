package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes2.dex */
public final class e5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114725d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(c75.s0 s0Var) {
        super(2);
        this.f114725d = s0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        Context context = this.f114725d.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        rg2.t2 t2Var = (rg2.t2) zVar.a((AppCompatActivity) context).a(rg2.t2.class);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SpecialColumnListConvert", "startRequestCgi", null);
        t2Var.J3(iIntValue, iIntValue2);
        t2Var.K3(iIntValue, iIntValue2);
        return oh5.f0.f319900a;
    }
}
