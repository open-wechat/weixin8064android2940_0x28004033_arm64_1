package bh3;

import android.content.SharedPreferences;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;

/* loaded from: classes6.dex */
public class q3 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReadMailUI f16096d;

    public q3(ReadMailUI readMailUI) {
        this.f16096d = readMailUI;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCLong iPCLong = (IPCLong) obj;
        ReadMailUI readMailUI = this.f16096d;
        if (readMailUI.isFinishing() || readMailUI.isDestroyed()) {
            return;
        }
        long j16 = iPCLong.f64405d;
        readMailUI.F = j16;
        if (j16 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ReadMailUI", "doAddDownloadTask fail, downloadId = %d ", Long.valueOf(j16));
            return;
        }
        SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("QQMAIL", 4);
        readMailUI.K = sharedPreferences;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putLong("qqmail_downloadid", readMailUI.F).commit();
        }
        readMailUI.f145710J = 1;
        com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.a3.f181961b, new IPCLong(readMailUI.F), wg3.d.class, new b4(readMailUI));
    }
}
