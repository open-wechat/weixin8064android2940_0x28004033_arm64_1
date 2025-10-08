package com.tencent.mm.plugin.normsg;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.BitmapFactory;
import android.hardware.camera2.CameraManager;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import bv4.n0;
import cd3.a0;
import cd3.b0;
import cd3.c0;
import cd3.k0;
import cd3.l0;
import cd3.m0;
import cd3.q0;
import cd3.r0;
import com.iqoo.secure.antifraud.thirdpart.CheckRiskResult;
import com.tencent.mm.autogen.events.DecodeQRCodeInImageSyncEvent;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.normsgext.QValue;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.zero.LoadNormsgJNIService;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.util.HotpotService;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.qbar.WxQBarResult;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import dl.u3;
import iw1.e0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import rg0.j1;
import v55.f0;
import v80.u1;
import w80.s2;
import w80.z1;
import wq4.kl5;
import wq4.nl5;
import wq4.ol5;
import wq4.pl5;

@cv4.b(dependencies = {co4.v.class, LoadNormsgJNIService.class})
/* loaded from: classes11.dex */
public class u extends bv4.w implements xc3.j, com.tencent.mm.normsg.b, com.tencent.mm.normsgext.a, com.tencent.mm.normsgcontent.a {

    /* renamed from: f */
    public static final q3 f143590f = new q3("NormsgWorker");

    /* renamed from: g */
    public static String f143591g = "";

    /* renamed from: d */
    public final Map f143592d = new ConcurrentHashMap();

    /* renamed from: e */
    public final boolean[] f143593e = {false};

    @Override // xc3.j
    public boolean A3(int i16, byte[] bArr, int i17, int i18, PByteArray pByteArray) {
        QValue qValue = new QValue();
        QValue qValue2 = new QValue();
        QValue qValue3 = new QValue();
        boolean zA = com.tencent.mm.normsgext.b.a(i16, bArr, i17, i18, qValue, qValue2, qValue3);
        if (zA) {
            nl5 nl5Var = new nl5();
            nl5Var.f405744d = ((Integer) qValue.b(0)).intValue();
            nl5Var.f405745e = ((Integer) qValue2.b(0)).intValue();
            nl5Var.f405746f = com.tencent.mm.protobuf.g.b((byte[]) qValue3.a());
            try {
                pByteArray.value = nl5Var.toByteArray();
            } catch (IOException unused) {
                m2.e("MicroMsg.NormsgSourceImpl", "[-] pb deseralize failed", null);
            }
        }
        return zA;
    }

    public boolean Ba() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        boolean z16;
        Context context = a3.f181960a;
        String str = z9.f182649a;
        ActivityManager activityManager = (ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            z16 = false;
        } else {
            int iMyUid = Process.myUid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.uid == iMyUid && str.equals(runningAppProcessInfo.processName)) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        }
        return z16 && !a3.f181967h;
    }

    public boolean Ca(String str, byte[] bArr) {
        StringBuilder sbReverse = new StringBuilder("gsmron").reverse();
        sbReverse.append(new StringBuilder("atadtsurt_").reverse().toString());
        return r4.H(sbReverse.toString()).D(str, bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bc A[Catch: all -> 0x00c5, TRY_LEAVE, TryCatch #0 {all -> 0x00c5, blocks: (B:71:0x0098, B:73:0x00bc), top: B:80:0x0098 }] */
    /* JADX WARN: Type inference failed for: r0v14, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v7 */
    @Override // xc3.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] D7(long r20, com.tencent.mm.plugin.normsg.api.CameraStatus r22, com.tencent.mm.plugin.normsg.api.AudioModeStatus r23, long r24, com.tencent.mm.plugin.normsg.api.CameraStatus r26, com.tencent.mm.plugin.normsg.api.AudioModeStatus r27) {
        /*
            r19 = this;
            r1 = r20
            r3 = r22
            r4 = r23
            r5 = r24
            r7 = r26
            r8 = r27
            java.lang.String r9 = "result"
            java.lang.String r10 = "a_k_pr_a_m_s"
            java.lang.String r11 = "a_k_pr_c_s"
            java.lang.String r12 = "a_k_pr_r_t"
            java.lang.String r13 = "a_k_a_m_s"
            java.lang.String r14 = "a_k_c_s"
            java.lang.String r15 = "a_k_r_t"
            r16 = r9
            java.lang.String r9 = "MicroMsg.NormsgSourceImpl"
            java.lang.String r0 = "get ecai skip: isMainProcStandby="
            r17 = r9
            boolean r18 = r19.Ba()     // Catch: java.lang.Throwable -> L7c
            if (r18 == 0) goto L5b
            android.os.Bundle r0 = new android.os.Bundle     // Catch: java.lang.Throwable -> L57
            r0.<init>()     // Catch: java.lang.Throwable -> L57
            r0.putLong(r15, r1)     // Catch: java.lang.Throwable -> L57
            r0.putParcelable(r14, r3)     // Catch: java.lang.Throwable -> L57
            r0.putParcelable(r13, r4)     // Catch: java.lang.Throwable -> L57
            r0.putLong(r12, r5)     // Catch: java.lang.Throwable -> L57
            r0.putParcelable(r11, r7)     // Catch: java.lang.Throwable -> L57
            r0.putParcelable(r10, r8)     // Catch: java.lang.Throwable -> L57
            java.lang.String r9 = com.tencent.mm.sdk.platformtools.z9.f182649a     // Catch: java.lang.Throwable -> L57
            java.lang.Class<com.tencent.mm.plugin.normsg.m> r8 = com.tencent.mm.plugin.normsg.m.class
            android.os.Parcelable r0 = com.tencent.mm.ipcinvoker.d0.f(r9, r0, r8)     // Catch: java.lang.Throwable -> L57
            android.os.Bundle r0 = (android.os.Bundle) r0     // Catch: java.lang.Throwable -> L57
            r8 = r16
            if (r0 == 0) goto L54
            byte[] r0 = r0.getByteArray(r8)     // Catch: java.lang.Throwable -> L78
            if (r0 == 0) goto L54
            return r0
        L54:
            r16 = r8
            goto L73
        L57:
            r0 = move-exception
            r8 = r16
            goto L7d
        L5b:
            r8 = r16
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L78
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L78
            boolean r0 = com.tencent.mm.sdk.platformtools.a3.f181967h     // Catch: java.lang.Throwable -> L78
            r9.append(r0)     // Catch: java.lang.Throwable -> L78
            java.lang.String r0 = r9.toString()     // Catch: java.lang.Throwable -> L78
            r16 = r8
            r9 = r17
            r8 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r9, r0, r8)     // Catch: java.lang.Throwable -> L76
        L73:
            r17 = r10
            goto L93
        L76:
            r0 = move-exception
            goto L7f
        L78:
            r0 = move-exception
            r16 = r8
            goto L7d
        L7c:
            r0 = move-exception
        L7d:
            r9 = r17
        L7f:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r17 = r10
            java.lang.String r10 = "get ecai error: "
            r8.<init>(r10)
            r8.append(r0)
            java.lang.String r0 = r8.toString()
            r8 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r9, r0, r8)
        L93:
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            int r8 = com.tencent.mm.plugin.normsg.NormsgDataService.f143571f
            r8 = 0
            android.os.Bundle r9 = new android.os.Bundle     // Catch: java.lang.Throwable -> Lc5
            r9.<init>()     // Catch: java.lang.Throwable -> Lc5
            r9.putLong(r15, r1)     // Catch: java.lang.Throwable -> Lc5
            r9.putParcelable(r14, r3)     // Catch: java.lang.Throwable -> Lc5
            r9.putParcelable(r13, r4)     // Catch: java.lang.Throwable -> Lc5
            r9.putLong(r12, r5)     // Catch: java.lang.Throwable -> Lc5
            r9.putParcelable(r11, r7)     // Catch: java.lang.Throwable -> Lc5
            r1 = r27
            r2 = r17
            r9.putParcelable(r2, r1)     // Catch: java.lang.Throwable -> Lc5
            java.lang.Class<com.tencent.mm.plugin.normsg.NormsgDataService> r1 = com.tencent.mm.plugin.normsg.NormsgDataService.class
            r2 = 6
            android.os.Bundle r0 = com.tencent.mm.util.HotpotService.a(r0, r1, r2, r9)     // Catch: java.lang.Throwable -> Lc5
            if (r0 == 0) goto Lcf
            r1 = r16
            byte[] r0 = r0.getByteArray(r1)     // Catch: java.lang.Throwable -> Lc5
            if (r0 == 0) goto Lcf
            goto Ld1
        Lc5:
            r0 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r8]
            java.lang.String r2 = "MicroMsg.NormsgDS"
            java.lang.String r3 = "Fail to call m6."
            com.tencent.mm.sdk.platformtools.m2.n(r2, r0, r3, r1)
        Lcf:
            byte[] r0 = new byte[r8]
        Ld1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.normsg.u.D7(long, com.tencent.mm.plugin.normsg.api.CameraStatus, com.tencent.mm.plugin.normsg.api.AudioModeStatus, long, com.tencent.mm.plugin.normsg.api.CameraStatus, com.tencent.mm.plugin.normsg.api.AudioModeStatus):byte[]");
    }

    @Override // xc3.j
    public com.tencent.mm.normsg.b D8() {
        return this;
    }

    @Override // xc3.j
    public boolean E4() {
        return com.tencent.mm.normsg.j.q();
    }

    public void Fa(String str) {
        StringBuilder sbReverse = new StringBuilder("gsmron").reverse();
        sbReverse.append(new StringBuilder("atadtsurt_").reverse().toString());
        r4.H(sbReverse.toString()).remove(str);
    }

    @Override // xc3.j
    public void Fg(String str, MotionEvent motionEvent, boolean z16) {
        com.tencent.mm.normsg.l.g(str, motionEvent, z16);
    }

    @Override // xc3.j
    public void G9(String str) {
        com.tencent.mm.normsg.l.l(str);
    }

    @Override // xc3.j
    public ArrayList Gb() {
        try {
            Bundle bundle = (Bundle) d0.f(z9.f182650b, new IPCVoid(), l.class);
            if (bundle != null) {
                bundle.setClassLoader(CheckRiskResult.class.getClassLoader());
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("result");
                if (parcelableArrayList != null) {
                    return parcelableArrayList;
                }
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.NormsgSourceImpl", "call cssfv error:" + th6, null);
        }
        return new ArrayList();
    }

    @Override // xc3.j
    public void Gd() {
        m2.j("MicroMsg.NormsgSourceImpl", "[+] Explained by src i1.", null);
        if (a3.s()) {
            Context context = a3.f181960a;
            if (context == null) {
                String str = z.f182616a;
                if (vs4.c.a()) {
                    throw new IllegalStateException("MMApplicationContext has not been initialized.");
                }
                m2.e("MicroMsg.NormsgSourceImpl", "[-] MMApplicationContext has not been initialized.", null);
                return;
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
            intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
            intentFilter.addDataScheme("package");
            context.registerReceiver(new g(this), intentFilter);
        }
    }

    @Override // xc3.j
    public String Ge() {
        return "";
    }

    @Override // xc3.j
    public void Ha(String str, String str2, String str3, int i16, int i17) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] bArrA = com.tencent.mm.normsgcontent.b.a(str, str2, str3, i16, i17);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 >= 1000 && jCurrentTimeMillis2 <= 2000) {
                g0.INSTANCE.idkeyStat(416L, 6L, 1L, false);
            } else if (jCurrentTimeMillis2 > 2000 && jCurrentTimeMillis2 <= 4000) {
                g0.INSTANCE.idkeyStat(416L, 7L, 1L, false);
            } else if (jCurrentTimeMillis2 > 4000) {
                g0.INSTANCE.idkeyStat(416L, 8L, 1L, false);
            }
            Bundle bundle = new Bundle();
            bundle.putByteArray("WKWAR", bArrA);
            d0.d(z9.f182649a, bundle, s.class, new i(this));
        } catch (Throwable th6) {
            m2.j("MicroMsg.NormsgSourceImpl", "invoke wkat failed in remote process: %s", th6.toString());
        }
    }

    @Override // xc3.j
    public byte[] J8() {
        return com.tencent.mm.normsg.m.a();
    }

    @Override // xc3.j
    public void M2(long j16) {
        if (j16 <= 0) {
            return;
        }
        vc5.i iVar = zc3.c.f443542c;
        Object objA = iVar.f380944a;
        if (objA == null) {
            synchronized (iVar) {
                objA = iVar.f380944a;
                if (objA == null) {
                    objA = iVar.a();
                    iVar.f380944a = objA;
                }
            }
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.arg1 = 6;
        messageObtain.arg2 = 1;
        messageObtain.obj = Long.valueOf(j16);
        ((zc3.c) objA).f443544b.sendMessageDelayed(messageObtain, 10000);
    }

    @Override // xc3.j
    public byte[] N8() {
        return new ByteArrayOutputStream().toByteArray();
    }

    @Override // xc3.j
    public byte[] O2(xc3.h hVar, xc3.i iVar) {
        try {
            kl5 kl5Var = new kl5();
            String str = "";
            if (hVar != null) {
                ArrayList arrayListSa = sa(new j(this, hVar));
                if (arrayListSa.size() == 1) {
                    ol5 ol5Var = (ol5) arrayListSa.get(0);
                    String str2 = hVar.f422344b;
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "";
                    }
                    ol5Var.f406660n = str2;
                    kl5Var.f403232f = ol5Var;
                }
            }
            if (iVar != null) {
                String str3 = iVar.f422345a;
                pl5 pl5Var = new pl5();
                pl5Var.f407447d = iVar.f422346b;
                x1 x1VarN = w6.n(TextUtils.isEmpty(str3) ? "" : str3);
                pl5Var.f407448e = (int) (x1VarN != null ? x1VarN.f199919c : 0L);
                if (TextUtils.isEmpty(str3)) {
                    str3 = "";
                }
                pl5Var.f407449f = w6.q(str3);
                String str4 = iVar.f422347c;
                if (!TextUtils.isEmpty(str4)) {
                    str = str4;
                }
                pl5Var.f407450g = str;
                pl5Var.f407451h = iVar.f422348d;
                kl5Var.f403234h = pl5Var;
            }
            return kl5Var.toByteArray();
        } catch (Throwable th6) {
            m2.e("MicroMsg.NormsgSourceImpl", "gscmf failed: %s", th6.toString());
            return new byte[0];
        }
    }

    @Override // xc3.j
    public int Og() {
        return com.tencent.mm.normsg.j.b();
    }

    @Override // xc3.j
    public ArrayList Pb(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            arrayList2.add(new byte[0]);
        }
        ArrayList arrayListSa = sa(arrayList);
        for (int i17 = 0; i17 < arrayList.size(); i17++) {
            try {
                arrayList2.set(i17, ((ol5) arrayListSa.get(i17)).toByteArray());
            } catch (Exception unused) {
            }
        }
        return arrayList2;
    }

    @Override // xc3.j
    public void Q1(String str, int i16) {
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(iw1.d0.clicfg_sensor_max_sampling_count, 200);
        if (iSa <= 0) {
            iSa = 0;
        }
        bd3.b bVar = new bd3.b(str, iSa);
        if (iSa > 0) {
            vc5.i iVar = ad3.c.f2530d;
            Object objA = iVar.f380944a;
            if (objA == null) {
                synchronized (iVar) {
                    objA = iVar.f380944a;
                    if (objA == null) {
                        objA = iVar.a();
                        iVar.f380944a = objA;
                    }
                }
            }
            ad3.c cVar = (ad3.c) objA;
            cVar.c(1, i16, bVar, 0L);
            cVar.c(3, 0, str, bVar.f14528b);
        }
    }

    @Override // xc3.j
    public byte[] Q2(int i16) {
        return com.tencent.mm.normsg.j.e(i16);
    }

    @Override // xc3.j
    public void R1() {
        synchronized (this.f143593e) {
            this.f143593e[0] = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xc3.j
    public byte[] S2(byte[] bArr) {
        String str = "MicroMsg.NormsgSourceImpl";
        try {
            if (Ba()) {
                Bundle bundle = new Bundle();
                bundle.putByteArray("a_k_a_r_i_f_o", bArr);
                Bundle bundle2 = (Bundle) d0.f(z9.f182649a, bundle, n.class);
                str = str;
                if (bundle2 != null) {
                    byte[] byteArray = bundle2.getByteArray("result");
                    str = byteArray;
                    if (byteArray != 0) {
                        return byteArray;
                    }
                }
            } else {
                m2.j("MicroMsg.NormsgSourceImpl", "get eniarifo skip: isMainProcStandby=" + a3.f181967h, null);
                str = str;
            }
        } catch (Throwable th6) {
            m2.j(str, "get eniarifo error: " + th6, null);
        }
        Context context = a3.f181960a;
        int i16 = NormsgDataService.f143571f;
        try {
            Bundle bundle3 = new Bundle();
            bundle3.putByteArray("a_k_a_r_i_f_o", bArr);
            Bundle bundleA = HotpotService.a(context, NormsgDataService.class, 7, bundle3);
            if (bundleA != null) {
                byte[] byteArray2 = bundleA.getByteArray("result");
                if (byteArray2 != null) {
                    return byteArray2;
                }
            }
        } catch (Throwable th7) {
            m2.n("MicroMsg.NormsgDS", th7, "Fail to call m7.", new Object[0]);
        }
        return new byte[0];
    }

    @Override // xc3.j
    public String S3() {
        return com.tencent.mm.normsg.m.c();
    }

    @Override // xc3.j
    public boolean Sd(String str) {
        return com.tencent.mm.normsg.l.e(str);
    }

    @Override // xc3.j
    public byte[] Ug(String str) {
        return com.tencent.mm.normsg.l.b(str);
    }

    @Override // xc3.j
    public boolean Va() {
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(iw1.d0.clicfg_disable_smart_click_for_lucky_money, 0) > 0;
    }

    @Override // xc3.j
    public byte[] Vg(int i16) {
        return com.tencent.mm.normsg.m.b(i16, j1.a() ? 15 : 0);
    }

    @Override // xc3.j
    public boolean W5() {
        return com.tencent.mm.normsg.j.r();
    }

    @Override // xc3.j
    public void W6(String str) {
        com.tencent.mm.normsg.l.m(str);
    }

    @Override // xc3.j
    public byte[] a5(int i16) {
        try {
            return com.tencent.mm.normsg.j.f(0, j1.a() ? 0 : 31, i16);
        } catch (Exception e16) {
            m2.e("MicroMsg.NormsgSourceImpl", "get brief security info error: %s", e16.toString());
            return new byte[0];
        }
    }

    public final String aa(String str) {
        if (x8.K0(str)) {
            return str;
        }
        StringBuilder sb6 = new StringBuilder(str.length());
        for (int i16 = 0; i16 < str.length(); i16++) {
            char cCharAt = str.charAt(i16);
            if (cCharAt == '\"') {
                sb6.append("&quot;");
            } else if (cCharAt == '<') {
                sb6.append("&lt;");
            } else if (cCharAt == '>') {
                sb6.append("&gt;");
            } else if (cCharAt == '&') {
                sb6.append("&amp;");
            } else if (cCharAt == '\'') {
                sb6.append("&apos;");
            } else if (cCharAt > '~' || cCharAt == '[' || cCharAt == ']') {
                sb6.append("&#");
                sb6.append((int) cCharAt);
                sb6.append(';');
            } else {
                sb6.append(cCharAt);
            }
        }
        return sb6.toString();
    }

    @Override // xc3.j
    public byte[] b(int i16, String str, long j16, int i17, String str2) {
        byte[] byteArray;
        try {
            if (Ba()) {
                Bundle bundle = new Bundle();
                bundle.putInt("a_k_d_i", i16);
                bundle.putString("a_k_d_n", str);
                bundle.putLong("a_k_t", j16);
                bundle.putInt("a_k_d_e_t", i17);
                bundle.putString("a_k_d_o_p", str2);
                Bundle bundle2 = (Bundle) d0.f(z9.f182649a, bundle, p.class);
                if (bundle2 != null && (byteArray = bundle2.getByteArray("result")) != null) {
                    return byteArray;
                }
            } else {
                m2.j("MicroMsg.NormsgSourceImpl", "get enia skip: isMainProcStandby=" + a3.f181967h, null);
            }
        } catch (Throwable th6) {
            m2.j("MicroMsg.NormsgSourceImpl", "get enia error: " + th6, null);
        }
        Context context = a3.f181960a;
        int i18 = NormsgDataService.f143571f;
        try {
            Bundle bundle3 = new Bundle();
            bundle3.putInt("a_k_d_i", i16);
            bundle3.putString("a_k_d_n", str);
            bundle3.putLong("a_k_t", j16);
            bundle3.putInt("a_k_d_e_t", i17);
            bundle3.putString("a_k_d_o_p", str2);
            Bundle bundleA = HotpotService.a(context, NormsgDataService.class, 5, bundle3);
            if (bundleA != null) {
                byte[] byteArray2 = bundleA.getByteArray("result");
                if (byteArray2 != null) {
                    return byteArray2;
                }
            }
        } catch (Throwable th7) {
            m2.n("MicroMsg.NormsgDS", th7, "Fail to call m5.", new Object[0]);
        }
        return new byte[0];
    }

    /* JADX WARN: Can't wrap try/catch for region: R(87:187|189|(1:191)(1:192)|193|(2:195|(1:197)(1:198))(1:199)|200|(1:202)(80:203|(1:205)|207|(1:215)(1:214)|216|(1:218)(1:219)|220|357|221|(1:225)(1:226)|227|363|228|229|361|230|(5:235|369|236|(1:238)(1:240)|241)(1:244)|245|(4:247|(1:249)|250|(1:252))(1:253)|254|(2:256|(1:258))|259|(1:261)|262|(1:264)|265|367|266|(3:268|(2:270|372)(1:373)|271)|371|273|(1:275)|276|(1:278)|279|(1:281)|282|(1:284)|285|(1:287)|288|(1:290)|291|359|292|(2:294|(1:299))(0)|300|(1:302)|303|(1:305)|306|(2:308|(1:310)(1:311))(1:312)|313|(1:315)|316|(1:318)|319|(1:321)|322|(1:324)|325|(1:327)|328|(1:330)|331|(1:333)|334|(1:336)|337|(1:339)|340|365|341|(1:343)(1:344)|348|(1:350)|351|(1:353)|354|355)|206|207|(2:209|215)(0)|216|(0)(0)|220|357|221|(0)(0)|227|363|228|229|361|230|(0)(0)|245|(0)(0)|254|(0)|259|(0)|262|(0)|265|367|266|(0)|371|273|(0)|276|(0)|279|(0)|282|(0)|285|(0)|288|(0)|291|359|292|(0)(0)|300|(0)|303|(0)|306|(0)(0)|313|(0)|316|(0)|319|(0)|322|(0)|325|(0)|328|(0)|331|(0)|334|(0)|337|(0)|340|365|341|(0)(0)|348|(0)|351|(0)|354|355|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x00ba, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NormsgSourceImpl", "app not installed, packageName = " + com.tencent.mm.sdk.platformtools.a3.f181961b, null);
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x00e4, code lost:
    
        r22 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00e6, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NormsgSourceImpl", "app not installed, packageName = " + com.tencent.mm.sdk.platformtools.a3.f181961b, null);
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x02c8, code lost:
    
        r14 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x0381, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0382, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.DeviceInfo", r0, "getMobileSPType", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x04d8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x04d9, code lost:
    
        r2 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NormsgSourceImpl", "getNetTypeStr: %s", com.tencent.mm.sdk.platformtools.c4.c(r0));
        r0 = "";
     */
    /* JADX WARN: Removed duplicated region for block: B:215:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x02af A[Catch: all -> 0x02c8, TRY_LEAVE, TryCatch #5 {all -> 0x02c8, blocks: (B:266:0x0299, B:268:0x02af), top: B:367:0x0299 }] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0378 A[Catch: all -> 0x0381, TRY_LEAVE, TryCatch #1 {all -> 0x0381, blocks: (B:292:0x036e, B:294:0x0378), top: B:359:0x036e }] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x04c3  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x04c7 A[Catch: Exception -> 0x04d8, TRY_LEAVE, TryCatch #4 {Exception -> 0x04d8, blocks: (B:341:0x04b0, B:344:0x04c7), top: B:365:0x04b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0562  */
    @Override // xc3.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String d3(int r33) throws android.content.pm.PackageManager.NameNotFoundException, java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 1428
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.normsg.u.d3(int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String da(android.content.Context r9, java.lang.String r10) {
        /*
            r8 = this;
            java.util.Map r0 = r8.f143592d
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.Object r1 = r0.get(r10)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = ""
            if (r1 != 0) goto L83
            int r1 = com.tencent.mm.plugin.normsg.NormsgDataService.f143571f
            java.lang.String r1 = "Fail to call m1."
            java.lang.String r3 = "MicroMsg.NormsgDS"
            java.lang.String r4 = com.tencent.mm.app.z.f51272c
            if (r4 == 0) goto L1e
            int r5 = r4.length()
            if (r5 != 0) goto L20
        L1e:
            java.lang.String r4 = com.tencent.mm.sdk.platformtools.a3.f181961b
        L20:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = com.tencent.mm.sdk.platformtools.a3.f181961b
            r5.append(r6)
            java.lang.String r6 = ":hotpot.."
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            boolean r4 = r5.equalsIgnoreCase(r4)
            r5 = 0
            if (r4 == 0) goto L4e
            android.content.pm.PackageManager r9 = r9.getPackageManager()     // Catch: java.lang.Throwable -> L4b
            android.content.pm.ApplicationInfo r1 = r9.getApplicationInfo(r10, r5)     // Catch: java.lang.Throwable -> L4b
            java.lang.CharSequence r9 = r1.loadLabel(r9)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L4b
            goto L4c
        L4b:
            r9 = r2
        L4c:
            r1 = r9
            goto L7a
        L4e:
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r6 = "package_name"
            r4.putString(r6, r10)
            java.lang.Class<com.tencent.mm.plugin.normsg.NormsgDataService> r6 = com.tencent.mm.plugin.normsg.NormsgDataService.class
            r7 = 1
            android.os.Bundle r9 = com.tencent.mm.util.HotpotService.a(r9, r6, r7, r4)     // Catch: v55.f0 -> L60 v55.g0 -> L67
            goto L70
        L60:
            r9 = move-exception
            java.lang.Object[] r4 = new java.lang.Object[r5]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r9, r1, r4)
            goto L6f
        L67:
            r9 = move-exception
            java.lang.Object[] r4 = new java.lang.Object[r5]
            java.lang.Throwable r9 = r9.f378924d
            com.tencent.mm.sdk.platformtools.m2.n(r3, r9, r1, r4)
        L6f:
            r9 = 0
        L70:
            if (r9 == 0) goto L79
            java.lang.String r1 = "result"
            java.lang.String r9 = r9.getString(r1, r2)
            goto L4c
        L79:
            r1 = r2
        L7a:
            boolean r9 = android.text.TextUtils.isEmpty(r1)
            if (r9 != 0) goto L83
            r0.put(r10, r1)
        L83:
            boolean r9 = com.tencent.mm.sdk.platformtools.x8.f182599a
            if (r1 != 0) goto L88
            goto L89
        L88:
            r2 = r1
        L89:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.normsg.u.da(android.content.Context, java.lang.String):java.lang.String");
    }

    @Override // xc3.j
    public String dg() {
        return com.tencent.mm.normsg.m.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xc3.j
    public byte[] eg(int i16, ArrayList arrayList, int i17) {
        String str = "MicroMsg.NormsgSourceImpl";
        try {
            if (Ba()) {
                Bundle bundle = new Bundle();
                bundle.putInt("a_k_r_c", i16);
                bundle.putParcelableArrayList("a_k_c_r_r", arrayList);
                bundle.putInt("a_k_v_a_f_c", i17);
                Bundle bundle2 = (Bundle) d0.f(z9.f182649a, bundle, q.class);
                str = str;
                if (bundle2 != null) {
                    byte[] byteArray = bundle2.getByteArray("result");
                    str = byteArray;
                    if (byteArray != 0) {
                        return byteArray;
                    }
                }
            } else {
                m2.j("MicroMsg.NormsgSourceImpl", "get evafr skip: isMainProcStandby=" + a3.f181967h, null);
                str = str;
            }
        } catch (Throwable th6) {
            m2.j(str, "get evafr error: " + th6, null);
        }
        Context context = a3.f181960a;
        int i18 = NormsgDataService.f143571f;
        try {
            Bundle bundle3 = new Bundle();
            bundle3.putInt("a_k_r_c", i16);
            bundle3.putParcelableArrayList("a_k_c_r_r", arrayList);
            bundle3.putInt("a_k_v_a_f_c", i17);
            Bundle bundleA = HotpotService.a(context, NormsgDataService.class, 8, bundle3);
            if (bundleA != null) {
                byte[] byteArray2 = bundleA.getByteArray("result");
                if (byteArray2 != null) {
                    return byteArray2;
                }
            }
        } catch (Throwable th7) {
            m2.n("MicroMsg.NormsgDS", th7, "Fail to call m8.", new Object[0]);
        }
        return new byte[0];
    }

    public byte[] fa(String str) {
        StringBuilder sbReverse = new StringBuilder("gsmron").reverse();
        sbReverse.append(new StringBuilder("atadtsurt_").reverse().toString());
        return r4.H(sbReverse.toString()).j(str);
    }

    @Override // xc3.j
    public void ff() {
        synchronized (this.f143593e) {
            this.f143593e[0] = true;
        }
    }

    @Override // xc3.j
    public boolean g6() {
        boolean z16;
        synchronized (this.f143593e) {
            z16 = this.f143593e[0];
        }
        return z16;
    }

    public long ga() {
        cd3.b bVar = cd3.e.f23046i;
        cd3.e eVar = cd3.c.f23042a;
        synchronized (eVar) {
            long j16 = eVar.f23051e;
            synchronized (eVar) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - eVar.f23050d >= 259200000) {
                    eVar.f23051e = 0L;
                    eVar.f23050d = jCurrentTimeMillis;
                    eVar.e();
                }
            }
            return j16;
        }
        return j16;
    }

    @Override // xc3.j
    public void ia(String str, String str2, String str3) {
        com.tencent.mm.normsg.l.j(str, str2, str3);
    }

    @Override // xc3.j
    public void j6(int i16, int i17, int i18) {
    }

    @Override // xc3.j
    public void jg(xc3.k kVar) {
    }

    @Override // xc3.j
    public boolean kd() {
        return com.tencent.mm.normsg.m.f();
    }

    @Override // xc3.j
    public void l9(View view, Class cls) {
        View.OnClickListener onClickListener;
        View.OnTouchListener onTouchListener;
        Map map = cd3.d0.f23044a;
        if (view == null) {
            throw new IllegalArgumentException("target is null.");
        }
        if (cls == null) {
            throw new IllegalArgumentException("reportEventClass is null.");
        }
        Object objA = k0.a(view, "getListenerInfo", null, new Object[0]);
        if (objA != null) {
            onTouchListener = (View.OnTouchListener) k0.e(objA, "mOnTouchListener");
            onClickListener = (View.OnClickListener) k0.e(objA, "mOnClickListener");
        } else {
            onClickListener = null;
            onTouchListener = null;
        }
        if (onTouchListener == null) {
            view.setOnTouchListener(new c0(null));
        } else if (!(onTouchListener instanceof c0)) {
            view.setOnTouchListener(new c0(onTouchListener));
        }
        if (onClickListener == null) {
            view.setOnClickListener(new b0(null));
        } else if (!(onClickListener instanceof b0)) {
            view.setOnClickListener(new b0(onClickListener));
        }
        Map map2 = cd3.d0.f23044a;
        synchronized (map2) {
            ((WeakHashMap) map2).put(view, cls);
        }
    }

    @Override // xc3.j
    public void la(boolean z16) {
    }

    @Override // xc3.j
    public void m7(String str, String str2) {
        com.tencent.mm.normsg.l.i(str, str2);
    }

    public boolean ma(Context context) {
        int i16 = NormsgDataService.f143571f;
        Bundle bundle = null;
        try {
            m2.j("MicroMsg.NormsgDS", "hit getPhoneState", null);
            Bundle bundleA = HotpotService.a(context, NormsgDataService.class, 2, null);
            m2.j("MicroMsg.NormsgDS", "hit getPhoneState end.", null);
            bundle = bundleA;
        } catch (f0 e16) {
            m2.n("MicroMsg.NormsgDS", e16, "Fail to call m2.", new Object[0]);
        } catch (v55.g0 e17) {
            m2.n("MicroMsg.NormsgDS", e17.f378924d, "Fail to call m2.", new Object[0]);
        }
        return bundle != null && bundle.getBoolean("result", false);
    }

    @Override // xc3.j
    public byte[] mg(String str) {
        return com.tencent.mm.normsg.l.d(str);
    }

    @Override // xc3.j
    public boolean nb(Object obj, Class cls) {
        return com.tencent.mm.normsg.n.b(obj, cls);
    }

    @Override // xc3.j
    public boolean nd(byte[] bArr, int i16, int i17) {
        return com.tencent.mm.normsg.m.g(bArr, i16, i17);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00d1  */
    @Override // bv4.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAccountInitialized(android.content.Context r8) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.normsg.u.onAccountInitialized(android.content.Context):void");
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        q0 q0Var = r0.f23101a;
        if (q0Var != null) {
            a3.f181960a.unregisterReceiver(q0Var);
        }
        r0.f23101a = null;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        com.tencent.mm.normsg.o.a(this);
        com.tencent.mm.normsgext.c.a(this);
        com.tencent.mm.normsgcontent.c.a(this);
        ((xc3.j) n0.c(xc3.j.class)).Gd();
        if (a3.s()) {
            m2.j("MicroMsg.NormsgSourceImpl", "start srd", null);
            l0 l0Var = l0.INSTANCE;
            l0Var.getClass();
            try {
                l0Var.i();
                DisplayManager displayManager = (DisplayManager) a3.f181960a.getSystemService("display");
                l0Var.f23092e = displayManager;
                displayManager.registerDisplayListener(new m0(l0Var), null);
            } catch (Throwable th6) {
                m2.s("MicroMsg.SRD", "SRD error: " + th6, null);
            }
            m2.j("MicroMsg.NormsgSourceImpl", "start csm", null);
            a0 a0Var = a0.INSTANCE;
            a0Var.getClass();
            try {
                ((CameraManager) a3.f181960a.getSystemService("camera")).registerAvailabilityCallback(new cd3.z(a0Var), a0.f23038f.getSelf());
                a0Var.f23040d.f143579d = System.currentTimeMillis() / 1000;
            } catch (Throwable th7) {
                m2.e("MicroMsg.CSM", "start csm failed: " + th7, null);
            }
            m2.j("MicroMsg.NormsgSourceImpl", "start asm", null);
            cd3.w wVar = cd3.w.INSTANCE;
            wVar.getClass();
            try {
                if (Build.VERSION.SDK_INT >= 31) {
                    wVar.h();
                }
            } catch (Throwable th8) {
                m2.e("MicroMsg.ASM", "start asm failed: " + th8, null);
            }
            m2.j("MicroMsg.NormsgSourceImpl", "start ORIM", null);
            dd3.c cVar = dd3.c.INSTANCE;
            boolean z16 = true;
            try {
                if (((oy1.e) ((e0) n0.c(e0.class))).sa(iw1.d0.clicfg_disable_receive_oppo_app_feature, 0) > 0) {
                    m2.j("MicroMsg.ORIM", "disable orim", null);
                } else {
                    dd3.b bVar = new dd3.b(cVar);
                    if (eo.h.a(33)) {
                        a3.f181960a.registerReceiver(bVar, new IntentFilter("com.oplus.phonemanager.APPRISK"));
                    } else {
                        a3.f181960a.registerReceiver(bVar, new IntentFilter("com.oplus.phonemanager.APPRISK"), 2);
                    }
                }
            } catch (Throwable th9) {
                m2.e("MicroMsg.ORIM", "start orim failed: " + th9, null);
            }
            m2.j("MicroMsg.NormsgSourceImpl", "start VAFM", null);
            dd3.g gVar = dd3.g.INSTANCE;
            gVar.getClass();
            try {
                if (((oy1.e) ((e0) n0.c(e0.class))).sa(iw1.d0.clicfg_disable_vivo_antifraud_detect_service, 0) <= 0) {
                    z16 = false;
                }
                if (z16) {
                    m2.j("MicroMsg.VAFM", "disable vafm", null);
                } else {
                    gVar.i();
                }
            } catch (Throwable th10) {
                m2.e("MicroMsg.VAFM", "start vafm failed: " + th10, null);
            }
        }
    }

    @Override // xc3.j
    public byte[] ph(String str, boolean z16) {
        return com.tencent.mm.normsg.l.c(str, z16);
    }

    @Override // xc3.j
    public void q1(long j16) {
        if (j16 <= 0) {
            return;
        }
        vc5.i iVar = zc3.c.f443542c;
        Object objA = iVar.f380944a;
        if (objA == null) {
            synchronized (iVar) {
                objA = iVar.f380944a;
                if (objA == null) {
                    objA = iVar.a();
                    iVar.f380944a = objA;
                }
            }
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.obj = Long.valueOf(j16);
        ((zc3.c) objA).f443544b.sendMessageAtFrontOfQueue(messageObtain);
    }

    @Override // xc3.j
    public String q8() {
        try {
            if (!x8.K0(f143591g)) {
                return f143591g;
            }
            if (!j1.a()) {
                return "";
            }
            sc5.f fVarC = sc5.e.c(a3.f181960a);
            int i16 = fVarC.f354797b;
            if (i16 != 0) {
                m2.e("MicroMsg.NormsgSourceImpl", "[-] Fail to get OAID, errorcode: %s", Integer.valueOf(i16));
                return "";
            }
            String str = fVarC.f354796a;
            if (str == null) {
                str = "";
            }
            f143591g = str;
            return str;
        } catch (Throwable th6) {
            m2.n("MicroMsg.NormsgSourceImpl", th6, "Fail to get OAID.", new Object[0]);
            return "";
        }
    }

    @Override // xc3.j
    public void r2(String str, MotionEvent motionEvent) {
        com.tencent.mm.normsg.l.f(str, motionEvent);
    }

    @Override // xc3.j
    public String r6(String str) {
        int length = str.length();
        StringBuilder sb6 = new StringBuilder(length);
        int i16 = 0;
        while (i16 < length) {
            int iCharAt = str.charAt(i16) ^ '\uffa7';
            i16++;
            sb6.append((char) (iCharAt ^ ((byte) (~(i16 ^ length)))));
        }
        return sb6.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xc3.j
    public byte[] ra(Intent intent) {
        String str = "MicroMsg.NormsgSourceImpl";
        try {
            if (Ba()) {
                Bundle bundle = (Bundle) d0.f(z9.f182649a, intent, o.class);
                str = str;
                if (bundle != null) {
                    byte[] byteArray = bundle.getByteArray("result");
                    str = byteArray;
                    if (byteArray != 0) {
                        return byteArray;
                    }
                }
            } else {
                m2.j("MicroMsg.NormsgSourceImpl", "get enia skip: isMainProcStandby=" + a3.f181967h, null);
                str = str;
            }
        } catch (Throwable th6) {
            m2.j(str, "get enia error: " + th6, null);
        }
        Context context = a3.f181960a;
        int i16 = NormsgDataService.f143571f;
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("a_k_i", intent);
            Bundle bundleA = HotpotService.a(context, NormsgDataService.class, 4, bundle2);
            if (bundleA != null) {
                byte[] byteArray2 = bundleA.getByteArray("result");
                if (byteArray2 != null) {
                    return byteArray2;
                }
            }
        } catch (Throwable th7) {
            m2.n("MicroMsg.NormsgDS", th7, "Fail to call m4.", new Object[0]);
        }
        return new byte[0];
    }

    @Override // xc3.j
    public String rb() {
        return com.tencent.mm.normsg.m.d();
    }

    public final ArrayList sa(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            arrayList2.add(new ol5());
        }
        for (int i17 = 0; i17 < arrayList.size(); i17++) {
            try {
                String str = (String) arrayList.get(i17);
                ol5 ol5Var = (ol5) arrayList2.get(i17);
                ol5Var.f406653d = w6.q((String) arrayList.get(i17));
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(options);
                arrayList3.add(str);
                Object obj = new Object();
                Collections.reverse(arrayList3);
                ie0.a.d(obj, arrayList3.toArray(), "com/tencent/mm/plugin/normsg/NormsgSourceImpl", "getSecSdkImageInfos", "(Ljava/util/ArrayList;)Ljava/util/ArrayList;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                ie0.a.e(obj, BitmapFactory.decodeFile((String) arrayList3.get(0), (BitmapFactory.Options) arrayList3.get(1)), "com/tencent/mm/plugin/normsg/NormsgSourceImpl", "getSecSdkImageInfos", "(Ljava/util/ArrayList;)Ljava/util/ArrayList;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                ol5Var.f406654e = Math.max(options.outHeight, 0);
                ol5Var.f406655f = Math.max(options.outWidth, 0);
                ol5Var.f406658i = (int) (System.currentTimeMillis() / 1000);
            } catch (Throwable th6) {
                m2.j("MicroMsg.NormsgSourceImpl", "get image basic info 1 failed: %s", th6.toString());
            }
        }
        try {
            ((u1) ((z1) n0.c(z1.class))).getClass();
            List listD = gc5.r0.f237424h.d(a3.f181960a.getApplicationContext(), arrayList);
            if (listD != null) {
                ArrayList arrayList4 = (ArrayList) listD;
                if (arrayList4.size() == arrayList.size()) {
                    for (int i18 = 0; i18 < arrayList.size(); i18++) {
                        LinkedList linkedList = new LinkedList();
                        if (((s2) arrayList4.get(i18)).f389768a != null) {
                            Iterator it = ((s2) arrayList4.get(i18)).f389768a.iterator();
                            while (it.hasNext()) {
                                linkedList.add(((WxQBarResult) it.next()).f237465f);
                            }
                        }
                        ((ol5) arrayList2.get(i18)).f406656g = linkedList;
                    }
                }
            }
        } catch (Throwable th7) {
            m2.j("MicroMsg.NormsgSourceImpl", "get image info 2 failed: %s", th7.toString());
        }
        try {
            ArrayList arrayListGa = ((bl4.w) ((ne0.e) n0.c(ne0.e.class))).ga(arrayList);
            if (arrayListGa.size() == arrayList.size()) {
                for (int i19 = 0; i19 < arrayList.size(); i19++) {
                    ((ol5) arrayList2.get(i19)).f406657h = (String) arrayListGa.get(i19);
                }
            }
        } catch (Throwable th8) {
            m2.j("MicroMsg.NormsgSourceImpl", "get image info 3 failed: %s", th8.toString());
        }
        try {
            ArrayList arrayListFa = ((bl4.w) ((ne0.e) n0.c(ne0.e.class))).fa(arrayList);
            if (arrayListFa.size() == arrayList.size()) {
                for (int i26 = 0; i26 < arrayList.size(); i26++) {
                    ((ol5) arrayList2.get(i26)).f406659m = (String) arrayListFa.get(i26);
                }
            }
        } catch (Throwable th9) {
            m2.j("MicroMsg.NormsgSourceImpl", "get image info 4 failed: %s", th9.toString());
        }
        return arrayList2;
    }

    @Override // xc3.j
    public void ta(String str) {
        com.tencent.mm.normsg.l.k(str);
    }

    @Override // xc3.j
    public String ue(String str) {
        return com.tencent.mm.normsg.l.a(str);
    }

    @Override // xc3.j
    public boolean uf(Object obj) {
        return com.tencent.mm.normsg.n.a(obj);
    }

    @Override // xc3.j
    public void ug() {
        try {
            f143590f.post(new h(this));
        } catch (Throwable th6) {
            m2.e("MicroMsg.NormsgSourceImpl", "start csd error: " + th6, null);
        }
    }

    @Override // xc3.j
    public boolean w1(int i16, byte[] bArr, int i17, int i18, PInt pInt, PInt pInt2, PByteArray pByteArray) {
        QValue qValue = new QValue();
        QValue qValue2 = new QValue();
        QValue qValue3 = new QValue();
        boolean zA = com.tencent.mm.normsgext.b.a(i16, bArr, i17, i18, qValue, qValue2, qValue3);
        if (zA) {
            pInt.value = ((Integer) qValue.b(0)).intValue();
            pInt2.value = ((Integer) qValue2.b(0)).intValue();
            pByteArray.value = (byte[]) qValue3.a();
        } else {
            pInt.value = 0;
            pInt2.value = 0;
            pByteArray.value = null;
        }
        return zA;
    }

    @Override // xc3.j
    public void w5(String str) {
        com.tencent.mm.normsg.l.h(str);
    }

    @Override // xc3.j
    public String wa(boolean z16) {
        return com.tencent.mm.normsg.j.p(",", z16);
    }

    @Override // xc3.j
    public String[] xh(String str) {
        DecodeQRCodeInImageSyncEvent decodeQRCodeInImageSyncEvent = new DecodeQRCodeInImageSyncEvent();
        decodeQRCodeInImageSyncEvent.f51427g.f214142a = str;
        decodeQRCodeInImageSyncEvent.e();
        u3 u3Var = decodeQRCodeInImageSyncEvent.f51428h;
        String[] strArr = u3Var.f214204a;
        if (strArr != null) {
            return strArr;
        }
        if (u3Var.f214205b) {
            return new String[]{"<timeout>"};
        }
        return null;
    }

    public String ya() {
        try {
            IPCString iPCString = (IPCString) d0.f(z9.f182649a, new IPCVoid(), t.class);
            return !TextUtils.isEmpty(iPCString.toString()) ? iPCString.toString() : "";
        } catch (Exception e16) {
            m2.e("MicroMsg.NormsgSourceImpl", "get wkrp error: %s", e16.toString());
            return "";
        }
    }

    @Override // xc3.j
    public void yb(int i16) {
        cd3.b bVar = cd3.e.f23046i;
        cd3.e eVar = cd3.c.f23042a;
        synchronized (eVar) {
            eVar.f23052f = i16;
        }
    }

    @Override // xc3.j
    public boolean z9() {
        try {
            return com.tencent.mm.normsg.j.a();
        } catch (Throwable th6) {
            m2.n("MicroMsg.NormsgSourceImpl", th6, "unexpected error.", new Object[0]);
            return false;
        }
    }
}
