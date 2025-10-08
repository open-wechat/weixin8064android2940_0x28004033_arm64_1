package com.tencent.mm.plugin.backup.backupui;

import android.content.res.Resources;
import com.tencent.mm.modelsimple.h1;
import com.tencent.mm.plugin.backup.backupmoveui.BackupMoveChooseUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PLong;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import fg1.c;
import fg1.c0;
import fg1.d;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rg1.e;
import rg1.j;
import zf1.l;
import zf1.m;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/backup/backupui/PCChooseConversationUI;", "Lcom/tencent/mm/plugin/backup/backupmoveui/BackupMoveChooseUI;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes14.dex */
public final class PCChooseConversationUI extends BackupMoveChooseUI {
    @Override // com.tencent.mm.plugin.backup.backupmoveui.BackupMoveChooseUI
    public void Q6() {
        LinkedList linkedListA = this.f86990f.a(new PLong(), new PInt());
        c.i().l().b(l.u(linkedListA));
        m2.j("MicroMsg.ChooseConversationUI", "initView OnMenuItemClickListener startbackup choose records finish, selectedConversation size[%d], timeMode[%d], startTime[%d], endTime[%d], contentType[%d]", Integer.valueOf(linkedListA.size()), Integer.valueOf(this.f87003v), Long.valueOf(this.f87005x), Long.valueOf(this.f87006y), Integer.valueOf(this.f87004w));
        j jVarM = c.i().m();
        o.f(jVarM, "getMoveChooseServer(...)");
        jVarM.c(linkedListA);
        if (b7().f228979h) {
            b7().e(b7().g());
            c.i().e().f444539a = 12;
            boolean z16 = x8.f182599a;
            c.i().l().c(linkedListA.size());
            W6(linkedListA);
        } else {
            c.i().e().f444539a = 12;
            boolean z17 = x8.f182599a;
            h1.M("weixin", 17);
        }
        finish();
    }

    @Override // com.tencent.mm.plugin.backup.backupmoveui.BackupMoveChooseUI
    public e S6() {
        j jVarM = c.i().m();
        o.f(jVarM, "getMoveChooseServer(...)");
        return jVarM;
    }

    @Override // com.tencent.mm.plugin.backup.backupmoveui.BackupMoveChooseUI
    public m T6() {
        c0 c0VarL = c.i().l();
        o.f(c0VarL, "getBackupPcServer(...)");
        return c0VarL;
    }

    @Override // com.tencent.mm.plugin.backup.backupmoveui.BackupMoveChooseUI
    public void W6(LinkedList selectedConversation) {
        o.g(selectedConversation, "selectedConversation");
        g0 g0Var = g0.INSTANCE;
        g0Var.idkeyStat(400L, 8L, 1L, false);
        g0Var.c(13735, 10, Integer.valueOf(b7().f228986o));
        int i16 = this.f87003v;
        if (i16 == 1 && this.f87004w == 1) {
            g0Var.idkeyStat(400L, 32L, 1L, false);
            g0Var.idkeyStat(400L, 35L, 1L, false);
            g0Var.c(13735, 13, Integer.valueOf(b7().f228986o));
        } else if (i16 == 1) {
            g0Var.idkeyStat(400L, 32L, 1L, false);
            g0Var.c(13735, 11, Integer.valueOf(b7().f228986o));
        } else if (this.f87004w == 1) {
            g0Var.idkeyStat(400L, 35L, 1L, false);
            g0Var.c(13735, 12, Integer.valueOf(b7().f228986o));
        }
    }

    public final d b7() {
        d dVarJ = c.i().j();
        o.f(dVarJ, "getBackupPcProcessMgr(...)");
        return dVarJ;
    }

    @Override // com.tencent.mm.plugin.backup.backupmoveui.BackupMoveChooseUI, com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        if (getIntent().getBooleanExtra("KEY_IS_BACKUP", false)) {
            this.H = true;
        }
        super.initView();
    }
}
