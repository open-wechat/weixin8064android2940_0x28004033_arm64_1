package ee2;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.assist.s8;
import com.tencent.mm.plugin.finder.assist.u8;
import com.tencent.mm.plugin.finder.assist.z8;

/* loaded from: classes3.dex */
public final class g2 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r2 f220622a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f220623b;

    public g2(r2 r2Var, int i16) {
        this.f220622a = r2Var;
        this.f220623b = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_LIVE_FINISH_MANUAL", true);
        r2 r2Var = this.f220622a;
        td2.b bVar = r2Var.f389178c;
        if (bVar != null) {
            bVar.statusChange(aj0.b.H, bundle);
        }
        boolean z17 = ((zd2.v0) r2Var.c(zd2.v0.class)).O4;
        z8 z8Var = z8.f97262a;
        if (z17) {
            u8 u8Var = u8.f97112a;
            s8.f97066b = 0;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.z(u8.f97115d, 1141L);
            tb2.e eVar = r2Var.f389186a;
            int i16 = this.f220623b;
            StringBuilder sb6 = new StringBuilder("0-vBitrate:");
            sh0.w wVar = sh0.w.f356154a;
            sb6.append(sh0.w.f356156c);
            z8Var.b(eVar, q81.b.CTRL_INDEX, i16, "externalErrorClose", sb6.toString());
            return;
        }
        u8 u8Var2 = u8.f97112a;
        s8.f97066b = 0;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(u8.f97115d, 1131L);
        tb2.e eVar2 = r2Var.f389186a;
        int i17 = this.f220623b;
        StringBuilder sb7 = new StringBuilder("0-vBitrate:");
        sh0.w wVar2 = sh0.w.f356154a;
        sb7.append(sh0.w.f356156c);
        z8Var.b(eVar2, 1131, i17, "secondaryErrorClose", sb7.toString());
    }
}
