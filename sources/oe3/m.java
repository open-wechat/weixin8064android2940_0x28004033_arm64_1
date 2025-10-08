package oe3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.performance.elf.ElfCallUpReceiver;

/* loaded from: classes6.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f319189d;

    public m(n nVar, Context context) {
        this.f319189d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.f319189d;
        Intent intent = new Intent(context, (Class<?>) ElfCallUpReceiver.class);
        intent.setAction(ElfCallUpReceiver.class.getName());
        context.sendBroadcast(intent);
    }
}
