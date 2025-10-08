package go3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.app.p7;
import com.tencent.mm.autogen.events.ScanMaterialCodeEvent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class t0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ScanMaterialCodeEvent f255036d;

    /* renamed from: e */
    public final /* synthetic */ Context f255037e;

    /* renamed from: f */
    public final /* synthetic */ int f255038f;

    /* renamed from: g */
    public final /* synthetic */ String f255039g;

    /* renamed from: h */
    public final /* synthetic */ int f255040h;

    /* renamed from: i */
    public final /* synthetic */ p f255041i;

    public t0(p pVar, ScanMaterialCodeEvent scanMaterialCodeEvent, Context context, int i16, String str, int i17) {
        this.f255041i = pVar;
        this.f255036d = scanMaterialCodeEvent;
        this.f255037e = context;
        this.f255038f = i16;
        this.f255039g = str;
        this.f255040h = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        ScanMaterialCodeEvent scanMaterialCodeEvent = this.f255036d;
        boolean zK0 = x8.K0(scanMaterialCodeEvent.f52078h.f214399a);
        Context context = this.f255037e;
        p pVar = this.f255041i;
        if (!zK0) {
            if (context != null) {
                co.a.makeText(context, scanMaterialCodeEvent.f52078h.f214399a, 1).show();
            }
            pVar.p(false, null);
        } else if (x8.K0(scanMaterialCodeEvent.f52078h.f214401c)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.QBarStringHandler", "resp url is null!", null);
            pVar.p(false, null);
        } else {
            if (scanMaterialCodeEvent.f52078h.f214400b == 1) {
                ((nb0.q) ((ob0.o) bv4.n0.c(ob0.o.class))).ma(this.f255037e, scanMaterialCodeEvent.f52078h.f214401c, this.f255038f, this.f255039g, this.f255040h, null);
                pVar.p(true, null);
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("rawUrl", scanMaterialCodeEvent.f52078h.f214401c);
            ((p7) com.tencent.mm.plugin.scanner.h1.a()).z(intent, context);
            pVar.p(true, null);
        }
    }
}
