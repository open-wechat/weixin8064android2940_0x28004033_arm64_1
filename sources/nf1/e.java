package nf1;

import android.media.AudioManager;
import android.provider.Settings;
import bv4.m;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import eo.e0;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import mf1.j;
import ph5.z;

/* loaded from: classes13.dex */
public final class e {
    public e(i iVar) {
    }

    public final String a() {
        boolean z16 = b().c().getRingerMode() == 2;
        boolean z17 = b().c().getRingerMode() == 2 || b().c().getRingerMode() == 1;
        if (e0.i()) {
            try {
                z17 = (Settings.System.getInt(a3.f181960a.getContentResolver(), "vibrate_in_silent") == 0 && Settings.System.getInt(a3.f181960a.getContentResolver(), "vibrate_in_normal") == 0) ? false : true;
            } catch (Settings.SettingNotFoundException | Exception unused) {
            }
        }
        if (!z16 || !z17) {
            if (z16 && !z17) {
                return "ring";
            }
            if (!z16 && z17) {
                return "vibrate";
            }
            if (!z16 && !z17) {
                return "silent";
            }
        }
        return "normal";
    }

    public final mf1.h b() {
        mf1.h hVar = d().f310834e;
        if (hVar != null) {
            return hVar;
        }
        j jVar = new j();
        m mVarC = n0.c(f.class);
        o.f(mVarC, "getService(...)");
        ((f) mVarC).f310834e = jVar;
        m mVarC2 = n0.c(f.class);
        o.f(mVarC2, "getService(...)");
        ((f) mVarC2).f310836g[0] = "music";
        return jVar;
    }

    public final int c() throws IllegalAccessException, IllegalArgumentException {
        int i16;
        AudioManager audioManager = b().c();
        o.g(audioManager, "audioManager");
        if (pf1.c.f326871c == -1) {
            try {
                i16 = Class.forName("android.media.AudioManager").getField("STREAM_BLUETOOTH_SCO").getInt(audioManager);
            } catch (Exception e16) {
                m2.e("MicroMsg.BluetoothUtil", "ClassNotFoundException  android.media.AudioManager,exception:" + e16.getMessage(), null);
                i16 = 6;
            }
            pf1.c.f326871c = i16;
        }
        return pf1.c.f326871c;
    }

    public final f d() {
        m mVarC = n0.c(f.class);
        o.f(mVarC, "getService(...)");
        return (f) mVarC;
    }

    public final boolean e(String type) {
        o.g(type, "type");
        return o.b(type, d().f310836g[0]) || o.b(d().f310836g[0], "");
    }

    public final String f() {
        mf1.h hVarB = b();
        return "mode:" + hVarB.e() + " isSpeakerphoneOn:" + hVarB.m() + " isBluetoothOn:" + hVarB.i();
    }

    public final int g(boolean z16) {
        mf1.h hVarB = b();
        boolean z17 = hVarB.j() || hVarB.f304744c;
        int i16 = z16 ? 3 : 0;
        if (z17) {
            return 0;
        }
        return i16;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(mf1.h r13, java.lang.String r14) {
        /*
            r12 = this;
            java.lang.String r0 = "audioManager"
            kotlin.jvm.internal.o.g(r13, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.o.g(r14, r0)
            java.lang.String r0 = "init audio manager from "
            java.lang.String r0 = r0.concat(r14)
            java.lang.String r1 = "MicroMsg.SubCoreAudio"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            nf1.f r0 = r12.d()
            java.lang.String[] r0 = r0.f310836g
            java.lang.Object r0 = ph5.z.J(r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r3 = ""
            boolean r3 = kotlin.jvm.internal.o.b(r0, r3)
            r4 = 0
            if (r3 == 0) goto L3c
            nf1.f r0 = r12.d()
            java.lang.String[] r0 = r0.f310836g
            r0[r4] = r14
            nf1.f r14 = r12.d()
            r14.f310834e = r13
            goto Ldc
        L3c:
            int r3 = r0.hashCode()
            r5 = 2
            java.lang.String r6 = "multitalke"
            java.lang.String r7 = "voip"
            java.lang.String r8 = "voipcs"
            java.lang.String r9 = "ipcall"
            r10 = 1
            switch(r3) {
                case -1182426107: goto L65;
                case -810977776: goto L5e;
                case 3625376: goto L57;
                case 1268443040: goto L50;
                default: goto L4f;
            }
        L4f:
            goto L6e
        L50:
            boolean r3 = r0.equals(r6)
            if (r3 == 0) goto L6e
            goto L6c
        L57:
            boolean r3 = r0.equals(r7)
            if (r3 != 0) goto L6c
            goto L6e
        L5e:
            boolean r3 = r0.equals(r8)
            if (r3 != 0) goto L6c
            goto L6e
        L65:
            boolean r3 = r0.equals(r9)
            if (r3 != 0) goto L6c
            goto L6e
        L6c:
            r3 = r5
            goto L6f
        L6e:
            r3 = r10
        L6f:
            int r11 = r14.hashCode()
            switch(r11) {
                case -1182426107: goto L8c;
                case -810977776: goto L85;
                case 3625376: goto L7e;
                case 1268443040: goto L77;
                default: goto L76;
            }
        L76:
            goto L92
        L77:
            boolean r6 = r14.equals(r6)
            if (r6 == 0) goto L92
            goto L93
        L7e:
            boolean r6 = r14.equals(r7)
            if (r6 != 0) goto L93
            goto L92
        L85:
            boolean r6 = r14.equals(r8)
            if (r6 != 0) goto L93
            goto L92
        L8c:
            boolean r6 = r14.equals(r9)
            if (r6 != 0) goto L93
        L92:
            r5 = r10
        L93:
            if (r3 <= r5) goto L9f
            nf1.f r3 = r12.d()
            java.lang.String[] r3 = r3.f310836g
            r3[r10] = r14
            r10 = r4
            goto La7
        L9f:
            nf1.f r3 = r12.d()
            java.lang.String[] r3 = r3.f310836g
            r3[r4] = r14
        La7:
            if (r10 == 0) goto Lc3
            java.lang.String r0 = "success set the audio manager is: "
            java.lang.String r14 = r0.concat(r14)
            com.tencent.mm.sdk.platformtools.m2.j(r1, r14, r2)
            java.lang.Class<nf1.f> r14 = nf1.f.class
            bv4.m r14 = bv4.n0.c(r14)
            java.lang.String r0 = "getService(...)"
            kotlin.jvm.internal.o.f(r14, r0)
            nf1.f r14 = (nf1.f) r14
            r14.f310834e = r13
            goto Ldc
        Lc3:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r3 = "current  "
            r13.<init>(r3)
            r13.append(r0)
            java.lang.String r0 = " is running a priority higher than request: "
            r13.append(r0)
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r13, r2)
        Ldc:
            df1.a.a()     // Catch: java.lang.Throwable -> Le0
            goto Le8
        Le0:
            r13 = move-exception
            java.lang.String r14 = "Fail to call tickLastForbiddenTimes()."
            java.lang.Object[] r0 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r13, r14, r0)
        Le8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nf1.e.h(mf1.h, java.lang.String):void");
    }

    public final boolean i() {
        return b().i();
    }

    public final boolean j() {
        return b().k();
    }

    public final boolean k() {
        return b().m();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(int r6) {
        /*
            r5 = this;
            pf1.a r0 = pf1.a.f326866a
            r1 = 5
            r2 = 4
            if (r6 == r1) goto L3a
            r1 = 6
            r3 = 3
            if (r6 == r1) goto L17
            r1 = 8
            if (r6 == r1) goto L13
            r1 = 9
            if (r6 == r1) goto L17
            goto L3d
        L13:
            r0.a(r3)
            goto L3d
        L17:
            nf1.e r1 = nf1.f.f310832h
            mf1.h r4 = r1.b()
            boolean r4 = r4.k()
            if (r4 == 0) goto L27
            r0.a(r3)
            goto L3d
        L27:
            mf1.h r1 = r1.b()
            boolean r1 = r1.i()
            if (r1 == 0) goto L35
            r0.a(r2)
            goto L3d
        L35:
            r1 = 2
            r0.a(r1)
            goto L3d
        L3a:
            r0.a(r2)
        L3d:
            mf1.h r0 = r5.b()
            r0.n(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nf1.e.l(int):void");
    }

    public final void m(String type) {
        o.g(type, "type");
        if (o.b(type, (String) z.J(d().f310836g))) {
            m2.j("MicroMsg.SubCoreAudio", "current do unInit audio manager and clear the queue", null);
            d().f310836g[0] = "";
            d().f310834e = null;
        }
    }
}
