package com.tencent.wechat.aff.ext_device;

import bv4.n0;
import com.tencent.mm.autogen.events.MsgSynchronizeStartEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import dl.yj;
import em.k;
import ho.l;
import iw1.d0;
import iw1.e0;
import nt0.n8;
import nt0.w1;
import q53.i;
import rg0.j1;

/* loaded from: classes7.dex */
class ZIDL_J9_A7t6S1B extends ZidlBaseBridge {

    /* renamed from: a, reason: collision with root package name */
    public a f202749a;

    public boolean ZIDL_A() {
        ((wk4.a) this.f202749a).getClass();
        return (ho.b.s().getInt("notification.status.webonline.push.open", 0) & 8192) != 0;
    }

    public void ZIDL_B(boolean z16) {
        ((wk4.a) this.f202749a).getClass();
        int iP = w1.p();
        int i16 = z16 ? iP | 8192 : iP & (-8193);
        l.p(i16);
        n8.b().q().w(40, Integer.valueOf(i16));
    }

    public void ZIDL_C(int i16, String str) {
        ((wk4.a) this.f202749a).getClass();
        ((em.a) ((k) n0.c(k.class))).Ca(a3.f181960a, 4, i16, str);
    }

    public void ZIDL_D() {
        ((wk4.a) this.f202749a).getClass();
        j1.d().g(new i(n8.b().y()));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String ZIDL_E(int r11) throws java.lang.Throwable {
        /*
            r10 = this;
            com.tencent.wechat.aff.ext_device.a r0 = r10.f202749a
            wk4.a r0 = (wk4.a) r0
            r0.getClass()
            java.lang.String r0 = "AffExtDeviceNativeUtilImpl"
            java.lang.String r1 = ""
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = 0
            r4 = 0
            nt0.e r5 = nt0.n8.b()     // Catch: java.lang.Throwable -> L7e java.lang.Exception -> L80
            com.tencent.mm.storage.o7 r5 = r5.s()     // Catch: java.lang.Throwable -> L7e java.lang.Exception -> L80
            ht4.e0 r6 = no.a.K1     // Catch: java.lang.Throwable -> L7e java.lang.Exception -> L80
            com.tencent.mm.storage.q3 r5 = (com.tencent.mm.storage.q3) r5     // Catch: java.lang.Throwable -> L7e java.lang.Exception -> L80
            r6 = 1
            android.database.Cursor r5 = r5.A(r6, r4, r4, r6)     // Catch: java.lang.Throwable -> L7e java.lang.Exception -> L80
            if (r5 == 0) goto L52
            int r6 = r5.getCount()     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L7b
            if (r6 >= r11) goto L2f
            int r11 = r5.getCount()     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L7b
        L2f:
            java.lang.String r6 = "username"
            int r6 = r5.getColumnIndex(r6)     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L7b
            r7 = r3
        L37:
            if (r7 >= r11) goto L52
            boolean r8 = r5.moveToPosition(r7)     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L7b
            if (r8 == 0) goto L4f
            java.lang.String r8 = r5.getString(r6)     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L7b
            r2.append(r8)     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L7b
            int r8 = r11 + (-1)
            if (r7 >= r8) goto L4f
            java.lang.String r8 = ","
            r2.append(r8)     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L7b
        L4f:
            int r7 = r7 + 1
            goto L37
        L52:
            java.lang.String r11 = r2.toString()     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L7b
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.o.f(r11, r2)     // Catch: java.lang.Throwable -> L79 java.lang.Exception -> L7b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L79
            r1.<init>()     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L79
            java.lang.String r2 = "get session list: "
            r1.append(r2)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L79
            r1.append(r11)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L79
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L79
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r4)     // Catch: java.lang.Exception -> L76 java.lang.Throwable -> L79
            if (r5 == 0) goto L90
            r5.close()
            goto L90
        L76:
            r1 = move-exception
            r4 = r5
            goto L84
        L79:
            r11 = move-exception
            goto L92
        L7b:
            r11 = move-exception
            r4 = r5
            goto L81
        L7e:
            r11 = move-exception
            goto L91
        L80:
            r11 = move-exception
        L81:
            r9 = r1
            r1 = r11
            r11 = r9
        L84:
            java.lang.String r2 = "get session list error."
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L7e
            com.tencent.mm.sdk.platformtools.m2.n(r0, r1, r2, r3)     // Catch: java.lang.Throwable -> L7e
            if (r4 == 0) goto L90
            r4.close()
        L90:
            return r11
        L91:
            r5 = r4
        L92:
            if (r5 == 0) goto L97
            r5.close()
        L97:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.wechat.aff.ext_device.ZIDL_J9_A7t6S1B.ZIDL_E(int):java.lang.String");
    }

    public void ZIDL_F(int i16, boolean z16, int i17, byte[] bArr, String str) {
        ((wk4.a) this.f202749a).getClass();
        if (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_device_to_device_msg_sync, 1) == 1) {
            MsgSynchronizeStartEvent msgSynchronizeStartEvent = new MsgSynchronizeStartEvent();
            yj yjVar = msgSynchronizeStartEvent.f51847g;
            yjVar.f214649a = bArr;
            yjVar.f214650b = i16;
            yjVar.f214651c = !z16;
            yjVar.f214652d = str;
            msgSynchronizeStartEvent.e();
        }
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        this.f202749a = (a) obj;
    }
}
