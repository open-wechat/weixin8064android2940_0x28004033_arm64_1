package gg1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.backuppcui.BackupPcUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes14.dex */
public class j1 implements zf1.d {

    /* renamed from: d */
    public final /* synthetic */ BackupPcUI f246846d;

    public j1(BackupPcUI backupPcUI) {
        this.f246846d = backupPcUI;
    }

    /* JADX WARN: Removed duplicated region for block: B:207:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x057d  */
    @Override // zf1.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D(int r17) {
        /*
            Method dump skipped, instructions count: 2076
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gg1.j1.D(int):void");
    }

    @Override // zf1.e
    public void H() {
    }

    @Override // zf1.d
    public void O3() {
        int i16 = fg1.c.i().j().f228972a;
        m2.j("MicroMsg.BackupPcUI", "onBackupPcUpdateUICallback onBackupPcStart, commandMode[%d]", Integer.valueOf(i16));
        if (i16 == 1) {
            fg1.c.i().e().f444539a = 11;
            boolean z16 = x8.f182599a;
            D(11);
            return;
        }
        if (i16 == 2) {
            fg1.c.i().e().f444539a = 21;
            boolean z17 = x8.f182599a;
            D(21);
        } else if (i16 == 3) {
            fg1.c.i().e().f444539a = 12;
            boolean z18 = x8.f182599a;
            D(12);
        } else {
            if (i16 != 4) {
                return;
            }
            fg1.c.i().e().f444539a = 22;
            boolean z19 = x8.f182599a;
            D(22);
        }
    }

    public final void a(int i16) {
        BackupPcUI backupPcUI = this.f246846d;
        if (2 == i16 || 4 == i16) {
            backupPcUI.f87053n.setImageResource(R.drawable.bwp);
        } else {
            backupPcUI.f87053n.setImageResource(R.drawable.bwm);
        }
    }

    public final void b() {
        BackupPcUI backupPcUI = this.f246846d;
        backupPcUI.f87052m.setText(R.string.a7g);
        backupPcUI.f87052m.setOnClickListener(new v0(this));
    }

    public final void c() {
        BackupPcUI backupPcUI = this.f246846d;
        backupPcUI.f87052m.setText(R.string.a7l);
        backupPcUI.f87052m.setOnClickListener(new w0(this));
    }
}
