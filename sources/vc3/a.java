package vc3;

import android.content.ComponentName;
import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.LinkedList;
import nt0.n8;
import rg0.j1;
import wq4.f60;
import wq4.g60;
import wq4.tk4;
import wq4.yq;
import wq4.z10;

/* loaded from: classes9.dex */
public class a implements u0 {

    /* renamed from: d */
    public tk4 f380932d;

    public a() {
        a();
    }

    public final void a() {
        this.f380932d = new tk4();
        String strValueOf = String.valueOf(n8.b().q().m(y2.USERINFO_NFC_CPU_CARD_CONFIG_STRING, null));
        if (x8.K0(strValueOf)) {
            this.f380932d.f410824d = new LinkedList();
            tk4 tk4Var = this.f380932d;
            tk4Var.f410828h = 0L;
            tk4Var.f410826f = 86400;
            tk4Var.f410825e = 0;
            return;
        }
        try {
            this.f380932d.parseFrom(strValueOf.getBytes(KindaConfigCacheStg.SAVE_CHARSET));
            m2.j("MicroMsg.CpuCardConfigManager", "nfcConfig version: %d", Integer.valueOf(this.f380932d.f410825e));
        } catch (Exception e16) {
            m2.s("MicroMsg.CpuCardConfigManager", "parseConfig exp, " + e16.getLocalizedMessage(), null);
            this.f380932d.f410824d = new LinkedList();
            tk4 tk4Var2 = this.f380932d;
            tk4Var2.f410828h = 0L;
            tk4Var2.f410826f = 86400;
            tk4Var2.f410825e = 0;
        }
    }

    public void b(tk4 tk4Var) {
        if (!j1.a()) {
            m2.j("MicroMsg.CpuCardConfigManager", "setConfig account not ready", null);
            return;
        }
        if (tk4Var != null) {
            m2.j("MicroMsg.CpuCardConfigManager", "setConfig config", null);
            this.f380932d = tk4Var;
            try {
                n8.b().q().x(y2.USERINFO_NFC_CPU_CARD_CONFIG_STRING, new String(tk4Var.toByteArray(), KindaConfigCacheStg.SAVE_CHARSET));
            } catch (UnsupportedEncodingException e16) {
                m2.s("MicroMsg.CpuCardConfigManager", "save config exp, " + e16.getLocalizedMessage(), null);
            } catch (IOException e17) {
                m2.s("MicroMsg.CpuCardConfigManager", "save config exp, " + e17.getLocalizedMessage(), null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x001c A[PHI: r4
  0x001c: PHI (r4v7 int) = (r4v1 int), (r4v2 int) binds: [B:36:0x001a, B:39:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c() {
        /*
            r8 = this;
            java.lang.String r0 = "MicroMsg.CpuCardConfigManager"
            r1 = 0
            r2 = 0
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Exception -> L6a
            android.nfc.NfcAdapter r3 = android.nfc.NfcAdapter.getDefaultAdapter(r3)     // Catch: java.lang.Exception -> L6a
            if (r3 != 0) goto L12
            java.lang.String r3 = "Nfc not support no need update"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r3, r1)     // Catch: java.lang.Exception -> L6a
            goto L72
        L12:
            wq4.tk4 r3 = r8.f380932d
            if (r3 == 0) goto L72
            int r3 = r3.f410826f
            r4 = 1800(0x708, float:2.522E-42)
            if (r3 >= r4) goto L1e
        L1c:
            r3 = r4
            goto L24
        L1e:
            r4 = 604800(0x93a80, float:8.47505E-40)
            if (r3 <= r4) goto L24
            goto L1c
        L24:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "now="
            r4.<init>(r5)
            long r5 = com.tencent.mm.sdk.platformtools.x8.i1()
            r4.append(r5)
            java.lang.String r5 = ", lastUpdateTime="
            r4.append(r5)
            wq4.tk4 r5 = r8.f380932d
            long r5 = r5.f410828h
            r4.append(r5)
            java.lang.String r5 = ", updateFreq="
            r4.append(r5)
            r4.append(r3)
            java.lang.String r5 = ", configUpdateFreq="
            r4.append(r5)
            wq4.tk4 r5 = r8.f380932d
            int r5 = r5.f410826f
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r4, r1)
            long r4 = com.tencent.mm.sdk.platformtools.x8.i1()
            wq4.tk4 r6 = r8.f380932d
            long r6 = r6.f410828h
            long r4 = r4 - r6
            long r6 = (long) r3
            int r3 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r3 <= 0) goto L72
            r2 = 1
            goto L72
        L6a:
            r3 = move-exception
            java.lang.String r4 = ""
            java.lang.Object[] r5 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r3, r4, r5)
        L72:
            if (r2 == 0) goto L92
            java.lang.String r2 = "do update cpu card config"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r1)
            com.tencent.mm.modelbase.s1 r0 = nt0.n8.e()
            r1 = 1561(0x619, float:2.187E-42)
            r0.a(r1, r8)
            com.tencent.mm.modelbase.s1 r0 = nt0.n8.e()
            uc3.a r1 = new uc3.a
            wq4.tk4 r2 = r8.f380932d
            int r2 = r2.f410825e
            r1.<init>(r2)
            r0.g(r1)
        L92:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vc3.a.c():void");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        f60 f60Var;
        n8.e().s(1561, this);
        if (n1Var instanceof uc3.a) {
            if (this.f380932d == null) {
                a();
            }
            tk4 tk4Var = this.f380932d;
            tk4Var.f410828h = x8.i1();
            if (i16 == 0 && i17 == 0 && (f60Var = (f60) ((uc3.a) n1Var).f372117e.f66621b.f66604a) != null) {
                if (a0.c()) {
                    f60Var.f398815g = 0;
                }
                tk4Var.f410826f = f60Var.f398814f;
                tk4Var.f410827g = f60Var.f398815g;
                if (((Integer) n8.b().q().m(y2.USERINFO_NFC_OPEN_SWITCH_INT_SYNC, 0)).intValue() == 0) {
                    if (f60Var.f398815g == 1) {
                        x8.I1(a3.f181960a, new ComponentName(a3.f181961b, "com.tencent.mm.plugin.nfc_open.ui.NfcWebViewUI"), 1, 1);
                    } else {
                        x8.I1(a3.f181960a, new ComponentName(a3.f181961b, "com.tencent.mm.plugin.nfc_open.ui.NfcWebViewUI"), 2, 1);
                    }
                }
                n8.b().q().x(y2.USERINFO_NFC_OPEN_DEFAULT_SWITCH_INT_SYNC, Integer.valueOf(f60Var.f398815g));
                n8.b().q().x(y2.USERINFO_NFC_OPEN_SWITCH_WORDING_STRING_SYNC, f60Var.f398816h);
                int i18 = tk4Var.f410825e;
                int i19 = f60Var.f398813e;
                if (i18 == i19) {
                    m2.j("MicroMsg.CpuCardConfigManager", "nfc-onSceneEnd no config change return version = " + f60Var.f398813e, null);
                    b(tk4Var);
                    return;
                }
                tk4Var.f410825e = i19;
                m2.j("MicroMsg.CpuCardConfigManager", "nfc-onSceneEnd config new version: %d", Integer.valueOf(i19));
                LinkedList linkedList = f60Var.f398812d;
                if (linkedList == null || linkedList.isEmpty()) {
                    tk4Var.f410824d.clear();
                } else {
                    LinkedList linkedList2 = tk4Var.f410824d;
                    if (linkedList2 == null) {
                        tk4Var.f410824d = new LinkedList();
                    } else {
                        linkedList2.clear();
                    }
                    for (int i26 = 0; i26 < linkedList.size(); i26++) {
                        yq yqVar = new yq();
                        yqVar.f415406e = ((yq) linkedList.get(i26)).f415406e;
                        int i27 = ((yq) linkedList.get(i26)).f415407f;
                        yqVar.f415407f = i27;
                        x8.q1(Integer.valueOf(i27));
                        LinkedList linkedList3 = yqVar.f415405d;
                        if (linkedList3 == null) {
                            yqVar.f415405d = new LinkedList();
                        } else {
                            linkedList3.clear();
                        }
                        for (int i28 = 0; i28 < ((yq) linkedList.get(i26)).f415405d.size(); i28++) {
                            g60 g60Var = new g60();
                            LinkedList linkedList4 = g60Var.f399651d;
                            if (linkedList4 == null) {
                                g60Var.f399651d = new LinkedList();
                            } else {
                                linkedList4.clear();
                            }
                            for (int i29 = 0; i29 < ((g60) ((yq) linkedList.get(i26)).f415405d.get(i28)).f399651d.size(); i29++) {
                                z10 z10Var = new z10();
                                z10Var.f415681d = ((z10) ((g60) ((yq) linkedList.get(i26)).f415405d.get(i28)).f399651d.get(i29)).f415681d;
                                z10Var.f415682e = ((z10) ((g60) ((yq) linkedList.get(i26)).f415405d.get(i28)).f399651d.get(i29)).f415682e;
                                g60Var.f399651d.add(z10Var);
                            }
                            yqVar.f415405d.add(g60Var);
                        }
                        tk4Var.f410824d.add(yqVar);
                    }
                }
            }
            b(tk4Var);
        }
    }
}
