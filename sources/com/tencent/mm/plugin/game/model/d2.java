package com.tencent.mm.plugin.game.model;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import vv2.c4;
import vv2.e5;

/* loaded from: classes9.dex */
public class d2 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f131828a = {103, 97, 109, 101, 99, 101, 110, 116, 101, 114, 0, 3, 22, 10, 15, -11, -45, 1, 114, 101, 100, 100, 111, 116};

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f131829b = {51, 97, 10, 0, 93, 101, 110, 115};

    /* renamed from: c, reason: collision with root package name */
    public final List f131830c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public boolean f131831d = false;

    /* renamed from: e, reason: collision with root package name */
    public final List f131832e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f131833f;

    /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public d2() throws javax.crypto.BadPaddingException, java.security.spec.InvalidKeySpecException, javax.crypto.NoSuchPaddingException, javax.crypto.IllegalBlockSizeException, java.security.NoSuchAlgorithmException, java.security.InvalidKeyException, java.security.InvalidAlgorithmParameterException {
        /*
            r12 = this;
            r12.<init>()
            r0 = 24
            byte[] r1 = new byte[r0]
            r1 = {x00c6: FILL_ARRAY_DATA , data: [103, 97, 109, 101, 99, 101, 110, 116, 101, 114, 0, 3, 22, 10, 15, -11, -45, 1, 114, 101, 100, 100, 111, 116} // fill-array
            r12.f131828a = r1
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x00d6: FILL_ARRAY_DATA , data: [51, 97, 10, 0, 93, 101, 110, 115} // fill-array
            r12.f131829b = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r12.f131830c = r1
            r1 = 0
            r12.f131831d = r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r12.f131832e = r2
            r3 = 0
            r12.f131833f = r3
            java.lang.String r4 = "game_redot"
            com.tencent.mm.sdk.platformtools.r4 r4 = com.tencent.mm.sdk.platformtools.r4.H(r4)
            if (r4 != 0) goto L33
            goto Lc4
        L33:
            java.lang.String r5 = "gamecenter.reddot.signatureConfigCount"
            int r5 = r4.n(r5, r1)
            if (r5 > 0) goto L3d
            goto Lc4
        L3d:
            r2.clear()
        L40:
            java.lang.String r6 = "MicroMsg.GameReddotMsgVerify"
            if (r1 >= r5) goto La7
            java.lang.Integer r7 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r8 = "gamecenter.reddot.signatureConfigItem_%d"
            java.lang.String r7 = java.lang.String.format(r8, r7)
            byte[] r7 = r4.j(r7)
            if (r7 != 0) goto L59
            goto L9e
        L59:
            byte[] r8 = r12.f131828a
            int r9 = r8.length
            if (r9 == r0) goto L5f
            goto L89
        L5f:
            javax.crypto.spec.DESedeKeySpec r9 = new javax.crypto.spec.DESedeKeySpec     // Catch: java.lang.Exception -> L84
            r9.<init>(r8)     // Catch: java.lang.Exception -> L84
            java.lang.String r8 = "DESede"
            javax.crypto.SecretKeyFactory r8 = javax.crypto.SecretKeyFactory.getInstance(r8)     // Catch: java.lang.Exception -> L84
            javax.crypto.SecretKey r8 = r8.generateSecret(r9)     // Catch: java.lang.Exception -> L84
            java.lang.String r9 = "DESede/CBC/PKCS5Padding"
            javax.crypto.Cipher r9 = javax.crypto.Cipher.getInstance(r9)     // Catch: java.lang.Exception -> L84
            javax.crypto.spec.IvParameterSpec r10 = new javax.crypto.spec.IvParameterSpec     // Catch: java.lang.Exception -> L84
            byte[] r11 = r12.f131829b     // Catch: java.lang.Exception -> L84
            r10.<init>(r11)     // Catch: java.lang.Exception -> L84
            r11 = 2
            r9.init(r11, r8, r10)     // Catch: java.lang.Exception -> L84
            byte[] r7 = r9.doFinal(r7)     // Catch: java.lang.Exception -> L84
            goto L8a
        L84:
            java.lang.String r7 = "gamelog.reddot, verify, decrypt, failed"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r7, r3)
        L89:
            r7 = r3
        L8a:
            if (r7 == 0) goto L9e
            int r8 = r7.length
            if (r8 != 0) goto L90
            goto L9e
        L90:
            vv2.e5 r8 = new vv2.e5     // Catch: java.io.IOException -> L99
            r8.<init>()     // Catch: java.io.IOException -> L99
            r8.parseFrom(r7)     // Catch: java.io.IOException -> L99
            goto L9f
        L99:
            java.lang.String r7 = "gamelog.reddot, verify, loadConfItem, parse conf failed"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r7, r3)
        L9e:
            r8 = r3
        L9f:
            if (r8 == 0) goto La4
            r2.add(r8)
        La4:
            int r1 = r1 + 1
            goto L40
        La7:
            int r0 = r2.size()
            if (r0 != 0) goto Lb3
            java.lang.String r0 = "gamelog.reddot, verify, loadSignatureConfig failed"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r0, r3)
            goto Lc4
        Lb3:
            int r0 = r2.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "gamelog.reddot, verify, loadSignatureConfig success, record count:%d"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r0)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.model.d2.<init>():void");
    }

    public final void a(boolean z16, e1 e1Var) {
        WeakReference weakReference = this.f131833f;
        if (weakReference == null || weakReference.get() == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameReddotMsgVerify", "gamelog.reddot, verify, delegate is null", null);
            return;
        }
        i1 i1Var = (i1) ((i2) this.f131833f.get());
        if (z16) {
            i1Var.s(e1Var);
            return;
        }
        i1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameMessageService", "gamelog.reddot, msg verify signature failed! msgId:%s", e1Var.field_gameMsgId);
        ((com.tencent.mm.plugin.game.m1) ((vt2.r1) bv4.n0.c(vt2.r1.class))).fa().d(e1Var, n1.GAME_REDDOT_EXIT_VERIFY_FAILED);
    }

    public void b(e1 e1Var, boolean z16) {
        int i16;
        if (e1Var == null) {
            return;
        }
        c4 c4VarN = com.tencent.mm.plugin.game.commlib.i.n();
        boolean z17 = false;
        int i17 = c4VarN != null ? c4VarN.f386316d : 0;
        if (i17 > 2) {
            i17 = 2;
        }
        if (i17 == 0) {
            if (z16) {
                a(true, e1Var);
                return;
            }
            return;
        }
        x0 x0Var = e1Var.J2;
        if (x0Var == null || (i16 = x0Var.f132077d) == 0) {
            if (z16) {
                a(false, e1Var);
            }
            e(e1Var, 14);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameReddotMsgVerify", "gamelog.reddot, verify, no verify info, msgId:%s", e1Var.field_gameMsgId);
            return;
        }
        List list = this.f131832e;
        if (i16 != 0) {
            int i18 = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) list;
                if (i18 >= arrayList.size()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameReddotMsgVerify", "gamelog.reddot, verify, checkSigVer failed! ver:%d, msgId:%s", Integer.valueOf(i16), e1Var.field_gameMsgId);
                    break;
                } else {
                    if (((e5) arrayList.get(i18)).f386373f == i16) {
                        z17 = true;
                        break;
                    }
                    i18++;
                }
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameReddotMsgVerify", "gamelog.reddot, verify, msg.verifyInfo.ver is 0", null);
        }
        if (z17) {
            boolean zC = c(e1Var);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameReddotMsgVerify", "gamelog.reddot, verify, checkSignature ret:%b, msgId:%s", Boolean.valueOf(zC), e1Var.field_gameMsgId);
            if (z16) {
                a(zC, e1Var);
                return;
            }
            return;
        }
        if (list != null) {
            ((ArrayList) list).clear();
        }
        c2 c2Var = new c2();
        c2Var.f131820a = e1Var;
        c2Var.f131821b = z16;
        ((ArrayList) this.f131830c).add(c2Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameReddotMsgVerify", "gamelog.reddot, verify, add msg task, msgId:%s", e1Var.field_gameMsgId);
        f();
    }

    public boolean c(e1 e1Var) {
        e5 e5Var;
        if (e1Var == null) {
            return false;
        }
        x0 x0Var = e1Var.J2;
        if (x0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameReddotMsgVerify", "gamelog.reddot, verify, no verify info, msgId:%s", e1Var.field_gameMsgId);
            return false;
        }
        if (x0Var.f132077d == 0 || x8.K0(x0Var.f132074a) || x8.K0(x0Var.f132075b) || x8.K0(x0Var.f132076c)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameReddotMsgVerify", "gamelog.reddot, verify, verify info error, msgId:%s", e1Var.field_gameMsgId);
            e(e1Var, 18);
            return false;
        }
        int i16 = x0Var.f132077d;
        String strL = null;
        if (i16 != 0) {
            int i17 = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) this.f131832e;
                if (i17 >= arrayList.size()) {
                    break;
                }
                e5Var = (e5) arrayList.get(i17);
                if (i16 == e5Var.f386373f) {
                    break;
                }
                i17++;
            }
        } else {
            e5Var = null;
        }
        if (e5Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameReddotMsgVerify", "gamelog.reddot, verify, can not find version:%d, msgId:%s", Integer.valueOf(x0Var.f132077d), e1Var.field_gameMsgId);
            e(e1Var, 19);
            return false;
        }
        Map mapC = da.c(e1Var.field_rawXML, "sysmsg", null);
        if (mapC == null || mapC.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameReddotMsgVerify", "gamelog.reddot, verify, reddot xml parse failed, msgId:%s", e1Var.field_gameMsgId);
            return false;
        }
        LinkedList linkedList = e5Var.f386371d;
        String str = e5Var.f386372e;
        String str2 = "";
        for (int i18 = 0; i18 < linkedList.size(); i18++) {
            String str3 = (String) mapC.get(".sysmsg." + ((String) linkedList.get(i18)));
            String strReplace = str3 == null ? "" : str3.replace("&lt;", "<").replace("&gt;", ">").replace("&quot;", "\"").replace("&apos;", "'").replace("&#039;", "'").replace("&#034;", "\"").replace("&amp;", "&");
            if (strReplace == null) {
                strReplace = "";
            }
            str2 = str2 + strReplace + "\n";
        }
        String str4 = String.format("%s%s\n%s\n", str2, x0Var.f132075b, x0Var.f132076c);
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(str.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            strL = x8.l(mac.doFinal(str4.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameReddotMsgVerify", "gamelog.reddot, verify, HmacSha256, failed", null);
        }
        if (w.b("GameDebugID.ForceSignatureVerifyFail")) {
            strL = "debug";
        }
        if (strL == null) {
            return false;
        }
        if (strL.equalsIgnoreCase(x0Var.f132074a)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameReddotMsgVerify", "gamelog.reddot, verify, msg verify ok! , msgId:%s", e1Var.field_gameMsgId);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameReddotMsgVerify", "gamelog.reddot, verify, msg verify failed! , msgId:%s", e1Var.field_gameMsgId);
        e(e1Var, 18);
        return false;
    }

    public void d(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameReddotMsgVerify", "gamelog.reddot, verify, reportSecurityCheck, errType:%d, desc:%s", Integer.valueOf(i16), str);
        wv2.a.c(1500, 0L, i16, str, 0);
    }

    public void e(e1 e1Var, int i16) {
        String str;
        if (e1Var == null || (str = e1Var.field_gameMsgId) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameReddotMsgVerify", "gamelog.reddot, verify, reportSecurityCheck, msgId:%s, reason:%d", str, Integer.valueOf(i16));
        wv2.a.c(1500, 0L, i16, e1Var.field_gameMsgId, 0);
    }

    public void f() {
        if (this.f131831d) {
            return;
        }
        this.f131831d = true;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameReddotMsgVerify", "gamelog.reddot, verify, requestSignatureConfig start", null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new vv2.o2();
        lVar.f66575b = new vv2.p2();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamemsgpushappsvr/getreddotsignatureconf";
        lVar.f66582i = 15000;
        lVar.f66577d = 15433;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.modelbase.c3.d(lVar.a(), new b2(this, new WeakReference(this), jCurrentTimeMillis), false);
    }
}
