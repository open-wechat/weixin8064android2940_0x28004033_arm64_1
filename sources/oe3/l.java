package oe3;

import android.content.Intent;
import com.tencent.mm.plugin.performance.elf.ElfCheckRequest;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class l implements Runnable {
    public l(k kVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.ProcessElf", "send check broadcast!", null);
        ElfCheckRequest elfCheckRequest = new ElfCheckRequest();
        elfCheckRequest.f144165d = o.f319190b;
        Intent intent = new Intent("ACTION_ELF_CHECK");
        intent.putExtra("MicroMsg.ElfCheckRequest", elfCheckRequest);
        intent.setPackage(a3.f181961b);
        a3.f181960a.sendBroadcast(intent);
        o.f319192d.postDelayed(this, o.f319190b);
    }
}
