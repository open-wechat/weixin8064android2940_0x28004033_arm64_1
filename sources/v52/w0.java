package v52;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.tencent.mm.live.api.LiveConfig;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.b12;
import wq4.ix3;
import wq4.jp1;
import wq4.jx3;
import wq4.mx3;
import wq4.tz3;
import wq4.zg0;
import wq4.zx3;

/* loaded from: classes9.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f378691d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f378692e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f1 f378693f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f378694g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Intent f378695h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ zx3 f378696i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ zg0 f378697m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Intent f378698n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ zb5.d0 f378699o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f378700p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(kotlin.jvm.internal.h0 h0Var, Context context, f1 f1Var, kotlin.jvm.internal.h0 h0Var2, Intent intent, zx3 zx3Var, zg0 zg0Var, Intent intent2, zb5.d0 d0Var, kotlin.jvm.internal.h0 h0Var3) {
        super(0);
        this.f378691d = h0Var;
        this.f378692e = context;
        this.f378693f = f1Var;
        this.f378694g = h0Var2;
        this.f378695h = intent;
        this.f378696i = zx3Var;
        this.f378697m = zg0Var;
        this.f378698n = intent2;
        this.f378699o = d0Var;
        this.f378700p = h0Var3;
    }

    @Override // di5.a
    public Object invoke() {
        int integer;
        String string;
        b12 b12Var;
        tz3 tz3Var;
        String string2;
        b12 b12Var2;
        String string3;
        kotlin.jvm.internal.h0 h0Var = this.f378691d;
        CharSequence charSequence = (CharSequence) h0Var.f292782d;
        boolean z16 = charSequence == null || charSequence.length() == 0;
        f1 f1Var = this.f378693f;
        zg0 zg0Var = this.f378697m;
        String str = "";
        kotlin.jvm.internal.h0 h0Var2 = this.f378694g;
        zx3 zx3Var = this.f378696i;
        if (z16 || !kotlin.jvm.internal.o.b(h0Var.f292782d, np2.c.e(this.f378692e))) {
            com.tencent.mm.sdk.platformtools.m2.j(f1Var.f378465d, "enterLiveB visitor", null);
            Intent intent = this.f378698n;
            if (intent == null) {
                intent = new Intent();
            }
            Intent intent2 = intent;
            fk2.e5 e5Var = new fk2.e5();
            e5Var.f230299a = System.currentTimeMillis();
            e5Var.f230304f = false;
            fk2.f5.f230326b = e5Var;
            fk2.k1.f230397d = null;
            fk2.k1.f230395b = 0L;
            fk2.k1.f230396c = 0L;
            fk2.k1.f230398e = false;
            fk2.k1.f230400g = true;
            fk2.j1 j1Var = new fk2.j1();
            j1Var.f230373a = SystemClock.elapsedRealtime();
            fk2.k1.f230397d = j1Var;
            fk2.k1.f230395b = 1L;
            fk2.k1.f230396c = 1L;
            j1Var.f230374b = 0L;
            j1Var.f230375c = 0L;
            j1Var.f230376d = 0L;
            j1Var.f230377e = 0L;
            j1Var.f230378f = 0L;
            ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Te(zx3Var.getLong(1));
            jp1 jp1Var = (jp1) h0Var2.f292782d;
            if (jp1Var != null && 1 == jp1Var.getInteger(2)) {
                jp1 jp1Var2 = (jp1) h0Var2.f292782d;
                string = jp1Var2 != null ? jp1Var2.getString(3) : null;
                if (string == null) {
                    string = "";
                }
                jp1 jp1Var3 = (jp1) h0Var2.f292782d;
                integer = (jp1Var3 == null || (b12Var2 = (b12) jp1Var3.getCustom(9)) == null) ? 1 : b12Var2.getInteger(0);
                jp1 jp1Var4 = (jp1) h0Var2.f292782d;
                tz3Var = jp1Var4 != null ? (tz3) jp1Var4.getCustom(23) : null;
                jp1 jp1Var5 = (jp1) h0Var2.f292782d;
                b12Var = jp1Var5 != null ? (b12) jp1Var5.getCustom(9) : null;
            } else {
                integer = 1;
                string = "";
                b12Var = null;
                tz3Var = null;
            }
            ph0.g gVar = new ph0.g();
            gVar.f327125a = 1;
            gVar.f327127c = zx3Var.getLong(1);
            gVar.f327140p = zx3Var.getString(2);
            gVar.f327133i = string;
            gVar.f327134j = integer;
            gVar.f327135k = zx3Var.getLong(0);
            gVar.f327130f = (String) h0Var.f292782d;
            gVar.f327136l = zx3Var.getString(5);
            gVar.f327146v = zx3Var.getString(4);
            gVar.B = tz3Var != null ? tz3Var.toByteArray() : null;
            gVar.C = b12Var != null ? b12Var.toByteArray() : null;
            mx3 mx3Var = (mx3) zg0Var.getCustom(6);
            if (mx3Var != null && (string2 = mx3Var.getString(8)) != null) {
                str = string2;
            }
            gVar.f327147w = str;
            LiveConfig liveConfigA = gVar.a();
            jx3 jx3Var = new jx3();
            jx3Var.set(0, (FinderObject) this.f378700p.f292782d);
            jx3Var.set(1, (jp1) h0Var2.f292782d);
            jx3Var.set(2, (ix3) zg0Var.getCustom(8));
            liveConfigA.V = jx3Var;
            this.f378693f.ya(0, ph5.b0.c(liveConfigA), this.f378697m, intent2, null, this.f378699o, this.f378692e);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(f1Var.f378465d, "enterLiveB anchor", null);
            jp1 jp1Var6 = (jp1) h0Var2.f292782d;
            if (jp1Var6 != null) {
                this.f378695h.putExtra("KEY_PARAMS_SOURCE_TYPE", jp1Var6.getInteger(12));
            }
            s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
            Intent intent3 = this.f378695h;
            Context context = this.f378692e;
            long j16 = zx3Var.getLong(0);
            Long lValueOf = Long.valueOf(zx3Var.getLong(1));
            String string4 = zx3Var.getString(2);
            String str2 = string4 == null ? "" : string4;
            String string5 = zx3Var.getString(5);
            String string6 = zg0Var.getString(0);
            String str3 = string6 == null ? "" : string6;
            String string7 = zx3Var.getString(4);
            mx3 mx3Var2 = (mx3) zg0Var.getCustom(6);
            ((com.tencent.mm.feature.finder.live.v4) x0Var).Ta(intent3, context, j16, lValueOf, str2, string5, str3, string7, (mx3Var2 == null || (string3 = mx3Var2.getString(8)) == null) ? "" : string3);
        }
        return oh5.f0.f319900a;
    }
}
