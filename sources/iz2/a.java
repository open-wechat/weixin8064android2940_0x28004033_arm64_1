package iz2;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.kidswatch.ui.reg.KidsWatchRegGetInfoUI;
import com.tencent.mm.sdk.platformtools.g5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import java.io.IOException;
import java.util.TimeZone;
import rg0.j1;
import tq4.tg;
import wq4.hs6;
import wq4.ib5;
import wq4.nh5;

/* loaded from: classes11.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ KidsWatchRegGetInfoUI f275200d;

    /* renamed from: e */
    public final /* synthetic */ String f275201e;

    public a(KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI, String str) {
        this.f275200d = kidsWatchRegGetInfoUI;
        this.f275201e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        String str;
        Bitmap bitmap;
        String str2 = this.f275201e;
        int i17 = KidsWatchRegGetInfoUI.f134664u;
        KidsWatchRegGetInfoUI kidsWatchRegGetInfoUI = this.f275200d;
        kidsWatchRegGetInfoUI.getClass();
        j1.d().a(145, kidsWatchRegGetInfoUI);
        String string = kidsWatchRegGetInfoUI.K6().f234346m.getText().toString();
        int length = string.length() - 1;
        int i18 = 0;
        boolean z16 = false;
        while (i18 <= length) {
            boolean z17 = kotlin.jvm.internal.o.i(string.charAt(!z16 ? i18 : length), 32) <= 0;
            if (z16) {
                if (!z17) {
                    break;
                } else {
                    length--;
                }
            } else if (z17) {
                i18++;
            } else {
                z16 = true;
            }
        }
        String strH = g5.h(string.subSequence(i18, length + 1).toString());
        String str3 = kidsWatchRegGetInfoUI.f134667g;
        if (str3 == null || kidsWatchRegGetInfoUI.f134668h == null || kotlin.jvm.internal.o.b(strH, str3) || !kotlin.jvm.internal.o.b(strH, kidsWatchRegGetInfoUI.f134668h)) {
            String str4 = kidsWatchRegGetInfoUI.f134667g;
            i16 = (str4 == null || (str = kidsWatchRegGetInfoUI.f134668h) == null || kotlin.jvm.internal.o.b(str, str4) || kotlin.jvm.internal.o.b(strH, kidsWatchRegGetInfoUI.f134668h)) ? 0 : 2;
        } else {
            i16 = 1;
        }
        m2.j("MicroMsg.KidsWatchRegGetInfoUI", "checkMobileStateFun, adJust:" + i16 + ", opCode:22, " + kidsWatchRegGetInfoUI.f134670m, null);
        ((nt.a) ((ot.e) n0.c(ot.e.class))).getClass();
        qu0.g gVar = new qu0.g(str2, 22, "", 0, "");
        ((tg) gVar.f340166d.getReqObj()).f366669a.f412486s = kidsWatchRegGetInfoUI.f134670m;
        v0 v0Var = gVar.f340166d;
        ((tg) v0Var.getReqObj()).f366669a.f412487t = i16;
        xc3.r rVar = xc3.r.INSTANCE;
        if (rVar.Sd("ie_reg")) {
            rVar.W6("ie_reg");
        }
        ib5 ib5Var = new ib5();
        ib5Var.f401449d = kidsWatchRegGetInfoUI.K6().f234347n.getText().toString();
        if (kidsWatchRegGetInfoUI.f134672o && (bitmap = kidsWatchRegGetInfoUI.f134673p) != null && !bitmap.isRecycled()) {
            ib5Var.f401451f = z2.b(com.tencent.mm.sdk.platformtools.x.a(kidsWatchRegGetInfoUI.f134673p));
        }
        ib5Var.f401452g = str2;
        ib5Var.f401453h = x8.j0();
        String id6 = TimeZone.getDefault().getID();
        ib5Var.f401454i = id6;
        m2.j("MicroMsg.KidsWatchRegGetInfoUI", "%s,%s", ib5Var.f401453h, id6);
        hs6 hs6Var = new hs6();
        nh5 nh5Var = new nh5();
        nh5Var.d(rVar.mg("ie_reg"));
        hs6Var.f401005d = nh5Var;
        nh5 nh5Var2 = new nh5();
        nh5Var2.d(rVar.Ug("ce_reg"));
        hs6Var.f401006e = nh5Var2;
        nh5 nh5Var3 = new nh5();
        nh5Var3.d(rVar.Q2(16));
        hs6Var.f401007f = nh5Var3;
        nh5 nh5Var4 = new nh5();
        nh5Var4.d(rVar.J8());
        hs6Var.f401011m = nh5Var4;
        try {
            nh5 nh5Var5 = new nh5();
            nh5Var5.d(ib5Var.toByteArray());
            hs6Var.f401008g = nh5Var5;
        } catch (IOException e16) {
            m2.n("MicroMsg.KidsWatchRegGetInfoUI", e16, "convert to byte error ! %s", e16.getMessage());
        }
        gVar.U(hs6Var);
        String str5 = kidsWatchRegGetInfoUI.f134665e;
        if (str5 == null) {
            kotlin.jvm.internal.o.o("loginUrl");
            throw null;
        }
        ((tg) v0Var.getReqObj()).f366669a.C = str5;
        j1.d().g(gVar);
        String string2 = kidsWatchRegGetInfoUI.K6().f234346m.getText().toString();
        int length2 = string2.length() - 1;
        int i19 = 0;
        boolean z18 = false;
        while (i19 <= length2) {
            boolean z19 = kotlin.jvm.internal.o.i(string2.charAt(!z18 ? i19 : length2), 32) <= 0;
            if (z18) {
                if (!z19) {
                    break;
                } else {
                    length2--;
                }
            } else if (z19) {
                i19++;
            } else {
                z18 = true;
            }
        }
        kidsWatchRegGetInfoUI.f134667g = g5.h(string2.subSequence(i19, length2 + 1).toString());
        kidsWatchRegGetInfoUI.f134670m++;
    }
}
