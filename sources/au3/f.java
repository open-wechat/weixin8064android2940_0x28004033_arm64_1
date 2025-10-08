package au3;

import android.content.Context;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.widget.dialog.i1;
import r53.i3;
import rg0.j1;

/* loaded from: classes4.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f9319d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AdClickActionInfo f9320e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f9321f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f9322g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ n f9323h;

    public f(n nVar, Context context, AdClickActionInfo adClickActionInfo, SnsInfo snsInfo, int i16) {
        this.f9323h = nVar;
        this.f9319d = context;
        this.f9320e = adClickActionInfo;
        this.f9321f = snsInfo;
        this.f9322g = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler$3");
        Context context = this.f9319d;
        if (context != null) {
            try {
                o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
                i1 i1Var = new i1(context, true, 0);
                hw3.p pVar = new hw3.p();
                Context context2 = this.f9319d;
                AdClickActionInfo adClickActionInfo = this.f9320e;
                SnsInfo snsInfo = this.f9321f;
                int i16 = this.f9322g;
                n nVar = this.f9323h;
                SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
                k kVar = nVar.f9350r;
                SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler");
                i1Var.r(pVar.a(context2, adClickActionInfo, i1Var, snsInfo, i16, kVar, o3VarFa), true);
                i1Var.e(true);
                i1Var.u();
            } catch (Throwable th6) {
                m2.e("AdClickActionHandler", th6.toString(), null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.AdClickActionHandler$3");
    }
}
