package com.tencent.mm.plugin.crashfix.patch.phonestateoverflow;

import android.telephony.PhoneStateListener;

/* loaded from: classes11.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f91250d;

    /* renamed from: e */
    public final /* synthetic */ PhoneStateListener f91251e;

    /* renamed from: f */
    public final /* synthetic */ String f91252f;

    /* renamed from: g */
    public final /* synthetic */ PhoneStateOverflow$1 f91253g;

    public a(PhoneStateOverflow$1 phoneStateOverflow$1, int i16, PhoneStateListener phoneStateListener, String str) {
        this.f91253g = phoneStateOverflow$1;
        this.f91250d = i16;
        this.f91251e = phoneStateListener;
        this.f91252f = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x013f, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0145, code lost:
    
        if (r3 != false) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0147, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PhoneStateOverflow", "create inner:  event id = %d", java.lang.Integer.valueOf(r0));
        r3 = new com.tencent.mm.plugin.crashfix.patch.phonestateoverflow.b(r2, null);
        r3.f91254a = r0;
        r3.f91255b = new com.tencent.mm.plugin.crashfix.patch.phonestateoverflow.c(r2, r3);
        ((java.util.ArrayList) r2.f91261b).add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x016b, code lost:
    
        r4 = (android.telephony.TelephonyManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("phone");
        r3 = r3.f91255b;
        r5 = new java.util.ArrayList();
        r6 = je0.c.f279565a;
        r5.add(java.lang.Integer.valueOf(r0));
        r5.add(r3);
        java.util.Collections.reverse(r5);
        ie0.a.d(r4, r5.toArray(), "com/tencent/mm/plugin/crashfix/patch/phonestateoverflow/PhoneStateOverflow", "initInnerListener", "(I)V", "android/telephony/TelephonyManager_EXEC_", "listen", "(Landroid/telephony/PhoneStateListener;I)V");
        r4.listen((android.telephony.PhoneStateListener) r5.get(0), ((java.lang.Integer) r5.get(1)).intValue());
        ie0.a.f(r4, "com/tencent/mm/plugin/crashfix/patch/phonestateoverflow/PhoneStateOverflow", "initInnerListener", "(I)V", "android/telephony/TelephonyManager_EXEC_", "listen", "(Landroid/telephony/PhoneStateListener;I)V");
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01c3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01c4, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.PhoneStateOverflow", r0, "listen error", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0126, code lost:
    
        monitor-enter(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0127, code lost:
    
        r3 = ((java.util.ArrayList) r2.f91260a).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0133, code lost:
    
        if (r3.hasNext() == false) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0135, code lost:
    
        r4 = ((com.tencent.mm.plugin.crashfix.patch.phonestateoverflow.d) r3.next()).f91258a;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.crashfix.patch.phonestateoverflow.a.run():void");
    }
}
