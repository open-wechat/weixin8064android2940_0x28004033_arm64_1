package com.tencent.mm.plugin.dbbackup;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dv0.f1;
import ur.b1;

/* loaded from: classes9.dex */
public class d0 implements f1 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f91476a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f91477b;

    public d0(Context context) {
        this.f91477b = context;
    }

    @Override // dv0.f1
    public void a(boolean z16) {
        boolean z17;
        Context context = this.f91477b;
        if (this.f91476a || z16) {
            return;
        }
        try {
            for (Display display : ((DisplayManager) context.getApplicationContext().getSystemService("display")).getDisplays()) {
                if (display.getState() == 2) {
                    z17 = true;
                    break;
                }
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.SubCoreDBBackup", th6, "Fail to fetch status of displays.", new Object[0]);
        }
        z17 = false;
        if (z17) {
            return;
        }
        VoipEvent voipEvent = new VoipEvent();
        voipEvent.f52286g.f214525b = 2;
        voipEvent.e();
        if (voipEvent.f52287h.f214616b || gp.b.H()) {
            return;
        }
        this.f91476a = true;
        m2.j("MicroMsg.SubCoreDBBackup", "app is background now, i can kill quietly", null);
        ((b1) qp4.p.f338844a).a(context, false);
    }
}
