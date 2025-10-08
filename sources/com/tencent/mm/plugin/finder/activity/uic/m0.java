package com.tencent.mm.plugin.finder.activity.uic;

import android.widget.CheckBox;

/* loaded from: classes7.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f96419d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(c1 c1Var) {
        super(1);
        this.f96419d = c1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        c1 c1Var = this.f96419d;
        c1.C3(c1Var);
        CheckBox checkBox = c1Var.f96364r;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("announceCheckBox");
            throw null;
        }
        checkBox.setEnabled(true);
        c1Var.I3(true, fVar != null ? fVar.f66521b : 0);
        return oh5.f0.f319900a;
    }
}
