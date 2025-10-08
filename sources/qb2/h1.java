package qb2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jf;
import com.tencent.mm.ui.MMActivity;
import wq4.a02;
import wq4.al2;
import wq4.rq0;
import wq4.u61;
import wq4.x61;

/* loaded from: classes3.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e4 f334421d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f334422e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f334423f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f334424g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.u f334425h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(e4 e4Var, long j16, Context context, int i16, di5.u uVar) {
        super(0);
        this.f334421d = e4Var;
        this.f334422e = j16;
        this.f334423f = context;
        this.f334424g = i16;
        this.f334425h = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        e4 e4Var;
        k4 k4Var;
        String str;
        Intent intent;
        String stringExtra;
        e4 e4Var2 = this.f334421d;
        a02 a02VarH = e4Var2.H(((zd2.x0) e4Var2.l(zd2.x0.class)).f444317q.getLong(0));
        Long l16 = v52.y1.f378745l;
        if (l16 != null && l16.longValue() == 0) {
            long j16 = this.f334422e;
            v52.y1.f378745l = Long.valueOf(j16);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveDataLoader", "setLiveReportObj " + ah0.v.t(j16) + ", refObjectId:" + ah0.v.t(a02VarH.getLong(9)), null);
            v52.y1.f378744k = a02VarH;
        }
        String strN0 = md2.k4.f304092a.n0("sessionBuffer");
        if (strN0 == null) {
            strN0 = "";
        }
        a02VarH.set(12, strN0);
        Context context = this.f334423f;
        if (context != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            jf jfVar = (jf) zVar.a((AppCompatActivity) context).e(jf.class);
            if (jfVar != null) {
                jfVar.f126768d = a02VarH;
            }
        }
        boolean z16 = context instanceof Activity;
        Activity activity = z16 ? (Activity) context : null;
        String str2 = (activity == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("key_enter_live_param_source_web_url")) == null) ? "" : stringExtra;
        Activity activity2 = z16 ? (Activity) context : null;
        Intent intent2 = activity2 != null ? activity2.getIntent() : null;
        if (intent2 != null && intent2.getBooleanExtra("intent_key_ignore_back", false)) {
            com.tencent.mm.sdk.platformtools.m2.j(e4Var2.f334293d, "remove INTENT_KEY_IGNORE_BACK", null);
            intent2.removeExtra("intent_key_ignore_back");
        }
        long j17 = ((zd2.x0) e4Var2.l(zd2.x0.class)).f444317q.getLong(0);
        byte[] bArr = ((zd2.x0) e4Var2.l(zd2.x0.class)).f444314n;
        String strF = np2.c.f(e4Var2.f334292c);
        long j18 = ((zd2.x0) e4Var2.l(zd2.x0.class)).f444313m;
        String str3 = ((zd2.x0) e4Var2.l(zd2.x0.class)).f444321u;
        String str4 = ((zd2.x0) e4Var2.l(zd2.x0.class)).f444322v;
        ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).getClass();
        int integer = k12.b.f285577e.u1().getInteger(4);
        String str5 = ((zd2.v0) e4Var2.l(zd2.v0.class)).f444193o4;
        int i16 = ((zd2.v0) e4Var2.l(zd2.v0.class)).f444200p4;
        al2 al2Var = e4Var2.f334292c;
        x61 x61Var = ((zd2.v0) e4Var2.l(zd2.v0.class)).Y4;
        ei0.v0 v0Var = nc.f334685c;
        String str6 = v0Var != null ? v0Var.Y : null;
        xd2.n nVar = nc.D;
        rb2.w wVar = new rb2.w(j17, bArr, strF, j18, this.f334424g, str3, str4, str5, i16, al2Var, 0, x61Var, str6, (nVar == null || (k4Var = nVar.f422710f) == null || (str = k4Var.f334558x) == null) ? "" : str, integer, ((zd2.x0) e4Var2.l(zd2.x0.class)).f444324x, a02VarH, ((zd2.x0) e4Var2.l(zd2.x0.class)).f444311h, 0, str2, null, ((zd2.v0) e4Var2.l(zd2.v0.class)).f444137d6, nc.R, 1311744, null);
        if (context != null) {
            d05.z zVar2 = d05.z.f207384a;
            boolean z17 = context instanceof AppCompatActivity;
            if (!z17) {
                throw new IllegalStateException("Check failed.".toString());
            }
            AppCompatActivity appCompatActivity = (AppCompatActivity) context;
            wd2.e6 e6Var = (wd2.e6) zVar2.a(appCompatActivity).a(wd2.e6.class);
            u61 u61Var = wVar.f344067w;
            e6Var.C3(u61Var);
            if (!z17) {
                throw new IllegalStateException("Check failed.".toString());
            }
            wd2.e6 e6Var2 = (wd2.e6) zVar2.a(appCompatActivity).a(wd2.e6.class);
            e4Var = e4Var2;
            e6Var2.D3(((zd2.x0) e4Var.l(zd2.x0.class)).f444311h, (rq0) u61Var.getCustom(1));
        } else {
            e4Var = e4Var2;
        }
        ma5.g gVarJ = wVar.j();
        gVarJ.K(new g1(this.f334421d, this.f334422e, this.f334425h, this.f334424g));
        if (e4Var.J() != null && (e4Var.J() instanceof MMActivity) && !((zd2.l2) e4Var.l(zd2.l2.class)).f443923g) {
            Context contextJ = e4Var.J();
            kotlin.jvm.internal.o.e(contextJ, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ.m((MMActivity) contextJ);
        }
        return oh5.f0.f319900a;
    }
}
