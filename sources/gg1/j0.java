package gg1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.backup.backuppcui.BackupPcUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class j0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ int f246845d;

    public j0(BackupPcUI backupPcUI, int i16) {
        this.f246845d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BackupPcUI", "low battery, user click sure. battery:%d", Integer.valueOf(this.f246845d));
    }
}
