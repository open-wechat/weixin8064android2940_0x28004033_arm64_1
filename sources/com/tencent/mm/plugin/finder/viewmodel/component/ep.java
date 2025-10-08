package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes2.dex */
public final class ep extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveImageUIC f126253d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ep(FinderImmersiveImageUIC finderImmersiveImageUIC) {
        super(0);
        this.f126253d = finderImmersiveImageUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderImmersiveImageUIC finderImmersiveImageUIC = this.f126253d;
        AppCompatActivity activity = finderImmersiveImageUIC.getActivity();
        AppCompatActivity context = finderImmersiveImageUIC.getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        return new dp(finderImmersiveImageUIC, activity, finderImmersiveImageUIC.f125569i, jzVar != null ? jzVar.f126830m : 0);
    }
}
