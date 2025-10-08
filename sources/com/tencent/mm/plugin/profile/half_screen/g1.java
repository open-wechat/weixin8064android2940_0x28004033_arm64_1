package com.tencent.mm.plugin.profile.half_screen;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f144688d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f144689e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(k1 k1Var, AtomicInteger atomicInteger) {
        super(1);
        this.f144688d = k1Var;
        this.f144689e = atomicInteger;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m2.j("MicroMsg.RecommendRemarkSaveUIC", "save images async end: " + zBooleanValue, null);
        k1 k1Var = this.f144688d;
        r3 r3Var = k1Var.f144722e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        k1Var.f144723f[2] = zBooleanValue ? d1.f144668e : d1.f144670g;
        k1Var.B3(this.f144689e);
        return oh5.f0.f319900a;
    }
}
