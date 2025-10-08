package i61;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes8.dex */
public class j1 {

    /* renamed from: e, reason: collision with root package name */
    public static j1 f267224e;

    /* renamed from: c, reason: collision with root package name */
    public cb1.w0 f267227c;

    /* renamed from: a, reason: collision with root package name */
    public p5 f267225a = null;

    /* renamed from: b, reason: collision with root package name */
    public int f267226b = 2;

    /* renamed from: d, reason: collision with root package name */
    public boolean f267228d = false;

    public static j1 b() {
        synchronized (j1.class) {
            if (f267224e == null) {
                f267224e = new j1();
            }
        }
        return f267224e;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(boolean r11, boolean r12) {
        /*
            r10 = this;
            java.lang.String r0 = "MicroMsg.OpenVoice.OpenVoiceCapsuleBarBlinkManager"
            java.lang.String r1 = "_show"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            com.tencent.mm.plugin.appbrand.page.p5 r1 = r10.f267225a     // Catch: java.lang.Exception -> La3
            if (r1 == 0) goto La2
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r1 = r1.getRuntime()     // Catch: java.lang.Exception -> La3
            if (r1 != 0) goto L14
            goto La2
        L14:
            com.tencent.mm.plugin.appbrand.page.p5 r1 = r10.f267225a     // Catch: java.lang.Exception -> La3
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r1 = r1.getRuntime()     // Catch: java.lang.Exception -> La3
            cb1.f r1 = cb1.c.a(r1)     // Catch: java.lang.Exception -> La3
            r3 = 3
            r4 = 2
            r5 = 0
            r6 = 1
            if (r11 == 0) goto L4a
            if (r12 != 0) goto L36
            int r7 = r1.k()     // Catch: java.lang.Exception -> La3
            if (r7 != r3) goto L36
            java.lang.String r7 = "showing camera CapsuleBar"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r7, r2)     // Catch: java.lang.Exception -> La3
            r10.f267228d = r5     // Catch: java.lang.Exception -> La3
            r7 = r12
            r8 = r6
            goto L4c
        L36:
            cb1.w0 r7 = r10.f267227c     // Catch: java.lang.Exception -> La3
            if (r7 == 0) goto L4a
            int r7 = r1.k()     // Catch: java.lang.Exception -> La3
            if (r7 != r4) goto L4a
            java.lang.String r7 = "showing voice CapsuleBar"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r7, r2)     // Catch: java.lang.Exception -> La3
            r10.f267228d = r6     // Catch: java.lang.Exception -> La3
            r8 = r5
            r7 = r6
            goto L4c
        L4a:
            r7 = r12
            r8 = r5
        L4c:
            cb1.w0 r9 = r10.f267227c     // Catch: java.lang.Exception -> La3
            if (r9 == 0) goto L55
            r9.dismiss()     // Catch: java.lang.Exception -> La3
            r10.f267227c = r2     // Catch: java.lang.Exception -> La3
        L55:
            if (r11 == 0) goto Lb9
            if (r7 != 0) goto L67
            int r11 = r1.k()     // Catch: java.lang.Exception -> La3
            if (r11 == r3) goto L67
            if (r8 == 0) goto L67
            java.lang.String r11 = "force show voice CapsuleBar"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r11, r2)     // Catch: java.lang.Exception -> La3
            r7 = r6
        L67:
            if (r7 != 0) goto L6e
            boolean r11 = r10.f267228d     // Catch: java.lang.Exception -> La3
            if (r11 == 0) goto L6e
            r7 = r6
        L6e:
            if (r7 != 0) goto L75
            int r11 = r10.f267226b     // Catch: java.lang.Exception -> La3
            if (r11 != r4) goto L75
            r7 = r5
        L75:
            java.lang.String r11 = "isVoiceRecord:%b, showVoice:%b"
            java.lang.Object[] r1 = new java.lang.Object[r4]     // Catch: java.lang.Exception -> La3
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r12)     // Catch: java.lang.Exception -> La3
            r1[r5] = r12     // Catch: java.lang.Exception -> La3
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r7)     // Catch: java.lang.Exception -> La3
            r1[r6] = r12     // Catch: java.lang.Exception -> La3
            com.tencent.mm.sdk.platformtools.m2.j(r0, r11, r1)     // Catch: java.lang.Exception -> La3
            com.tencent.mm.plugin.appbrand.page.p5 r11 = r10.f267225a     // Catch: java.lang.Exception -> La3
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r11 = r11.getRuntime()     // Catch: java.lang.Exception -> La3
            cb1.f r11 = cb1.c.a(r11)     // Catch: java.lang.Exception -> La3
            if (r7 == 0) goto L97
            cb1.d r12 = cb1.d.VOICE     // Catch: java.lang.Exception -> La3
            goto L99
        L97:
            cb1.d r12 = cb1.d.CAMERA     // Catch: java.lang.Exception -> La3
        L99:
            cb1.w0 r11 = r11.i(r12)     // Catch: java.lang.Exception -> La3
            r10.f267227c = r11     // Catch: java.lang.Exception -> La3
            r10.f267228d = r7     // Catch: java.lang.Exception -> La3
            goto Lb9
        La2:
            return
        La3:
            r11 = move-exception
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r1 = "_show error:"
            r12.<init>(r1)
            java.lang.String r11 = r11.toString()
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r11, r2)
        Lb9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i61.j1.a(boolean, boolean):void");
    }

    public void c() {
        m2.j("MicroMsg.OpenVoice.OpenVoiceCapsuleBarBlinkManager", "hideCapsuleBar", null);
        if (!x3.e()) {
            x3.h(new i1(this));
            return;
        }
        m2.j("MicroMsg.OpenVoice.OpenVoiceCapsuleBarBlinkManager", "_hide", null);
        this.f267228d = false;
        cb1.w0 w0Var = this.f267227c;
        if (w0Var != null) {
            w0Var.dismiss();
            this.f267227c = null;
        }
        this.f267225a = null;
        this.f267226b = 2;
    }

    public void d(boolean z16) {
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(z16);
        objArr[1] = Boolean.valueOf(this.f267226b == 2);
        m2.j("MicroMsg.OpenVoice.OpenVoiceCapsuleBarBlinkManager", "showCapsuleBar recording:%b, isAudioRecordOnly:%b", objArr);
        boolean z17 = this.f267226b == 2;
        m2.j("MicroMsg.OpenVoice.OpenVoiceCapsuleBarBlinkManager", "showCapsuleBar", null);
        if (x3.e()) {
            a(z16, z17);
        } else {
            x3.h(new h1(this, z16, z17));
        }
    }
}
