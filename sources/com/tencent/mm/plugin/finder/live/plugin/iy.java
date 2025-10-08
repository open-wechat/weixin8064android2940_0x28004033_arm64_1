package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class iy extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ cz f107032d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy(cz czVar) {
        super(1);
        this.f107032d = czVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        cz czVar = this.f107032d;
        czVar.getClass();
        if (!(str == null || str.length() == 0)) {
            boolean zV0 = czVar.v0();
            com.tencent.mm.sdk.platformtools.m2.j(czVar.f106287q, "goToFinderProfile finderUsername:" + str + ",isLandscape:" + zV0, null);
            if (!zV0 || ((zd2.v0) czVar.P0(zd2.v0.class)).E4()) {
                qb2.d4 d4Var = qb2.d4.f334257a;
                ViewGroup viewGroup = czVar.f3734d;
                Context context = viewGroup.getContext();
                tb2.e eVarS0 = czVar.S0();
                Context context2 = viewGroup.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context2 instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                qb2.d4.k(d4Var, context, eVarS0, false, str, ((com.tencent.mm.plugin.finder.viewmodel.component.jz) ((pp2.k9) zVar.a((AppCompatActivity) context2).c(pp2.k9.class))).J3(), false, null, 96, null);
            } else {
                Bundle bundle = new Bundle();
                bundle.putString("PORTRAIT_ACTION_KEY_FINDER_USERNAME", str);
                i.q1(czVar, "PORTRAIT_ACTION_GOTO_PROFILE_NEW_MEMBER_PROFILE", bundle, 0, 4, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
