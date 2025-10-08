package qb2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.TextUtils;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.br1;
import wq4.ku1;

/* loaded from: classes3.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final tb2.e f334324a;

    /* renamed from: b, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.view.k0 f334325b;

    /* renamed from: c, reason: collision with root package name */
    public int f334326c;

    /* renamed from: d, reason: collision with root package name */
    public String f334327d;

    /* renamed from: e, reason: collision with root package name */
    public String f334328e;

    /* renamed from: f, reason: collision with root package name */
    public int f334329f;

    /* renamed from: g, reason: collision with root package name */
    public String f334330g;

    /* renamed from: h, reason: collision with root package name */
    public int f334331h;

    /* renamed from: i, reason: collision with root package name */
    public String f334332i;

    /* renamed from: j, reason: collision with root package name */
    public String f334333j;

    /* renamed from: k, reason: collision with root package name */
    public int f334334k;

    /* renamed from: l, reason: collision with root package name */
    public final di5.l f334335l;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.sdk.platformtools.e4 f334336m;

    /* renamed from: n, reason: collision with root package name */
    public final ud2.k f334337n;

    public f0(tb2.e curLiveContext, com.tencent.mm.plugin.finder.live.view.k0 k0Var) {
        kotlin.jvm.internal.o.g(curLiveContext, "curLiveContext");
        this.f334324a = curLiveContext;
        this.f334325b = k0Var;
        this.f334335l = new v(this);
        this.f334336m = new com.tencent.mm.sdk.platformtools.e4("FinderLiveAnchorVerifyManager::Timer", (com.tencent.mm.sdk.platformtools.d4) new u(this), true);
        this.f334337n = new ud2.k(s65.x.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 22.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(qb2.f0 r2, int r3) {
        /*
            com.tencent.mm.sdk.platformtools.e4 r0 = r2.f334336m
            if (r0 == 0) goto Lc
            boolean r0 = r0.e()
            r1 = 1
            if (r0 != r1) goto Lc
            goto Ld
        Lc:
            r1 = 0
        Ld:
            if (r1 == 0) goto L1b
            r2.f334329f = r3
            com.tencent.mm.sdk.platformtools.e4 r2 = r2.f334336m
            if (r2 == 0) goto L21
            r0 = 1000(0x3e8, double:4.94E-321)
            r2.c(r0, r0)
            goto L21
        L1b:
            int r0 = r2.f334329f
            if (r3 >= r0) goto L21
            r2.f334329f = r3
        L21:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.f0.a(qb2.f0, int):void");
    }

    public static final CharSequence b(f0 f0Var, String str, int i16) {
        f0Var.getClass();
        if (str == null || i16 < 0) {
            return null;
        }
        int I = wk5.n0.I(str, "@", 0, false, 6, null);
        String strValueOf = String.valueOf(i16);
        int length = strValueOf.length() + I;
        SpannableString spannableString = new SpannableString(wk5.i0.r(str, "@", strValueOf, false));
        spannableString.setSpan(f0Var.f334337n, I, length, 17);
        return spannableString;
    }

    public static final void c(f0 f0Var, boolean z16) {
        int i16;
        int i17;
        f0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorVerifyManager", "postVerifyRequest: success:" + z16 + ", currentVerifyMode:" + f0Var.f334326c + ", verification_id:" + f0Var.f334327d, null);
        int i18 = f0Var.f334326c;
        if (i18 != 1) {
            if (i18 == 2) {
                i17 = z16 ? 11 : 12;
            } else if (i18 == 3) {
                i17 = z16 ? 21 : 22;
            } else if (i18 == 4) {
                i17 = 23;
            } else if (i18 != 5) {
                i16 = 0;
            } else {
                i17 = z16 ? 32 : 33;
            }
            i16 = i17;
        } else {
            i16 = z16 ? 1 : 2;
        }
        z zVar = (i18 == 3 || i18 == 4) ? new z(z16, f0Var) : null;
        tb2.e eVar = f0Var.f334324a;
        long j16 = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0);
        long j17 = ((zd2.x0) eVar.a(zd2.x0.class)).f444313m;
        String str = f0Var.f334327d;
        if (str == null) {
            str = "";
        }
        new rb2.a2(j16, j17, i16, str, zVar).j();
        int i19 = f0Var.f334326c;
        if (i19 == 1) {
            if (z16) {
                ah0.v.V(new a0(f0Var));
                return;
            }
            return;
        }
        if (i19 != 2) {
            if (i19 == 3) {
                ah0.v.V(new x(f0Var));
                return;
            }
            if (i19 == 4) {
                ah0.v.V(new y(f0Var));
                return;
            } else {
                if (i19 == 5 && z16) {
                    ah0.v.V(new a0(f0Var));
                    return;
                }
                return;
            }
        }
        if (!z16) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            zp2.v0 v0Var = zp2.v0.f446720a;
            Intent intent = new Intent(context, (Class<?>) ((oh5.n) zp2.v0.f446724e).getValue());
            intent.addFlags(872415232);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/model/FinderLiveAnchorVerifyManager", "postVerifyRequest", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/finder/live/model/FinderLiveAnchorVerifyManager", "postVerifyRequest", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorVerifyManager", "gotoVerificationH5: verificationUrl:" + f0Var.f334328e, null);
        if (f0Var.f334328e == null) {
            return;
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = f0Var.f334325b;
        Object context3 = k0Var != null ? k0Var.getContext() : null;
        Activity activity = context3 instanceof Activity ? (Activity) context3 : null;
        if (activity == null) {
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("KEY_URL", f0Var.f334328e);
        ((com.tencent.mm.plugin.finder.assist.j0) ((dz0.na) bv4.n0.c(dz0.na.class))).getClass();
        intent2.setClass(activity, (Class) ((oh5.n) zp2.v0.F).getValue());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent2);
        Collections.reverse(arrayList2);
        Activity activity2 = activity;
        ie0.a.d(activity2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderAnchorVerifyWebviewUI", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(activity2, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderAnchorVerifyWebviewUI", "(Landroid/app/Activity;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final void d(boolean z16) {
        tb2.e liveData = this.f334324a;
        if (z16 && ((zd2.l2) liveData.a(zd2.l2.class)).f443923g) {
            return;
        }
        String string = z16 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e3j) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e3n);
        kotlin.jvm.internal.o.d(string);
        int i16 = this.f334326c;
        if (i16 == 1 || i16 == 2 || i16 == 3 || i16 == 5) {
            md2.k4 k4Var = md2.k4.f304092a;
            kotlin.jvm.internal.o.g(liveData, "liveData");
            ku1 ku1Var = new ku1();
            ku1Var.set(3, 10001);
            ku1Var.set(2, string);
            ((zd2.t4) ((zd2.v0) liveData.a(zd2.v0.class)).business(zd2.t4.class)).f444085f.add(new vc(ku1Var));
            xi0.h.f423953a.a();
            if (z16) {
                nc ncVar = nc.f334681a;
                ei0.v0 v0Var = nc.f334685c;
                if (v0Var != null) {
                    v0Var.w(2);
                    return;
                }
                return;
            }
            nc ncVar2 = nc.f334681a;
            ei0.v0 v0Var2 = nc.f334685c;
            if (v0Var2 != null) {
                v0Var2.k0(2);
            }
        }
    }

    public final void e(boolean z16) {
        br1 br1Var;
        th0.q qVarE;
        vh0.p pVar;
        tb2.e eVar = this.f334324a;
        if (!((zd2.v0) eVar.a(zd2.v0.class)).W4() || (br1Var = ((zd2.l2) eVar.a(zd2.l2.class)).f443922f) == null) {
            return;
        }
        boolean z17 = false;
        if (TextUtils.equals(this.f334327d, br1Var.getString(2)) && this.f334326c == br1Var.getInteger(0) && !z16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorVerifyManager", "checkAnchorVerify: same id and mode, ignore. currentVerifyMode:" + this.f334326c + ", currentVerifyId:" + this.f334327d, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorVerifyManager", "updateVerifyInfo: verify_mode:" + br1Var.getInteger(0) + ", verification_id:" + br1Var.getString(2) + ", remaining_seconds:" + br1Var.getInteger(3), null);
        this.f334326c = br1Var.getInteger(0);
        this.f334327d = br1Var.getString(2);
        this.f334328e = br1Var.getString(4);
        ah0.v.V(new e0(br1Var, this));
        d(true);
        ((zd2.l2) eVar.a(zd2.l2.class)).f443923g = true;
        nc ncVar = nc.f334681a;
        th0.q qVarE2 = ncVar.e();
        if (qVarE2 != null && (pVar = qVarE2.D) != null && pVar.f381734h) {
            z17 = true;
        }
        if (z17 || (qVarE = ncVar.e()) == null) {
            return;
        }
        qVarE.h0();
    }

    public final void f() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveAnchorVerifyManager", "reset", null);
        this.f334326c = 0;
        this.f334327d = null;
        this.f334328e = null;
        this.f334329f = 0;
        this.f334330g = null;
        this.f334331h = 0;
        this.f334332i = null;
        this.f334333j = null;
        this.f334334k = 0;
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f334336m;
        if (e4Var != null) {
            e4Var.d();
        }
    }
}
