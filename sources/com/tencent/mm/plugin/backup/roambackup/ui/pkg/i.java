package com.tencent.mm.plugin.backup.roambackup.ui.pkg;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.StartRestoringUI;
import com.tencent.wechat.aff.affroam.q0;
import jh1.i0;
import jh1.j0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ StartRestoringUI f87488d;

    /* renamed from: e */
    public final /* synthetic */ j0 f87489e;

    /* renamed from: f */
    public final /* synthetic */ q0 f87490f;

    /* renamed from: g */
    public final /* synthetic */ i0 f87491g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(StartRestoringUI startRestoringUI, j0 j0Var, q0 q0Var, i0 i0Var) {
        super(0);
        this.f87488d = startRestoringUI;
        this.f87489e = j0Var;
        this.f87490f = q0Var;
        this.f87491g = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StartRestoringUI startRestoringUI = this.f87488d;
        StartRestoringUI.RestoreTaskStatusView restoreTaskStatusView = startRestoringUI.f87464e;
        if (restoreTaskStatusView == null) {
            o.o("statueView");
            throw null;
        }
        com.tencent.wechat.aff.affroam.g gVar = startRestoringUI.f87466g;
        if (gVar == null) {
            o.o("mPkgInfo");
            throw null;
        }
        restoreTaskStatusView.v(gVar, this.f87489e, this.f87490f, this.f87491g);
        return f0.f319900a;
    }
}
