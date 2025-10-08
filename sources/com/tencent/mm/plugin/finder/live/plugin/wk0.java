package com.tencent.mm.plugin.finder.live.plugin;

import wq4.jw1;
import wq4.mo1;
import wq4.vo1;

/* loaded from: classes3.dex */
public final class wk0 {

    /* renamed from: a, reason: collision with root package name */
    public final vo1 f108895a;

    /* renamed from: b, reason: collision with root package name */
    public final mo1 f108896b;

    /* renamed from: c, reason: collision with root package name */
    public final jw1 f108897c;

    public wk0(vo1 vo1Var, mo1 mo1Var, jw1 jw1Var) {
        this.f108895a = vo1Var;
        this.f108896b = mo1Var;
        this.f108897c = jw1Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wk0)) {
            return false;
        }
        wk0 wk0Var = (wk0) obj;
        return kotlin.jvm.internal.o.b(this.f108895a, wk0Var.f108895a) && kotlin.jvm.internal.o.b(this.f108896b, wk0Var.f108896b) && kotlin.jvm.internal.o.b(this.f108897c, wk0Var.f108897c);
    }

    public int hashCode() {
        vo1 vo1Var = this.f108895a;
        int iHashCode = (vo1Var == null ? 0 : vo1Var.hashCode()) * 31;
        mo1 mo1Var = this.f108896b;
        int iHashCode2 = (iHashCode + (mo1Var == null ? 0 : mo1Var.hashCode())) * 31;
        jw1 jw1Var = this.f108897c;
        return iHashCode2 + (jw1Var != null ? jw1Var.hashCode() : 0);
    }

    public String toString() {
        return "SpecialProcessGiftExInfo(randomCtx=" + this.f108895a + ", attackCtx=" + this.f108896b + ", pkExtraItem=" + this.f108897c + ')';
    }
}
