package nf1;

import android.content.Context;
import android.os.SystemClock;
import bv4.w;
import com.tencent.mm.autogen.mmdata.rpt.AudioDeviceInfoKvReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import mf1.j;

@cv4.b
/* loaded from: classes13.dex */
public final class f extends w {

    /* renamed from: h */
    public static final e f310832h = new e(null);

    /* renamed from: d */
    public final cf1.a f310833d = new cf1.a();

    /* renamed from: e */
    public mf1.h f310834e = new j();

    /* renamed from: f */
    public String f310835f = "music";

    /* renamed from: g */
    public final String[] f310836g;

    public f() {
        String[] strArr = new String[2];
        for (int i16 = 0; i16 < 2; i16++) {
            strArr[i16] = "";
        }
        this.f310836g = strArr;
    }

    public static final mf1.h aa() {
        return f310832h.b();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final mf1.h da(java.lang.String r3) {
        /*
            nf1.e r0 = nf1.f.f310832h
            java.lang.String r1 = "type"
            kotlin.jvm.internal.o.g(r3, r1)
            nf1.f r1 = r0.d()
            java.lang.String r1 = r1.f310835f
            boolean r1 = kotlin.jvm.internal.o.b(r1, r3)
            if (r1 == 0) goto L19
            mf1.h r3 = r0.b()
            goto L65
        L19:
            int r1 = r3.hashCode()
            switch(r1) {
                case -1182426107: goto L44;
                case -810977776: goto L34;
                case 3625376: goto L2a;
                case 1268443040: goto L21;
                default: goto L20;
            }
        L20:
            goto L53
        L21:
            java.lang.String r1 = "multitalke"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L4d
            goto L53
        L2a:
            java.lang.String r1 = "voip"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L3e
            goto L53
        L34:
            java.lang.String r1 = "voipcs"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L3e
            goto L53
        L3e:
            mf1.o r1 = new mf1.o
            r1.<init>()
            goto L58
        L44:
            java.lang.String r1 = "ipcall"
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L4d
            goto L53
        L4d:
            mf1.i r1 = new mf1.i
            r1.<init>()
            goto L58
        L53:
            mf1.j r1 = new mf1.j
            r1.<init>()
        L58:
            nf1.f r2 = r0.d()
            r2.f310834e = r1
            nf1.f r0 = r0.d()
            r0.f310835f = r3
            r3 = r1
        L65:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: nf1.f.da(java.lang.String):mf1.h");
    }

    public static final int fa() {
        return f310832h.b().e();
    }

    public static final int ga(int i16) {
        return f310832h.b().g(i16);
    }

    public static final boolean ma() {
        return f310832h.i();
    }

    public static final boolean sa() {
        return f310832h.j();
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        o.g(context, "context");
        super.onAccountInitialized(context);
        m2.j("MicroMsg.SubCoreAudio", "onAccountPostReset", null);
        this.f310833d.registerBroadcasts();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        o.g(context, "context");
        super.onAccountReleased(context);
        m2.j("MicroMsg.SubCoreAudio", "onAccountRelease", null);
        int i16 = pf1.a.f326868c;
        int i17 = pf1.a.f326868c;
        if (i17 == -1) {
            pf1.a.f326868c = i16;
            boolean z16 = x8.f182599a;
            pf1.a.f326867b = SystemClock.elapsedRealtime();
        } else {
            AudioDeviceInfoKvReportStruct audioDeviceInfoKvReportStruct = new AudioDeviceInfoKvReportStruct();
            audioDeviceInfoKvReportStruct.f52644d = i17;
            long j16 = pf1.a.f326867b;
            boolean z17 = x8.f182599a;
            audioDeviceInfoKvReportStruct.f52645e = (SystemClock.elapsedRealtime() - j16) / 1000;
            audioDeviceInfoKvReportStruct.k();
            pf1.a.f326868c = i16;
            boolean z18 = x8.f182599a;
            pf1.a.f326867b = SystemClock.elapsedRealtime();
        }
        this.f310833d.unRegisterBroadcasts();
    }
}
