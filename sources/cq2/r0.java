package cq2;

import android.os.Looper;
import android.text.TextUtils;
import com.tencent.mm.autogen.events.GenFingerPrintRsaKeyEvent;
import com.tencent.mm.plugin.fingerprint.FingerPrintAuth;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import dl.bf;

/* loaded from: classes10.dex */
public class r0 extends com.tencent.mm.sdk.event.n implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public GenFingerPrintRsaKeyEvent f205353d;

    /* renamed from: e, reason: collision with root package name */
    public int f205354e;

    /* renamed from: f, reason: collision with root package name */
    public String f205355f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f205356g;

    /* renamed from: h, reason: collision with root package name */
    public final q3 f205357h;

    public r0() {
        super(0);
        this.f205354e = 0;
        this.f205355f = "";
        this.f205356g = false;
        this.f205357h = new q3(Looper.getMainLooper());
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    @Override // com.tencent.mm.sdk.event.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean callback(com.tencent.mm.sdk.event.IEvent r7) {
        /*
            r6 = this;
            com.tencent.mm.autogen.events.GenFingerPrintRsaKeyEvent r7 = (com.tencent.mm.autogen.events.GenFingerPrintRsaKeyEvent) r7
            boolean r0 = rg0.j1.a()
            r1 = 0
            java.lang.String r2 = "MicroMsg.GenFingerPrintRsaKeyEventListener"
            r3 = 0
            if (r0 != 0) goto L13
            java.lang.String r7 = "GenFingerPrintRsaKeyEventListener account is not ready"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r7, r3)
            goto Lc8
        L13:
            java.lang.String r0 = "GenFingerPrintRsaKeyEventListener callback"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            r6.f205356g = r1
            boolean r0 = r7 instanceof com.tencent.mm.autogen.events.GenFingerPrintRsaKeyEvent
            if (r0 == 0) goto Lc8
            boolean r0 = cq2.n0.c()
            r4 = 1
            if (r0 != 0) goto L4d
            java.lang.String r7 = "device is not support FingerPrintAuth"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r7, r3)
            dl.bf r7 = new dl.bf
            r7.<init>()
            r7.f212416a = r1
            com.tencent.mm.autogen.events.GenFingerPrintRsaKeyEvent r0 = r6.f205353d
            r0.f51720h = r7
            r6.f205356g = r4
            java.lang.String r7 = "doCallback()"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r7, r3)
            com.tencent.mm.autogen.events.GenFingerPrintRsaKeyEvent r7 = r6.f205353d
            java.lang.Runnable r7 = r7.f181874d
            if (r7 == 0) goto L45
            r7.run()
        L45:
            boolean r7 = r6.f205356g
            if (r7 == 0) goto Lc7
            r6.f205353d = r3
            goto Lc7
        L4d:
            r6.f205353d = r7
            rg0.j1.i()
            rg0.y r7 = rg0.j1.n()
            com.tencent.mm.modelbase.s1 r7 = r7.f345592b
            r0 = 385(0x181, float:5.4E-43)
            r7.a(r0, r6)
            com.tencent.mm.autogen.events.GenFingerPrintRsaKeyEvent r7 = r6.f205353d
            dl.af r7 = r7.f51719g
            boolean r0 = r7.f212311a
            int r5 = r7.f212312b
            r6.f205354e = r5
            java.lang.String r7 = r7.f212313c
            r6.f205355f = r7
            if (r0 != 0) goto La2
            java.lang.String r7 = cq2.n0.b()
            java.lang.String r0 = vn.w0.k()
            android.content.Context r5 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r5 = cq2.n0.a(r5)
            java.lang.String r7 = com.tencent.mm.plugin.fingerprint.FingerPrintAuth.getRsaKey(r5, r7, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto L9c
            java.lang.String r0 = "FingerPrintAuth.getRsaKey() success!"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r3)
            eq2.e r0 = new eq2.e
            r0.<init>(r7)
            rg0.j1.i()
            rg0.y r7 = rg0.j1.n()
            com.tencent.mm.modelbase.s1 r7 = r7.f345592b
            r7.g(r0)
            goto La8
        L9c:
            java.lang.String r7 = "FingerPrintAuth.getRsaKey() return null"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r7, r3)
            goto La7
        La2:
            java.lang.String r7 = "FingerPrintAuth should gen rsa key!"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r7, r3)
        La7:
            r1 = r4
        La8:
            if (r1 == 0) goto Lc7
            java.lang.String r7 = "FingerPrintAuth begin asyc gen rsa key!"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r7, r3)
            cq2.c2 r7 = new cq2.c2
            cq2.q0 r0 = new cq2.q0
            r0.<init>(r6, r3)
            r7.<init>(r0)
            cq2.a2 r0 = new cq2.a2
            r0.<init>(r7)
            java.lang.Class<cq2.c2> r7 = cq2.c2.class
            java.lang.String r7 = r7.getName()
            ot4.d.b(r0, r7)
        Lc7:
            r1 = r4
        Lc8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cq2.r0.callback(com.tencent.mm.sdk.event.IEvent):boolean");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof eq2.e) {
            bf bfVar = new bf();
            bfVar.f212416a = false;
            m2.j("MicroMsg.GenFingerPrintRsaKeyEventListener", "NetSceneTenpayGetOpenTouchCert doscene return errcode " + i17 + " errmsg" + str, null);
            if (i16 == 0 && i17 == 0) {
                m2.j("MicroMsg.GenFingerPrintRsaKeyEventListener", "NetSceneTenpayGetOpenTouchCert doscene is success", null);
                eq2.e eVar = (eq2.e) n1Var;
                String str2 = eVar.f223115d;
                String str3 = eVar.f223116e;
                String strB = n0.b();
                String strK = vn.w0.k();
                String strA = com.tencent.mm.wallet_core.model.f1.a();
                if (TextUtils.isEmpty(FingerPrintAuth.genOpenFPEncrypt(n0.a(a3.f181960a), strB, strK, String.valueOf(this.f205354e), strA, "", str2, str3, vn.w0.m()))) {
                    m2.e("MicroMsg.GenFingerPrintRsaKeyEventListener", "FingerPrintAuth.genOpenFPEncrypt failed!", null);
                } else {
                    m2.e("MicroMsg.GenFingerPrintRsaKeyEventListener", "FingerPrintAuth.genOpenFPEncrypt success!", null);
                    bfVar.f212416a = true;
                }
                String strGenPayFPEncrypt = FingerPrintAuth.genPayFPEncrypt(n0.a(a3.f181960a), strB, strK, String.valueOf(this.f205354e), strA, this.f205355f, vn.w0.m());
                String strGenOpenFPSign = FingerPrintAuth.genOpenFPSign(n0.a(a3.f181960a), n0.b(), vn.w0.k(), strGenPayFPEncrypt);
                bfVar.f212417b = strGenPayFPEncrypt;
                bfVar.f212418c = strGenOpenFPSign;
            } else {
                m2.e("MicroMsg.GenFingerPrintRsaKeyEventListener", "NetSceneTenpayGetOpenTouchCert doscene is fail", null);
            }
            rg0.j1.i();
            rg0.j1.n().f345592b.s(385, this);
            this.f205353d.f51720h = bfVar;
            this.f205356g = true;
            m2.e("MicroMsg.GenFingerPrintRsaKeyEventListener", "doCallback()", null);
            Runnable runnable = this.f205353d.f181874d;
            if (runnable != null) {
                runnable.run();
            }
            if (this.f205356g) {
                this.f205353d = null;
            }
        }
    }
}
