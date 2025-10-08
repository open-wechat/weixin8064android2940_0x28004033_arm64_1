package com.tencent.mm.feature.performance.adpf;

import com.tencent.mm.feature.performance.api.AdpfAnno$Callbacks$OnLowEnergy;
import com.tencent.mm.feature.performance.api.AdpfAnno$Callbacks$OnStatesChanged;
import com.tencent.mm.feature.performance.api.AdpfAnno$Callbacks$RunThreadsWithLowEnergy;

/* loaded from: classes10.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d1 f63466d = new d1();

    public d1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return ph5.c0.i(AdpfAnno$Callbacks$RunThreadsWithLowEnergy.class, AdpfAnno$Callbacks$OnLowEnergy.class, AdpfAnno$Callbacks$OnStatesChanged.class);
    }
}
