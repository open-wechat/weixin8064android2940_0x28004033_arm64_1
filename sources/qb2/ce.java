package qb2;

import android.os.Message;

/* loaded from: classes3.dex */
public final class ce implements com.tencent.mm.sdk.platformtools.n3 {

    /* renamed from: d */
    public final /* synthetic */ de f334247d;

    /* renamed from: e */
    public final /* synthetic */ Runnable f334248e;

    public ce(de deVar, Runnable runnable) {
        this.f334247d = deVar;
        this.f334248e = runnable;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = it.what;
        de deVar = this.f334247d;
        deVar.getClass();
        if (i16 == 1) {
            Object obj = it.obj;
            if (obj instanceof Long) {
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Long");
                long jLongValue = ((Long) obj).longValue();
                this.f334247d.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SingleTaskLooper", this.f334247d.f334273a + " MSG_DISPATCH finish:" + this.f334247d.f334274b + " delay:" + jLongValue, null);
                if (this.f334247d.f334274b) {
                    this.f334247d.f334276d.sendEmptyMessageDelayed(0, jLongValue);
                    this.f334247d.f334274b = false;
                }
            }
        } else if (i16 == 2) {
            deVar.f334274b = true;
            this.f334247d.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SingleTaskLooper", this.f334247d.f334273a + " MSG_FINISH finish:" + this.f334247d.f334274b, null);
        } else if (i16 == 0) {
            this.f334247d.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SingleTaskLooper", this.f334247d.f334273a + " MSG_RUN finish:" + this.f334247d.f334274b, null);
            Runnable runnable = this.f334248e;
            if (runnable != null) {
                runnable.run();
            }
        } else {
            this.f334247d.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SingleTaskLooper", this.f334247d.f334273a + " invalid msg:" + it.what, null);
        }
        return true;
    }
}
