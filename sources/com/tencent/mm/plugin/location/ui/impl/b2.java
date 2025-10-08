package com.tencent.mm.plugin.location.ui.impl;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class b2 implements g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CustomIndoorPicker f136086a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x1 f136087b;

    public b2(x1 x1Var, CustomIndoorPicker customIndoorPicker) {
        this.f136087b = x1Var;
        this.f136086a = customIndoorPicker;
    }

    @Override // com.tencent.mm.plugin.location.ui.impl.g
    public void onChange() {
        CustomIndoorPicker customIndoorPicker = this.f136086a;
        if (x8.K0(customIndoorPicker.f136027g2) || x8.K0(customIndoorPicker.f136028h2)) {
            return;
        }
        boolean zEquals = customIndoorPicker.f136027g2.equals(customIndoorPicker.f136024d2);
        x1 x1Var = this.f136087b;
        if (zEquals && customIndoorPicker.f136028h2.equals(customIndoorPicker.f136025e2)) {
            x1Var.B.a(1.0f);
        } else {
            x1Var.B.a(0.5f);
        }
    }
}
