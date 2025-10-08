package oe3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.plugin.performance.elf.ElfCheckResponse;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes6.dex */
public final class n extends BroadcastReceiver {
    public n(k kVar) {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean z16;
        if (!"ACTION_ELF_CHECK_RESPONSE".equals(intent.getAction())) {
            if ("com.tencent.mm.MMUIModeManager".equals(intent.getAction())) {
                m2.j("MicroMsg.ProcessElf", "restart mm for uimode change!", null);
                new Handler(Looper.getMainLooper()).postDelayed(new m(this, context), 500L);
                return;
            }
            return;
        }
        ElfCheckResponse elfCheckResponse = (ElfCheckResponse) intent.getParcelableExtra("MicroMsg.ElfCheckResponse");
        if (elfCheckResponse == null) {
            m2.j("MicroMsg.ProcessElf", "[onReceive] response is null!", null);
            return;
        }
        if (!elfCheckResponse.f144167e) {
            o.f319192d.removeCallbacksAndMessages(null);
        }
        q3 q3Var = o.f319192d;
        boolean z17 = elfCheckResponse.f144167e;
        if (z17 && elfCheckResponse.f144166d && elfCheckResponse.f144169g) {
            q3Var.postDelayed(new e(elfCheckResponse, context), elfCheckResponse.f144173n);
            z16 = true;
        } else {
            m2.s("MicroMsg.ElfCheckResponse", "can't call process[%s]", elfCheckResponse.f144171i);
            z16 = false;
        }
        m2.j("MicroMsg.ProcessElf", "[onReceive] %s, isEnable:%s, CHECK_TIME:%s", Boolean.valueOf(z16), Boolean.valueOf(z17), Long.valueOf(o.f319190b));
    }
}
