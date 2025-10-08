package fr;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import bv4.w;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.model.a3;
import com.tencent.mm.repairer.config.global.RepairerConfigRecommendDeleteContactTestSwitch;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import d05.z;
import java.util.List;
import kotlin.jvm.internal.o;
import nt0.kc;
import rd5.t0;
import v55.c1;
import wq4.cl6;
import wq4.dl6;

@cv4.b
/* loaded from: classes3.dex */
public class a extends w implements gr.k {
    public gr.l aa(int i16, List list, List list2, String str, String str2) {
        return new a3(i16, list, list2, str, str2);
    }

    public void da(Context context, final gr.j jVar) {
        o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        final c4 c4VarI3 = ((j) zVar.a((AppCompatActivity) context).a(j.class)).I3();
        ((t0) t0.f344539d).g(new Runnable() { // from class: fr.a$$a
            /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    r8 = this;
                    com.tencent.mm.ui.widget.dialog.c4 r0 = r1
                    gr.j r1 = r2
                    int r2 = nt0.b2.n()
                    r3 = 9990(0x2706, float:1.3999E-41)
                    r4 = 0
                    r5 = 1
                    if (r2 >= r3) goto L20
                    v55.c1 r2 = v55.c1.f378898a
                    com.tencent.mm.repairer.config.global.RepairerConfigRecommendDeleteContactTestSwitch r3 = new com.tencent.mm.repairer.config.global.RepairerConfigRecommendDeleteContactTestSwitch
                    r3.<init>()
                    int r2 = r2.g(r3)
                    if (r2 != r5) goto L1d
                    r2 = r5
                    goto L1e
                L1d:
                    r2 = r4
                L1e:
                    if (r2 == 0) goto L44
                L20:
                    qy1.d r2 = qy1.d.g()
                    com.tencent.mm.repairer.config.global.RepairerConfigRecommendDeleteContactFeatureSwitch r3 = new com.tencent.mm.repairer.config.global.RepairerConfigRecommendDeleteContactFeatureSwitch
                    r3.<init>()
                    int r2 = r2.c(r3)
                    if (r2 != r5) goto L31
                    r2 = r5
                    goto L32
                L31:
                    r2 = r4
                L32:
                    java.lang.Boolean r3 = java.lang.Boolean.valueOf(r2)
                    java.lang.Object[] r3 = new java.lang.Object[]{r3}
                    java.lang.String r6 = "MicroMsg.ContactStorageLogic"
                    java.lang.String r7 = "recommendDeleteContactFeatureSwitch() called result:%s"
                    com.tencent.mm.sdk.platformtools.m2.j(r6, r7, r3)
                    if (r2 == 0) goto L44
                    r4 = r5
                L44:
                    rd5.u0 r2 = rd5.t0.f344539d
                    fr.a$$b r3 = new fr.a$$b
                    r3.<init>()
                    rd5.t0 r2 = (rd5.t0) r2
                    r2.B(r3)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: fr.a$$a.run():void");
            }
        });
    }

    public void fa(Context context, int i16, String str, gr.i iVar) {
        o.g(context, "context");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n nVar = (n) zVar.a((AppCompatActivity) context).a(n.class);
        b bVar = new b(this, iVar);
        nVar.getClass();
        m2.j("MicroMsg.VerifyUserPreCheckUIC", "verifyUserPreCheckRequest() called", null);
        AppCompatActivity activity = nVar.getActivity();
        int i17 = c4.f198366n;
        b4 b4Var = new b4(activity);
        b4Var.f198353c = nVar.getString(R.string.ggc);
        b4Var.f198357g = 2;
        b4Var.f198355e = true;
        nVar.f232887d = b4Var.c();
        boolean z16 = c1.f378898a.g(new RepairerConfigRecommendDeleteContactTestSwitch()) == 1;
        cl6 cl6Var = new cl6();
        cl6Var.f396550d = i16;
        if (z16) {
            str = "test";
        } else if (str == null) {
            str = "";
        }
        cl6Var.f396551e = str;
        String str2 = "contacts_max_limit_sort_sessionid_" + kc.c();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 11568;
        lVar.f66576c = "/cgi-bin/micromsg-bin/verifyuserprecheck";
        lVar.f66574a = cl6Var;
        lVar.f66575b = new dl6();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar2 = new com.tencent.mm.modelbase.i();
        iVar2.k(oVarA);
        iVar2.j().K(new m(nVar, bVar, str2));
    }
}
