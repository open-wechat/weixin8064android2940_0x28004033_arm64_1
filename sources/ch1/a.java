package ch1;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import i40.f0;

/* loaded from: classes.dex */
public final class a implements f0 {
    @Override // i40.f0
    public void fail() {
        m2.e("MicroMsg.RoamBackupLiteAppManager", "start LiteApp failed", null);
    }

    @Override // i40.f0
    public void success() {
        a3.f181960a.getSharedPreferences("BACKUP_CONFIG", 4).edit().putString("last_backup_query", b.f23801a).apply();
        m2.j("MicroMsg.RoamBackupLiteAppManager", oa.b.SUCCESS, null);
    }
}
