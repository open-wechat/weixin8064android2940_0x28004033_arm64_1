package com.tencent.mm.plugin.voip.model;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.util.Base64;
import android.widget.RemoteViews;
import com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.VoipExceptionReportStruct;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.r6;
import gl.jb;
import java.io.File;
import java.nio.charset.StandardCharsets;
import nt0.g9;

/* loaded from: classes13.dex */
public abstract class c2 {

    /* renamed from: a, reason: collision with root package name */
    public static final DialogInterface.OnClickListener f166295a = new d2();

    public static void a(Context context, String str) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoipPluginManager", "talker is null", null);
            return;
        }
        int iO = rg0.j1.d().o();
        if (iO == 4 || iO == 6) {
            yc4.v.fa().N(context, str);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.q(11518, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 4, 0);
            tw4.e1.m(context, R.string.f46471wu, R.string.kcn, f166295a);
        }
    }

    public static long b(String str, String str2, boolean z16, long j16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipPluginManager", "insertRecallTip() called with: talker = [" + str + "], reason = [" + str2 + "], isVideoCall = [" + z16 + "], createTimeMin = [" + j16 + "], errorCode = [" + i16 + "]", null);
        i8 i8Var = new i8();
        i8Var.setType(10000);
        i8Var.h1(Math.max(g9.o(str), j16 + 1));
        i8Var.C1(6);
        i8Var.g1(str2 + "  <a href=\"weixin://voip/callagain/?username=" + str + "&isvideocall=" + z16 + "\">" + com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f49199ka1) + "</a>");
        i8Var.t1(i8Var.F | 8);
        VoipExceptionReportStruct voipExceptionReportStruct = new VoipExceptionReportStruct();
        voipExceptionReportStruct.f58834d = (long) i16;
        voipExceptionReportStruct.k();
        if (str == null || str.equals("")) {
            return 0L;
        }
        i8Var.G1(str);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Ka(i8Var);
        return i8Var.getCreateTime();
    }

    public static long c(String str, String str2, boolean z16, long j16) {
        String string;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipPluginManager", "insertRecallTip() called with: talker = [" + str + "], infoList = [" + str2 + "]", null);
        String strEncodeToString = Base64.encodeToString(str2.getBytes(StandardCharsets.UTF_8), 0);
        i8 i8Var = new i8();
        i8Var.setType(10000);
        i8Var.h1(Math.max(g9.o(str), 1L));
        i8Var.C1(6);
        if (z16) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47102le1);
        } else {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47101le0) + String.format("%02d:%02d", Long.valueOf(j16 / 60), Long.valueOf(j16 % 60));
        }
        i8Var.g1(string + " <a href=\"weixin://jump/voipdetail/?data=" + strEncodeToString + "\">" + com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.lgi) + "</a>");
        if (str == null || str.equals("")) {
            return 0L;
        }
        i8Var.G1(str);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Ka(i8Var);
        return i8Var.getCreateTime();
    }

    public static void d(String str, String str2, int i16, int i17, String str3) {
        e(str, str2, i16, i17, str3, false, null, null);
    }

    public static void e(final String str, final String str2, final int i16, final int i17, final String str3, final boolean z16, k0 k0Var, final di5.l lVar) {
        final k0 k0VarZ = k0Var != null ? k0Var : yc4.v.fa().z();
        ((rd5.t0) rd5.t0.f344539d).g(new Runnable() { // from class: com.tencent.mm.plugin.voip.model.c2$$a
            @Override // java.lang.Runnable
            public final void run() {
                final long jKa;
                String str4 = str;
                int i18 = i16;
                String str5 = str3;
                String str6 = str2;
                int i19 = i17;
                boolean z17 = z16;
                k0 voipInfo = k0VarZ;
                final di5.l lVar2 = lVar;
                i8 i8Var = new i8();
                i8Var.h1(g9.o(str4));
                i8Var.p1(i18);
                i8Var.setType(50);
                i8Var.G1(str4);
                i8Var.r3(str5);
                i8Var.g1(str6);
                i8Var.C1(i19);
                if (z17) {
                    i8Var.t1(i8Var.F | 8);
                }
                if (j0.d()) {
                    synchronized (j0.class) {
                        kotlin.jvm.internal.o.g(voipInfo, "voipInfo");
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "insertMsg() called with: voipInfo = " + voipInfo + ", msgInfo = " + i8Var, null);
                        j0 j0Var = j0.f166632a;
                        jb jbVarF = j0Var.f(voipInfo);
                        if (jbVarF != null && jbVarF.R0() == 4) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VoIPBubbleHelper", "insertMsg: already has bubble msg", null);
                            jKa = jbVarF.O0();
                        } else if (jbVarF != null) {
                            jKa = j0Var.m(jbVarF, i8Var);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoIPBubbleHelper", "insertMsg: get bubble info error", null);
                            jKa = 0;
                        }
                    }
                } else {
                    jKa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Ka(i8Var);
                }
                if (jKa < 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoipPluginManager", "inset voip  failed!", null);
                }
                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.voip.model.c2$$n
                    @Override // java.lang.Runnable
                    public final void run() {
                        di5.l lVar3 = lVar2;
                        if (lVar3 != null) {
                            lVar3.invoke(Long.valueOf(jKa));
                        }
                    }
                });
            }
        });
    }

    public static void f(String str, String str2, int i16, int i17, String str3, boolean z16, di5.l lVar) {
        e(str, str2, i16, i17, str3, z16, null, lVar);
    }

    public static void g(final Context context, String str) {
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).fa(context, "android.permission.RECORD_AUDIO", 82, "", "", new pp4.b0() { // from class: com.tencent.mm.plugin.voip.model.c2$$o
            @Override // pp4.b0
            public final void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
                if (iArr[0] != 0) {
                    final Context context2 = context;
                    tw4.e1.B(context2, context2.getResources().getString(R.string.hhn), context2.getResources().getString(R.string.gv_), context2.getResources().getString(R.string.kct), context2.getResources().getString(R.string.f46425vi), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.voip.model.c2$$b
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i17) {
                            dialogInterface.dismiss();
                            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                            pp4.u.g(context2);
                        }
                    }, new c2$$c());
                }
            }
        })) {
            a(context, str);
        }
    }

    public static void h(final Context context, String str) {
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).fa(context, "android.permission.RECORD_AUDIO", 82, "", "", new pp4.b0() { // from class: com.tencent.mm.plugin.voip.model.c2$$r
            @Override // pp4.b0
            public final void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
                if (iArr[0] != 0) {
                    final Context context2 = context;
                    tw4.e1.B(context2, context2.getResources().getString(R.string.hhn), context2.getResources().getString(R.string.gv_), context2.getResources().getString(R.string.kct), context2.getResources().getString(R.string.f46425vi), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.voip.model.c2$$s
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i17) {
                            dialogInterface.dismiss();
                            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                            pp4.u.g(context2);
                        }
                    }, new c2$$t());
                }
            }
        })) {
            a(context, str);
        }
    }

    public static void i(final Context context, final String str, final boolean z16, final boolean z17) {
        if (z16) {
            if (!((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).fa(context, "android.permission.CAMERA", 19, "", "", new pp4.b0() { // from class: com.tencent.mm.plugin.voip.model.c2$$p
                @Override // pp4.b0
                public final void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
                    if (iArr.length <= 0 || iArr[0] == 0) {
                        return;
                    }
                    final Context context2 = context;
                    tw4.e1.B(context2, context2.getResources().getString(R.string.hh8), context2.getResources().getString(R.string.f46760aq2), context2.getResources().getString(R.string.kct), context2.getResources().getString(R.string.f46425vi), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.voip.model.c2$$f
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i17) {
                            dialogInterface.dismiss();
                            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                            pp4.u.g(context2);
                        }
                    }, new c2$$g());
                }
            })) {
                return;
            }
        }
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).fa(context, "android.permission.RECORD_AUDIO", 82, "", "", new pp4.b0() { // from class: com.tencent.mm.plugin.voip.model.c2$$q
            @Override // pp4.b0
            public final void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
                if (iArr.length == 0 || iArr[0] == 0) {
                    return;
                }
                final Context context2 = context;
                tw4.e1.B(context2, context2.getResources().getString(R.string.hhn), context2.getResources().getString(R.string.gv_), context2.getResources().getString(R.string.kct), context2.getResources().getString(R.string.f46425vi), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.voip.model.c2$$h
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i17) {
                        dialogInterface.dismiss();
                        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                        pp4.u.g(context2);
                    }
                }, new c2$$i());
            }
        })) {
            final i2 i2VarFa = yc4.v.fa();
            i2VarFa.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "startVideoCall, toUser:" + str, null);
            if (x8.K0(str)) {
                return;
            }
            if (System.currentTimeMillis() - i2VarFa.f166582i >= 2000 || System.currentTimeMillis() - i2VarFa.f166582i <= 0) {
                if (System.currentTimeMillis() - i2VarFa.f166585l < i2VarFa.f166586m && System.currentTimeMillis() - i2VarFa.f166585l > 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "fail! cuz overloadInterval fail!", null);
                    tw4.e1.m(context, R.string.kd9, R.string.kdo, null);
                    return;
                }
                i2VarFa.f166582i = System.currentTimeMillis();
                boolean z18 = true;
                if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true) == null) {
                    return;
                }
                if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true).r2()) {
                    com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
                    r1Var.g(context.getString(R.string.kcq));
                    r1Var.n(context.getString(R.string.f46425vi));
                    r1Var.l(new i2$$b());
                    r1Var.o();
                    return;
                }
                g1 g1Var = i2VarFa.f166574a.f166394a;
                if (2 != g1Var.f166456b) {
                    g1Var.f166456b = 2;
                }
                ((kb0.m) ((n80.n) bv4.n0.c(n80.n.class))).da(String.valueOf(i2VarFa.n()), 1);
                final long jN = i2VarFa.n();
                Context context2 = context == null ? com.tencent.mm.sdk.platformtools.a3.f181960a : context;
                fd4.f.f227957a.g(z17);
                nd4.b0.n();
                e3 e3Var = i2VarFa.f166574a;
                e3Var.f166414u = str;
                e3Var.f166416w = z17;
                e3Var.f166415v = z16;
                if (nd4.b0.f310386c && z16 && i2VarFa.E == null) {
                    yc4.v.aa().d();
                    if (!eo.h.a(26) && !z17 && (!com.tencent.mm.app.x.INSTANCE.f51246n || i2VarFa.u() || i2VarFa.v())) {
                        z18 = false;
                    }
                    vd4.p1 p1Var = new vd4.p1(z17, z18);
                    i2VarFa.E = p1Var;
                    if (nd4.b0.f310396m) {
                        p1Var.f();
                    }
                }
                ((rd5.t0) rd5.t0.f344539d).B(new o2(i2VarFa, z16, str, jN));
                i2VarFa.G();
                final long jCurrentTimeMillis = System.currentTimeMillis();
                com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.Voip.VoipService", "start VideoActivity in foreground,%s", Boolean.valueOf(com.tencent.mm.app.x.INSTANCE.f51246n));
                final long jM = i2VarFa.m();
                final boolean z19 = false;
                final Context context3 = context2;
                ((or2.e) bv4.n0.c(or2.e.class)).b4(context2, str, z16, new di5.l() { // from class: com.tencent.mm.plugin.voip.model.i2$$f
                    @Override // di5.l
                    public final Object invoke(Object obj) throws Resources.NotFoundException {
                        Intent intent;
                        Context context4;
                        long j16;
                        String str2;
                        String str3;
                        RemoteViews remoteViews;
                        Object obj2;
                        String string;
                        RemoteViews remoteViews2;
                        i2 i2Var = i2VarFa;
                        long j17 = jM;
                        boolean z26 = z16;
                        boolean z27 = z17;
                        String str4 = str;
                        long j18 = jCurrentTimeMillis;
                        long j19 = jN;
                        boolean z28 = z19;
                        Context context5 = context3;
                        Intent intent2 = (Intent) obj;
                        if (j17 == i2Var.f166574a.f166417x && j17 != 0) {
                            i2Var.G();
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipService", "current room is exit %s", Long.valueOf(j17));
                            return null;
                        }
                        nd4.m0 m0Var = new nd4.m0();
                        i2Var.D = m0Var;
                        m0Var.f310475w = z27;
                        m0Var.f310476x = z26;
                        j0.p(i2Var.z());
                        intent2.putExtra("Voip_User", str4);
                        intent2.putExtra("Voip_Outcall", z27);
                        intent2.putExtra("Voip_VideoCall", z26);
                        intent2.putExtra("Voip_LastPage_Hash", j18);
                        intent2.putExtra("Voip_CallRoomKey", j19);
                        if (!z27 && eo.h.c(29) && (!com.tencent.mm.app.x.INSTANCE.f51246n || i2Var.u() || i2Var.v())) {
                            str2 = "MicroMsg.Voip.VoipService";
                            intent = intent2;
                            context4 = context5;
                            j16 = j19;
                            i2Var.f166587n = new md4.a(false, z26, str4, z28, j19);
                            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                            String strH1 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(intent.getStringExtra("Voip_User"), true).h1();
                            ((o53.a) u0Var).getClass();
                            String strC = nt0.x1.c(strH1);
                            if (ho.b.a()) {
                                remoteViews2 = new RemoteViews(com.tencent.mm.sdk.platformtools.a3.f181961b, R.layout.d4o);
                                remoteViews2.setTextViewText(R.id.f42515kg0, strC);
                                if (intent.getBooleanExtra("Voip_VideoCall", true)) {
                                    string = com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.f49214kc3);
                                    remoteViews2.setImageViewResource(R.id.kfv, R.drawable.btp);
                                } else {
                                    string = com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.f49213kc2);
                                    remoteViews2.setImageViewResource(R.id.kfv, R.drawable.btq);
                                }
                                remoteViews2.setTextViewText(R.id.kg7, string);
                                remoteViews2.setImageViewBitmap(R.id.kfq, i2Var.y(str4));
                                remoteViews2.setImageViewResource(R.id.pjk, R.drawable.btt);
                            } else {
                                string = intent.getBooleanExtra("Voip_VideoCall", true) ? com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.f49214kc3) : com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.f49213kc2);
                                if (!eo.h.c(31) || com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationInfo().targetSdkVersion < 31) {
                                    remoteViews2 = new RemoteViews(com.tencent.mm.sdk.platformtools.a3.f181961b, R.layout.d4p);
                                    remoteViews2.setTextViewText(R.id.pjm, com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.f46466wp));
                                    remoteViews2.setTextViewText(R.id.kfu, string);
                                } else {
                                    remoteViews2 = new RemoteViews(com.tencent.mm.sdk.platformtools.a3.f181961b, R.layout.f45587ed1);
                                    remoteViews2.setTextViewText(R.id.kfu, string);
                                }
                            }
                            str3 = strC + string;
                            remoteViews = remoteViews2;
                        } else {
                            intent = intent2;
                            context4 = context5;
                            j16 = j19;
                            str2 = "MicroMsg.Voip.VoipService";
                            str3 = "";
                            remoteViews = null;
                        }
                        if (z28) {
                            intent.setFlags(603979776);
                            intent.addFlags(268435456);
                        }
                        if (Build.VERSION.SDK_INT < 29 || !(!com.tencent.mm.app.x.INSTANCE.f51246n || i2Var.u() || i2Var.v())) {
                            obj2 = null;
                        } else {
                            i2Var.f166596w = j18;
                            obj2 = null;
                            com.tencent.mm.sdk.platformtools.m2.j(str2, "start channel ring, now:" + i2Var.f166596w, null);
                        }
                        i2Var.f166598y = false;
                        ((kb0.m) ((n80.n) bv4.n0.c(n80.n.class))).sa(String.valueOf(j16), 3, 1);
                        ((eb0.a) ((fb0.e) bv4.n0.c(fb0.e.class))).aa(context4, intent, remoteViews, str3, intent.getComponent().getClassName(), true, tl3.i0.h(str4), true, true);
                        if (tl3.f0.j() && eo.e0.g()) {
                            com.tencent.mm.sdk.platformtools.a3.f181960a.grantUriPermission("com.android.systemui", com.tencent.mm.sdk.platformtools.i1.b(com.tencent.mm.sdk.platformtools.a3.f181960a, r6.j(new File(tl3.i0.j(str4).h()))), 1);
                        }
                        jd4.u.f279538a.c(false, z27);
                        i2Var.E(7);
                        if (z27 || ProcessUIStartedStateOwner.INSTANCE.isForeground()) {
                            return obj2;
                        }
                        ((ti1.q0) ((co4.q) bv4.n0.c(co4.q.class))).Fa(j16);
                        return obj2;
                    }
                });
            }
        }
    }

    public static void j(final Context context, String str) {
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).fa(context, "android.permission.CAMERA", 19, "", "", new pp4.b0() { // from class: com.tencent.mm.plugin.voip.model.c2$$l
            @Override // pp4.b0
            public final void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
                if (iArr.length <= 0 || iArr[0] == 0) {
                    return;
                }
                final Context context2 = context;
                tw4.e1.B(context2, context2.getResources().getString(R.string.hh8), context2.getResources().getString(R.string.f46760aq2), context2.getResources().getString(R.string.kct), context2.getResources().getString(R.string.f46425vi), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.voip.model.c2$$d
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i17) {
                        dialogInterface.dismiss();
                        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                        pp4.u.g(context2);
                    }
                }, new c2$$e());
            }
        })) {
            if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).fa(context, "android.permission.RECORD_AUDIO", 82, "", "", new pp4.b0() { // from class: com.tencent.mm.plugin.voip.model.c2$$m
                @Override // pp4.b0
                public final void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
                    if (iArr.length == 0 || iArr[0] == 0) {
                        return;
                    }
                    final Context context2 = context;
                    tw4.e1.B(context2, context2.getResources().getString(R.string.hhn), context2.getResources().getString(R.string.gv_), context2.getResources().getString(R.string.kct), context2.getResources().getString(R.string.f46425vi), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.voip.model.c2$$j
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i17) {
                            dialogInterface.dismiss();
                            ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
                            pp4.u.g(context2);
                        }
                    }, new c2$$k());
                }
            })) {
                if (x8.K0(str)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoipPluginManager", "talker is null", null);
                    return;
                }
                int iO = rg0.j1.d().o();
                if (iO == 4 || iO == 6) {
                    yc4.v.fa().L(context, str);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.q(11518, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 4, 0);
                    tw4.e1.m(context, R.string.f46471wu, R.string.kcn, f166295a);
                }
            }
        }
    }
}
