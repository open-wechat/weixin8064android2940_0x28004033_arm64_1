package com.tencent.mm.plugin.backup.roambackup.ui.pkg;

import com.tencent.mm.plugin.backup.roambackup.ui.pkg.StartBackupIngUI;
import com.tencent.wechat.aff.affroam.q0;
import jh1.i0;
import jh1.j0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ StartBackupIngUI f87473d;

    /* renamed from: e */
    public final /* synthetic */ j0 f87474e;

    /* renamed from: f */
    public final /* synthetic */ q0 f87475f;

    /* renamed from: g */
    public final /* synthetic */ i0 f87476g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(StartBackupIngUI startBackupIngUI, j0 j0Var, q0 q0Var, i0 i0Var) {
        super(0);
        this.f87473d = startBackupIngUI;
        this.f87474e = j0Var;
        this.f87475f = q0Var;
        this.f87476g = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        StartBackupIngUI startBackupIngUI = this.f87473d;
        StartBackupIngUI.BackupTaskStatusView backupTaskStatusView = startBackupIngUI.f87458f;
        if (backupTaskStatusView == null) {
            o.o("statueView");
            throw null;
        }
        com.tencent.wechat.aff.affroam.g gVar = startBackupIngUI.f87460h;
        if (gVar == null) {
            o.o("mPkgInfo");
            throw null;
        }
        backupTaskStatusView.v(gVar, this.f87474e, this.f87475f, this.f87476g);
        return f0.f319900a;
    }
}
