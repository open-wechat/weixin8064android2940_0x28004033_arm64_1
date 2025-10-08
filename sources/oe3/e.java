package oe3;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.performance.elf.ElfCallUpReceiver;
import com.tencent.mm.plugin.performance.elf.ElfCheckResponse;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f319183d;

    /* renamed from: e */
    public final /* synthetic */ ElfCheckResponse f319184e;

    public e(ElfCheckResponse elfCheckResponse, Context context) {
        this.f319184e = elfCheckResponse;
        this.f319183d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        ElfCheckResponse elfCheckResponse = this.f319184e;
        m2.j("MicroMsg.ElfCheckResponse", "call this response %s", elfCheckResponse.toString());
        Context context = this.f319183d;
        Intent intent = new Intent(context, (Class<?>) ElfCallUpReceiver.class);
        intent.setAction(ElfCallUpReceiver.class.getName());
        Bundle bundle = elfCheckResponse.f144174o;
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        context.sendBroadcast(intent);
    }
}
