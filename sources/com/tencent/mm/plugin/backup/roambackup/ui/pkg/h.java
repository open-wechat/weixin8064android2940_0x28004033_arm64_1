package com.tencent.mm.plugin.backup.roambackup.ui.pkg;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.StartRestoringUI;
import jh1.f0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class h extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ StartRestoringUI f87485d;

    /* renamed from: e */
    public final /* synthetic */ float f87486e;

    /* renamed from: f */
    public final /* synthetic */ f0 f87487f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(StartRestoringUI startRestoringUI, float f16, f0 f0Var) {
        super(0);
        this.f87485d = startRestoringUI;
        this.f87486e = f16;
        this.f87487f = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StartRestoringUI.RestoreTaskStatusView restoreTaskStatusView = this.f87485d.f87464e;
        if (restoreTaskStatusView != null) {
            restoreTaskStatusView.u(this.f87486e, this.f87487f);
            return oh5.f0.f319900a;
        }
        o.o("statueView");
        throw null;
    }
}
