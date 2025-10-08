package com.tencent.mm.plugin.backup.roambackup.ui.pkg;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.StartBackupIngUI;
import jh1.f0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes7.dex */
public final class b extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ StartBackupIngUI f87470d;

    /* renamed from: e */
    public final /* synthetic */ float f87471e;

    /* renamed from: f */
    public final /* synthetic */ f0 f87472f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(StartBackupIngUI startBackupIngUI, float f16, f0 f0Var) {
        super(0);
        this.f87470d = startBackupIngUI;
        this.f87471e = f16;
        this.f87472f = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StartBackupIngUI.BackupTaskStatusView backupTaskStatusView = this.f87470d.f87458f;
        if (backupTaskStatusView != null) {
            backupTaskStatusView.u(this.f87471e, this.f87472f);
            return oh5.f0.f319900a;
        }
        o.o("statueView");
        throw null;
    }
}
