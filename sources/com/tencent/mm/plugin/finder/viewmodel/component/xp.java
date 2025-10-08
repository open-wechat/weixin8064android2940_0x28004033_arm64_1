package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class xp extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveVideoUIC f128326d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp(FinderImmersiveVideoUIC finderImmersiveVideoUIC) {
        super(0);
        this.f128326d = finderImmersiveVideoUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderImmersiveVideoUIC finderImmersiveVideoUIC = this.f128326d;
        AppCompatActivity activity = finderImmersiveVideoUIC.getActivity();
        AppCompatActivity context = finderImmersiveVideoUIC.getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        return new wp(finderImmersiveVideoUIC, activity, finderImmersiveVideoUIC.f125584n, jzVar != null ? jzVar.f126830m : 0);
    }
}
