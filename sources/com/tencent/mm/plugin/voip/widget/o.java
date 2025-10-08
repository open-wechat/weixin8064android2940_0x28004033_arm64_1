package com.tencent.mm.plugin.voip.widget;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.plugin.voip.ui.VoipViewFragment;
import com.tencent.mm.plugin.voip.ui.t0;
import com.tencent.mm.sdk.platformtools.a3;
import nd4.n0;
import nt0.x1;
import p53.u0;

/* loaded from: classes13.dex */
public class o implements com.tencent.mm.plugin.voip.ui.e {

    /* renamed from: a */
    public final /* synthetic */ Intent f167146a;

    /* renamed from: b */
    public final /* synthetic */ k f167147b;

    public o(k kVar, Intent intent) {
        this.f167147b = kVar;
        this.f167146a = intent;
    }

    @Override // com.tencent.mm.plugin.voip.ui.e
    public boolean a() {
        k kVar = this.f167147b;
        if (!kVar.f167124n) {
            return n0.f(kVar.f167122i) || n0.h(kVar.f167122i);
        }
        String string = a3.f181960a.getString(R.string.kde);
        k kVar2 = this.f167147b;
        Intent intent = this.f167146a;
        u0 u0Var = (u0) bv4.n0.c(u0.class);
        String strH1 = kVar.f167123m.h1();
        ((o53.a) u0Var).getClass();
        kVar2.g(intent, string, x1.c(strH1), string, false);
        if (n0.f(kVar.f167122i) || n0.h(kVar.f167122i)) {
            kVar.f167120g = true;
            return true;
        }
        ((x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).f(40);
        kVar.b(false);
        return false;
    }

    @Override // com.tencent.mm.plugin.voip.ui.e
    public void b() {
        com.tencent.mm.plugin.voip.ui.g gVar = this.f167147b.f167117d;
        if (gVar != null) {
            gVar.e();
        }
    }

    @Override // com.tencent.mm.plugin.voip.ui.e
    public void c(Intent intent, BaseSmallView baseSmallView) {
        boolean booleanExtra = intent.getBooleanExtra("Voip_Is_Talking", false);
        k kVar = this.f167147b;
        if (booleanExtra) {
            t0 t0VarDa = yc4.v.da();
            String strA = kVar.a();
            VoipViewFragment voipViewFragment = t0VarDa.f166945a;
            if (voipViewFragment != null) {
                voipViewFragment.f(strA);
            }
        } else {
            t0 t0VarDa2 = yc4.v.da();
            String string = a3.f181960a.getString(R.string.kcf);
            VoipViewFragment voipViewFragment2 = t0VarDa2.f166945a;
            if (voipViewFragment2 != null) {
                voipViewFragment2.e(string);
            }
        }
        if (kVar.f167124n && kVar.f167120g) {
            kVar.f167120g = false;
            kVar.f167118e = baseSmallView;
            kVar.d();
        }
    }

    @Override // com.tencent.mm.plugin.voip.ui.e
    public void d() {
        k kVar = this.f167147b;
        com.tencent.mm.plugin.voip.ui.g gVar = kVar.f167117d;
        if (gVar != null) {
            gVar.b(kVar);
        }
    }
}
