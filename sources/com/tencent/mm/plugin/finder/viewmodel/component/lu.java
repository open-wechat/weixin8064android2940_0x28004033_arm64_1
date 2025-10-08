package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.fragment.app.FragmentActivity;

/* loaded from: classes2.dex */
public final class lu extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ru f127051d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu(ru ruVar) {
        super(1);
        this.f127051d = ruVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        ru ruVar = this.f127051d;
        com.tencent.mm.sdk.platformtools.m2.j(ruVar.f127694o, "PreloadHeightChange " + fFloatValue + ", dataLoad=" + ruVar.f127691i, null);
        if (!ruVar.f127691i) {
            FragmentActivity fragmentActivity = ruVar.f127686d;
            float fA = fFloatValue + s65.x.a(fragmentActivity, 28.0f);
            com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.I3).getValue()).p()).intValue() == 1) {
                fA += s65.x.a(fragmentActivity, 20.0f);
            }
            bo2.q qVar = ruVar.f127689g;
            if (qVar != null) {
                qVar.q(fA);
            }
            ruVar.a();
            di5.l lVar = ruVar.f127696q;
            if (lVar != null) {
            }
        }
        return oh5.f0.f319900a;
    }
}
