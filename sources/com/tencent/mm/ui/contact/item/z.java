package com.tencent.mm.ui.contact.item;

import nt0.w1;

/* loaded from: classes7.dex */
public class z implements d90.y0 {

    /* renamed from: a, reason: collision with root package name */
    public final u f194025a;

    public z(u uVar) {
        this.f194025a = uVar;
    }

    public final boolean a(d dVar) {
        if (dVar.f193919j) {
            return true;
        }
        return (Boolean.valueOf(dVar.f193923n).booleanValue() && w1.s().equals(dVar.f193927r)) || !Boolean.valueOf(dVar.f193924o).booleanValue();
    }
}
