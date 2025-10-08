package com.tencent.mm.plugin.ipcall.ui;

import android.app.KeyguardManager;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.view.Display;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ipcall.model.IPCallForegroundService;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.plugin.voip.video.OpenGlRender;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import nt0.n8;

@tw4.a(3)
/* loaded from: classes13.dex */
public class IPCallTalkUI extends MMActivity implements k6 {

    /* renamed from: q */
    public static final /* synthetic */ int f134237q = 0;

    /* renamed from: e */
    public String f134238e;

    /* renamed from: f */
    public String f134239f;

    /* renamed from: g */
    public String f134240g;

    /* renamed from: h */
    public String f134241h;

    /* renamed from: i */
    public String f134242i;

    /* renamed from: m */
    public int f134243m;

    /* renamed from: n */
    public int f134244n;

    /* renamed from: o */
    public l6 f134245o;

    /* renamed from: p */
    public ad4.d f134246p;

    public final void K6() throws NoSuchAlgorithmException, IOException {
        int i16;
        String str;
        l6 l6Var;
        int i17;
        boolean z16;
        Object[] objArr;
        long j16;
        com.tencent.mm.plugin.ipcall.model.r rVarFa = com.tencent.mm.plugin.ipcall.model.r.fa();
        if (rVarFa.f134036g == null) {
            rVarFa.f134036g = new uy2.d();
        }
        uy2.d dVar = rVarFa.f134036g;
        if (!dVar.f376887c) {
            dVar.f376886b = new sy2.b();
            dVar.f376887c = true;
        }
        l6 l6Var2 = new l6(this);
        this.f134245o = l6Var2;
        l6Var2.f134452z = this;
        String str2 = this.f134238e;
        String str3 = this.f134239f;
        String str4 = this.f134240g;
        String str5 = this.f134241h;
        String str6 = this.f134242i;
        int i18 = this.f134243m;
        int i19 = this.f134244n;
        boolean booleanExtra = l6Var2.f134449w.getIntent().getBooleanExtra("IPCallTalkUI_isFromMiniNotification", false);
        l6Var2.C = booleanExtra;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TalkUIController", "onCreate, mNickname: %s, mPhoneNumber: %s, mContactId: %s, mCountryCode: %s, toUsername: %s, isFromMinimize: %b", str2, str3, str4, str5, str6, Boolean.valueOf(booleanExtra));
        l6Var2.f134430d = (ImageView) l6Var2.f134449w.findViewById(R.id.ny3);
        l6Var2.f134431e = (ImageView) l6Var2.f134449w.findViewById(R.id.ny1);
        l6Var2.f134427a = (EditText) l6Var2.f134449w.findViewById(R.id.ny8);
        l6Var2.f134429c = (TextView) l6Var2.f134449w.findViewById(R.id.nya);
        l6Var2.f134428b = (TextView) l6Var2.f134449w.findViewById(R.id.ny9);
        l6Var2.f134432f = (IPCallFuncButton) l6Var2.f134449w.findViewById(R.id.ny7);
        l6Var2.f134433g = (IPCallFuncButton) l6Var2.f134449w.findViewById(R.id.ny4);
        l6Var2.f134434h = (IPCallFuncButton) l6Var2.f134449w.findViewById(R.id.ny_);
        l6Var2.f134435i = (ImageButton) l6Var2.f134449w.findViewById(R.id.ny6);
        l6Var2.f134439m = (ImageButton) l6Var2.f134449w.findViewById(R.id.hgp);
        l6Var2.f134437k = (TextView) l6Var2.f134449w.findViewById(R.id.p80);
        l6Var2.f134438l = l6Var2.f134449w.findViewById(R.id.p81);
        l6Var2.f134436j = (DialPad) l6Var2.f134449w.findViewById(R.id.cyt);
        if (l6Var2.C) {
            if (com.tencent.mm.plugin.ipcall.model.r.Ka().f134028u != null) {
                l6Var2.f134440n = com.tencent.mm.plugin.ipcall.model.r.Ka().f134028u.F;
                l6Var2.f134446t = com.tencent.mm.plugin.ipcall.model.r.Ka().f134028u.f368063J;
                l6Var2.f134445s = com.tencent.mm.plugin.ipcall.model.r.Ka().f134028u.I;
                l6Var2.f134443q = com.tencent.mm.plugin.ipcall.model.r.Ka().f134028u.H;
                l6Var2.f134441o = com.tencent.mm.plugin.ipcall.model.r.Ka().f134028u.G;
                int i26 = com.tencent.mm.plugin.ipcall.model.r.Ka().f134028u.L;
                l6Var2.f134442p = i26;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TalkUIController", "restoreParam nickname:%s,fianlPhoneNumber:%s,toUserName:%s,contactId:%s,phoneNumber:%s,phoneType:%d", l6Var2.f134440n, l6Var2.f134446t, l6Var2.f134445s, l6Var2.f134443q, l6Var2.f134441o, Integer.valueOf(i26));
            }
            l6Var2.a();
            l6Var2.c();
            com.tencent.mm.plugin.ipcall.model.r.Ia();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TalkUIController", com.tencent.mm.plugin.ipcall.model.m.e(com.tencent.mm.plugin.ipcall.model.r.Ia().f134012a), null);
            l6Var2.g(com.tencent.mm.plugin.ipcall.model.r.Ia().f134012a);
            String str7 = com.tencent.mm.plugin.ipcall.model.r.Ka().f134028u.f368063J;
            String str8 = com.tencent.mm.plugin.ipcall.model.r.Ka().f134028u.K;
            if (!x8.K0(str8)) {
                l6Var2.h(str8);
                l6Var2.f134428b.setText(cz2.c.c(str8));
            } else if (!x8.K0(str7)) {
                l6Var2.h(str7);
                l6Var2.f134428b.setText(cz2.c.c(str7));
            }
            if (com.tencent.mm.plugin.ipcall.model.r.Ia().b()) {
                l6Var2.f134434h.setChecked(com.tencent.mm.plugin.ipcall.model.r.ga().f376886b.m());
                l6Var2.f134432f.setChecked(com.tencent.mm.plugin.ipcall.model.r.ga().f376886b.f359549m.f376897d);
            }
        } else if (com.tencent.mm.plugin.ipcall.model.r.Ia().d()) {
            tw4.e1.o(l6Var2.f134449w, R.string.g19, R.string.yv, false, new b6(l6Var2));
        } else {
            l6Var2.a();
            l6Var2.f134440n = str2;
            l6Var2.f134441o = str3;
            l6Var2.f134443q = str4;
            l6Var2.f134444r = str5;
            l6Var2.f134447u = i18;
            l6Var2.f134448v = i19;
            if (!x8.K0(str3)) {
                l6Var2.f134441o = cz2.f.i(l6Var2.f134441o);
            }
            if (x8.K0(l6Var2.f134444r)) {
                if (cz2.c.m(l6Var2.f134441o)) {
                    String strA = cz2.c.a(l6Var2.f134441o);
                    if (x8.K0(strA)) {
                        l6Var2.f134441o = cz2.c.o(l6Var2.f134441o);
                        l6Var2.f134444r = cz2.f.f();
                    } else {
                        l6Var2.f134441o = cz2.c.b(l6Var2.f134441o);
                        l6Var2.f134444r = strA;
                    }
                } else {
                    l6Var2.f134444r = cz2.f.f();
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TalkUIController", "final mCountryCode: %s", l6Var2.f134444r);
            com.tencent.mm.plugin.ipcall.model.j jVarA = com.tencent.mm.plugin.ipcall.model.j.a();
            String str9 = l6Var2.f134444r;
            if (!jVarA.f134003c) {
                jVarA.b(false);
            }
            if (!x8.K0(str9)) {
                com.tencent.mm.plugin.ipcall.model.r.ya().x0(x8.O(str9.replace("+", ""), 0), System.currentTimeMillis());
                jVarA.d();
            }
            if (x8.K0(l6Var2.f134440n)) {
                IPCallTalkUI iPCallTalkUI = l6Var2.f134449w;
                String strE = cz2.c.e(iPCallTalkUI, l6Var2.f134441o);
                l6Var2.f134440n = !x8.K0(strE) ? qo4.b.c(strE, iPCallTalkUI) : null;
            }
            l6Var2.f134445s = str6;
            if (x8.K0(l6Var2.f134444r) || cz2.c.m(l6Var2.f134441o)) {
                l6Var2.f134446t = l6Var2.f134441o;
            } else {
                String str10 = l6Var2.f134444r + l6Var2.f134441o;
                l6Var2.f134446t = str10;
                if (!str10.startsWith("+")) {
                    l6Var2.f134446t = "+" + l6Var2.f134446t;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TalkUIController", "final call mPhoneNumber: %s", l6Var2.f134446t);
            if (com.tencent.mm.plugin.ipcall.model.j.a().e(x8.O(l6Var2.f134444r, -1))) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(12058, l6Var2.f134444r);
                IPCallTalkUI iPCallTalkUI2 = l6Var2.f134449w;
                tw4.e1.F(iPCallTalkUI2, iPCallTalkUI2.getString(R.string.apz), l6Var2.f134449w.getString(R.string.aq0), false, new d6(l6Var2));
            } else if (com.tencent.mm.sdk.platformtools.w4.s(l6Var2.f134449w)) {
                long j17 = l6Var2.f134449w.getSharedPreferences("IPCall_LastInputPref", 0).getLong("IPCall_LastInvite", -1L);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (j17 <= jCurrentTimeMillis || j17 == -1) {
                    l6Var2.c();
                    if (!l6Var2.C || !com.tencent.mm.plugin.ipcall.model.r.Ia().d()) {
                        String str11 = l6Var2.f134443q;
                        String strSubstring = l6Var2.f134441o;
                        com.tencent.mm.sdk.platformtools.g5 g5Var = cz2.c.f207027a;
                        if (x8.K0(str11) || x8.K0(strSubstring)) {
                            i16 = -1;
                        } else {
                            i16 = cz2.c.i(str11, strSubstring);
                            if (i16 == -1 && strSubstring.startsWith("+")) {
                                String strA2 = cz2.c.a(strSubstring);
                                if (!x8.K0(strA2)) {
                                    strSubstring = strSubstring.substring(("+" + strA2).length());
                                }
                                i16 = cz2.c.i(str11, strSubstring);
                            }
                        }
                        l6Var2.f134442p = i16;
                        l6Var2.g(1);
                        String str12 = l6Var2.f134440n;
                        String str13 = l6Var2.f134441o;
                        String str14 = l6Var2.f134445s;
                        String str15 = l6Var2.f134446t;
                        String str16 = l6Var2.f134443q;
                        int i27 = l6Var2.f134442p;
                        int i28 = l6Var2.f134447u;
                        int i29 = l6Var2.f134448v;
                        com.tencent.mm.plugin.ipcall.j jVar = l6Var2.f134451y;
                        jVar.getClass();
                        if (com.tencent.mm.plugin.ipcall.model.r.Ia().d()) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallManager", "startIPCall, already start!", null);
                            l6Var = l6Var2;
                            str = "MicroMsg.TalkUIController";
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallManager", "startIPCall", null);
                            com.tencent.mm.plugin.ipcall.model.r.Ka().f134019i = jVar;
                            com.tencent.mm.plugin.ipcall.model.r.ma().f387177f = jVar;
                            com.tencent.mm.plugin.ipcall.model.r.Ia().f134012a = -1;
                            com.tencent.mm.sdk.platformtools.p5 p5Var = (com.tencent.mm.sdk.platformtools.p5) bv4.n0.c(com.tencent.mm.sdk.platformtools.p5.class);
                            com.tencent.mm.sdk.platformtools.l5 l5Var = jVar.f133979i;
                            p5Var.ga(l5Var);
                            IListener iListener = jVar.f133981n;
                            iListener.dead();
                            str = "MicroMsg.TalkUIController";
                            IListener iListener2 = jVar.f133980m;
                            iListener2.dead();
                            ((com.tencent.mm.sdk.platformtools.p5) bv4.n0.c(com.tencent.mm.sdk.platformtools.p5.class)).aa(l5Var);
                            iListener.alive();
                            iListener2.alive();
                            bz2.l lVar = new bz2.l();
                            lVar.field_phonenumber = str15;
                            if (x8.K0(str16)) {
                                l6Var = l6Var2;
                                i17 = i29;
                                lVar.field_addressId = -1L;
                            } else {
                                bz2.c cVarO0 = com.tencent.mm.plugin.ipcall.model.r.aa().O0(str16);
                                if (cVarO0 != null) {
                                    long j18 = cVarO0.systemRowid;
                                    l6Var = l6Var2;
                                    i17 = i29;
                                    j16 = -1;
                                    if (j18 != -1) {
                                        lVar.field_addressId = j18;
                                    }
                                } else {
                                    l6Var = l6Var2;
                                    i17 = i29;
                                    j16 = -1;
                                }
                                lVar.field_addressId = j16;
                            }
                            if (i27 != -1) {
                                lVar.field_phoneType = i27;
                            } else {
                                lVar.field_phoneType = -1;
                            }
                            lVar.field_calltime = System.currentTimeMillis();
                            lVar.field_status = 1;
                            if (!com.tencent.mm.plugin.ipcall.model.r.Ba().insert(lVar)) {
                                lVar = null;
                            }
                            jVar.f133975e = lVar;
                            com.tencent.mm.sdk.platformtools.q3 q3Var = com.tencent.mm.plugin.ipcall.j.f133973u;
                            q3Var.postDelayed(jVar.f133983p, 1754L);
                            jVar.f133976f = false;
                            vy2.d dVarCa = com.tencent.mm.plugin.ipcall.model.r.Ca();
                            dVarCa.f387178a = 0;
                            dVarCa.f387179b = 0;
                            dVarCa.f387180c = 0;
                            dVarCa.f387181d = 0;
                            dVarCa.f387182e = 0;
                            dVarCa.f387183f = 0L;
                            dVarCa.f387184g = 0L;
                            dVarCa.f387185h = 0;
                            dVarCa.f387186i = 0L;
                            dVarCa.f387187j = 0;
                            dVarCa.f387189l = 0;
                            dVarCa.f387190m = 0L;
                            dVarCa.f387191n = 0L;
                            dVarCa.f387192o = "";
                            dVarCa.f387193p = 0;
                            dVarCa.f387194q = "";
                            dVarCa.f387196s = 0L;
                            dVarCa.f387195r = 0L;
                            dVarCa.f387197t = 0L;
                            dVarCa.f387198u = 0L;
                            dVarCa.f387199v = 0L;
                            dVarCa.A = 0L;
                            dVarCa.f387203z = 0L;
                            dVarCa.f387200w = "";
                            dVarCa.f387201x = "";
                            dVarCa.B = "";
                            dVarCa.C = 0L;
                            dVarCa.D = 0;
                            dVarCa.E = 0;
                            dVarCa.F = 0;
                            dVarCa.G = 0;
                            com.tencent.mm.plugin.ipcall.model.r.Ia().f134012a = -1;
                            com.tencent.mm.plugin.ipcall.model.p pVarKa = com.tencent.mm.plugin.ipcall.model.r.Ka();
                            pVarKa.f134030w = false;
                            pVarKa.f134029v = false;
                            pVarKa.f134014d = 0;
                            pVarKa.f134015e = 0;
                            pVarKa.f134016f = 0;
                            pVarKa.f134017g = false;
                            pVarKa.f134018h = false;
                            pVarKa.f134031x = false;
                            ty2.g gVar = new ty2.g();
                            pVarKa.f134028u = gVar;
                            gVar.F = str12;
                            gVar.G = str13;
                            gVar.H = str16;
                            gVar.f368063J = str15;
                            gVar.I = str14;
                            gVar.f368067d = (int) System.currentTimeMillis();
                            ty2.g gVar2 = pVarKa.f134028u;
                            gVar2.f368068e = i28;
                            gVar2.f368069f = i17;
                            gVar2.L = i27;
                            pVarKa.f134020m.j(gVar2);
                            pVarKa.f134025r.j(pVarKa.f134028u);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallSvrLogic", "startIPCallInternal, inviteId: %d", Integer.valueOf(pVarKa.f134028u.f368067d));
                            com.tencent.mm.plugin.ipcall.model.r.Ia().f(1);
                            vy2.c cVarMa = com.tencent.mm.plugin.ipcall.model.r.ma();
                            if (!cVarMa.f387176e) {
                                cVarMa.f387175d = false;
                                cVarMa.f387174c = false;
                                cVarMa.f387176e = false;
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallEngineManager", "start engine", null);
                                v2protocal v2protocalVar = cVarMa.f387172a;
                                if (v2protocalVar.U1) {
                                    v2protocalVar.C(false);
                                    v2protocalVar.D();
                                }
                                v2protocalVar.f166829p = 1;
                                System.currentTimeMillis();
                                int iE = nd4.d0.e(com.tencent.mm.sdk.platformtools.a3.f181960a);
                                v2protocalVar.f166802g = iE;
                                if (iE == 5 || iE == 6 || iE == 7) {
                                    v2protocalVar.f166802g = 4;
                                }
                                v2protocalVar.f166795d1 = new int[v2protocalVar.f166796e * v2protocalVar.f166799f];
                                v2protocalVar.f166805h = rg0.j1.b().h();
                                int iA = vn.r.a();
                                int i36 = Build.VERSION.SDK_INT;
                                int iE2 = OpenGlRender.e();
                                Display defaultDisplay = ((WindowManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("window")).getDefaultDisplay();
                                int width = defaultDisplay.getWidth();
                                int height = defaultDisplay.getHeight();
                                int i37 = iE2 != 1 ? 1 : 4;
                                int iInit = v2protocalVar.init(v2protocalVar.f166802g, 65538, (v2protocalVar.f166796e << 16) | v2protocalVar.f166799f, height | (width << 16), v2protocalVar.f166805h, iA | (i36 << 16) | (iE2 << 24), vj0.b.Y() + "lib/", 4, 0L, 0, 0, i37);
                                nd4.d0.a("MicroMsg.Voip", "protocalInitForPstn protocal init ret :" + iInit + ",uin= " + v2protocalVar.f166805h + ", groupRsCap = 0, x_vcodec2_paras = 0, outfmt = " + i37);
                                v2protocalVar.U1 = true;
                                if (iInit < 0) {
                                    v2protocalVar.D();
                                }
                                System.currentTimeMillis();
                                byte[] bArr = v2protocalVar.field_capInfo;
                                if (bArr == null || v2protocalVar.exchangeCabInfo(bArr, bArr.length) >= 0) {
                                    objArr = null;
                                } else {
                                    objArr = null;
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallEngineManager", "exchangeCabInfo failed", null);
                                    com.tencent.mm.plugin.ipcall.model.r.Ca().f387187j = 24;
                                }
                                if (iInit < 0) {
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.IPCallEngineManager", "engine init failed!", objArr);
                                }
                                v2protocalVar.f166829p = 1;
                                cVarMa.f387176e = true;
                            }
                            Runnable runnable = jVar.f133982o;
                            q3Var.removeCallbacks(runnable);
                            q3Var.postDelayed(runnable, 60000L);
                            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.IPCallManager", "bindIPCallForegroundIfNeed", new Object[0]);
                            if (eo.h.c(26) && !jVar.f133977g) {
                                Intent intent = new Intent();
                                intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, IPCallForegroundService.class);
                                try {
                                    com.tencent.mm.sdk.platformtools.a3.f181960a.startService(intent);
                                    z16 = true;
                                } catch (Exception e16) {
                                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.IPCallManager", e16, "using start service to bindIPCallForegroundIfNeed error: %s", e16.getMessage());
                                    try {
                                        com.tencent.mm.sdk.platformtools.a3.f181960a.startForegroundService(intent);
                                    } catch (Exception e17) {
                                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.IPCallManager", e17, "using start foreground service to bindIPCallForegroundIfNeed error: %s", e17.getMessage());
                                    }
                                    z16 = false;
                                }
                                if (z16) {
                                    jVar.f133977g = true;
                                }
                            }
                        }
                        com.tencent.mm.sdk.platformtools.m2.j(str, "startLaunchTalk, callNumber: %s", l6Var.f134446t);
                        vy2.d dVarCa2 = com.tencent.mm.plugin.ipcall.model.r.Ca();
                        String str17 = l6Var.f134444r;
                        dVarCa2.getClass();
                        if (!x8.K0(str17)) {
                            dVarCa2.B = str17;
                        }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TalkUIController", "onDisasterHappen", null);
                    IPCallTalkUI iPCallTalkUI3 = l6Var2.f134449w;
                    tw4.e1.D(iPCallTalkUI3, iPCallTalkUI3.getString(R.string.g3m, String.valueOf(((j17 - jCurrentTimeMillis) / 1000) + 1)), l6Var2.f134449w.getString(R.string.g3h), l6Var2.f134449w.getString(R.string.g3i), false, new c6(l6Var2));
                }
            } else {
                co.a.makeText(l6Var2.f134449w, R.string.wu, 1).show();
                l6Var2.f134449w.finish();
            }
        }
        ad4.d dVar2 = new ad4.d(new wh1.t(this));
        this.f134246p = dVar2;
        dVar2.x(9, "VOIPFloatBall");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        l6 l6Var = this.f134245o;
        if (l6Var != null) {
            l6Var.E = true;
        }
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.blt;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchAlgorithmException, IOException {
        super.onCreate(bundle);
        getSupportActionBar().o();
        getWindow().addFlags(6946944);
        this.f134238e = getIntent().getStringExtra("IPCallTalkUI_nickname");
        this.f134239f = getIntent().getStringExtra("IPCallTalkUI_phoneNumber");
        this.f134240g = getIntent().getStringExtra("IPCallTalkUI_contactId");
        this.f134241h = getIntent().getStringExtra("IPCallTalkUI_countryCode");
        this.f134242i = getIntent().getStringExtra("IPCallTalkUI_toWechatUsername");
        this.f134243m = getIntent().getIntExtra("IPCallTalkUI_dialScene", 0);
        this.f134244n = getIntent().getIntExtra("IPCallTalkUI_countryType", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallTalkUI", "onCreate, mNickname: %s, mPhoneNumber: %s, mContactId: %s, mCountryCode: %s, toUsername:%s, mDialScene:%d ,mCountryType:%d", this.f134238e, this.f134239f, this.f134240g, this.f134241h, this.f134242i, Integer.valueOf(this.f134243m), Integer.valueOf(this.f134244n));
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallTalkUI", "summerper checkPermission checkMicrophone[%b],stack[%s]", Boolean.valueOf(pp4.u.a(this, "android.permission.RECORD_AUDIO", 80, null, null)), new com.tencent.mm.sdk.platformtools.c4());
        if (!((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ga(yt4.h0.MICRO_PHONE, yt4.g0.K, new h5(this))) {
            K6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        setScreenEnable(true);
        l6 l6Var = this.f134245o;
        if (l6Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TalkUIController", "onDestroy", null);
            l6Var.f134451y.f133974d = null;
            com.tencent.mm.plugin.ipcall.model.r.ga().f376889e = null;
            sy2.b bVar = com.tencent.mm.plugin.ipcall.model.r.ga().f376886b;
            if (bVar != null) {
                bVar.f359547k = null;
            }
            com.tencent.mm.plugin.ipcall.model.r.ga().f376888d = null;
            uy2.l lVar = com.tencent.mm.plugin.ipcall.model.r.ga().f376885a;
            lVar.f376907h = null;
            lVar.f376903d.a();
            lVar.f376904e.b();
            l6Var.f134449w = null;
            l6Var.f134452z = null;
        }
        ad4.d dVar = this.f134246p;
        if (dVar != null) {
            dVar.r2();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        int iG;
        int iG2;
        if (this.f134245o != null) {
            boolean z16 = false;
            if (com.tencent.mm.plugin.ipcall.model.r.Ia().b()) {
                if (i16 == 25) {
                    uy2.c cVar = com.tencent.mm.plugin.ipcall.model.r.ga().f376886b.f359548l;
                    if (cVar != null) {
                        com.tencent.mm.plugin.voip.model.e eVar = cVar.f376880a;
                        iG2 = (eVar == null || !cVar.f376882c) ? -1 : eVar.g();
                    } else {
                        iG2 = 0;
                    }
                    if (iG2 != -1) {
                        bv4.m mVarC = bv4.n0.c(nf1.f.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        mf1.h jVar = ((nf1.f) mVarC).f310834e;
                        if (jVar == null) {
                            jVar = new mf1.j();
                            bv4.m mVarC2 = bv4.n0.c(nf1.f.class);
                            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                            ((nf1.f) mVarC2).f310834e = jVar;
                            bv4.m mVarC3 = bv4.n0.c(nf1.f.class);
                            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                            ((nf1.f) mVarC3).f310836g[0] = "music";
                        }
                        sn.a.a(jVar.c(), iG2, -1, 5);
                        z16 = true;
                    }
                } else if (i16 == 24) {
                    uy2.c cVar2 = com.tencent.mm.plugin.ipcall.model.r.ga().f376886b.f359548l;
                    if (cVar2 != null) {
                        com.tencent.mm.plugin.voip.model.e eVar2 = cVar2.f376880a;
                        iG = (eVar2 == null || !cVar2.f376882c) ? -1 : eVar2.g();
                    } else {
                        iG = 0;
                    }
                    if (iG != -1) {
                        bv4.m mVarC4 = bv4.n0.c(nf1.f.class);
                        kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
                        mf1.h jVar2 = ((nf1.f) mVarC4).f310834e;
                        if (jVar2 == null) {
                            jVar2 = new mf1.j();
                            bv4.m mVarC5 = bv4.n0.c(nf1.f.class);
                            kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
                            ((nf1.f) mVarC5).f310834e = jVar2;
                            bv4.m mVarC6 = bv4.n0.c(nf1.f.class);
                            kotlin.jvm.internal.o.f(mVarC6, "getService(...)");
                            ((nf1.f) mVarC6).f310836g[0] = "music";
                        }
                        sn.a.a(jVar2.c(), iG, 1, 5);
                        z16 = true;
                    }
                }
            }
            if (z16) {
                return true;
            }
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        l6 l6Var = this.f134245o;
        if (l6Var != null) {
            boolean zHasWindowFocus = hasWindowFocus();
            l6Var.getClass();
            l6Var.F = (zHasWindowFocus || !((KeyguardManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) && ((PowerManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("power")).isScreenOn();
        }
        ad4.d dVar = this.f134246p;
        if (dVar != null) {
            dVar.F1();
            ji1.h0.b();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) throws NoSuchAlgorithmException, IOException {
        if (iArr == null || iArr.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallTalkUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallTalkUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 80) {
            return;
        }
        if (iArr[0] == 0) {
            K6();
        } else {
            tw4.e1.B(this, getString(R.string.hhn), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new j5(this), new k5(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        l6 l6Var = this.f134245o;
        if (l6Var != null) {
            l6Var.getClass();
            ((com.tencent.mm.booter.notification.x) n8.f()).f(42);
        }
        ad4.d dVar = this.f134246p;
        if (dVar != null) {
            dVar.s2();
            ji1.h0.a(true, false, true);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCallTalkUI", "onStop", null);
        l6 l6Var = this.f134245o;
        if (l6Var == null || !l6Var.F || l6Var.E) {
            return;
        }
        com.tencent.mm.plugin.ipcall.model.r.fa().f134038i.d();
    }
}
