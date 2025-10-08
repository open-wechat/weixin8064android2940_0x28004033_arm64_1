package com.tencent.mm.modelbase;

import android.os.Looper;
import com.tencent.mm.autogen.events.GetDisasterInfoEvent;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.protocal.MMProtocalJni;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import tq4.jh;
import tq4.kg;
import tq4.pg;
import tq4.rh;
import tq4.xf;
import wq4.ab;
import wq4.i65;
import wq4.qe6;
import wq4.yf5;

/* loaded from: classes11.dex */
public class b3 extends xf {

    /* renamed from: h, reason: collision with root package name */
    public static a3 f66489h;

    /* renamed from: i, reason: collision with root package name */
    public static final char[] f66490i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: e, reason: collision with root package name */
    public final pg f66491e;

    /* renamed from: f, reason: collision with root package name */
    public final int f66492f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f66493g;

    public b3(pg pgVar, int i16) {
        this.f66491e = pgVar;
        this.f66492f = i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v16, types: [com.tencent.mm.sdk.platformtools.q3] */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean] */
    public static byte[] c(int i16, byte[] bArr, byte[] bArr2, PInt pInt, yf5 yf5Var) {
        byte[] bArrUnpack;
        PByteArray pByteArray = new PByteArray();
        pInt.value = -1;
        PByteArray pByteArray2 = new PByteArray();
        PInt pInt2 = new PInt(0);
        PInt pInt3 = new PInt(0);
        PInt pInt4 = new PInt(255);
        try {
            bArrUnpack = MMProtocalJni.unpack(pByteArray2, bArr, bArr2, pByteArray, pInt, pInt2, pInt3, pInt4, new PInt(0), new PInt(0), new PInt(0));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemoteResp", "bufToRespNoRSA unpack ret[%b], noticeid[%d], headExtFlags[%d]", Boolean.valueOf((boolean) bArrUnpack), Integer.valueOf(pInt3.value), Integer.valueOf(pInt4.value));
            if (pInt3.value != 0) {
                GetDisasterInfoEvent getDisasterInfoEvent = new GetDisasterInfoEvent();
                getDisasterInfoEvent.f51737g.f214087a = pInt3.value;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemoteResp", "summerdiz bufToRespNoRSA publish GetDisasterInfoEvent noticeid[%d] publish[%b]", Integer.valueOf(pInt3.value), Boolean.valueOf(getDisasterInfoEvent.e()));
            }
        } catch (Exception e16) {
            e = e16;
            bArrUnpack = 0;
        }
        try {
            if (bArrUnpack == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemoteResp", "unpack failed.", null);
                return null;
            }
            int i17 = pInt.value;
            if (i17 == -13 || i17 == -102 || i17 == -3001) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemoteResp", "unpack failed. error:%d", Integer.valueOf(i17));
                return null;
            }
            bArrUnpack = -3002;
            if (i17 != -3002) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemoteResp", "wifi bufToRespNoRSA using protobuf ok jtype:%d enType:%d ", Integer.valueOf(i16), Integer.valueOf(pInt2.value));
                yf5Var.parseFrom(pByteArray2.value);
                return pByteArray2.value;
            }
            try {
                String str = new String(pByteArray2.value);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemoteResp", "bufToRespNoRSA -3002 ERR_IDCDISASTER, errStr:%s", str);
                bArrUnpack = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
                bArrUnpack.post(new z2(str));
                return null;
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemoteResp", "parse string err while MM_ERR_IDCDISASTER", null);
                return null;
            }
        } catch (Exception e17) {
            e = e17;
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RemoteResp", e, "parseFrom unbuild exception, check now!", new Object[0]);
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemoteResp", "exception:%s", c4.c(e));
            return bArrUnpack;
        }
    }

    public static String d(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder(bArr.length * 2);
        for (int i16 = 0; i16 < bArr.length; i16++) {
            char[] cArr = f66490i;
            sb6.append(cArr[(bArr[i16] & 240) >>> 4]);
            sb6.append(cArr[bArr[i16] & 15]);
        }
        return sb6.toString();
    }

    @Override // tq4.zf
    public int A5() {
        if (this.f66492f == 381) {
            return ((jh) this.f66491e).f366609a.f408685e;
        }
        return 0;
    }

    @Override // tq4.zf
    public byte[] Ah() {
        return this.f66491e.getNewRegResponse();
    }

    @Override // tq4.zf
    public String F9() {
        i65 i65Var;
        if (this.f66492f != 381 || (i65Var = ((jh) this.f66491e).f366609a.f408684d) == null) {
            return "";
        }
        String str = i65Var.f401374d;
        boolean z16 = x8.f182599a;
        return str == null ? "" : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    @Override // tq4.zf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] Hg() {
        /*
            r5 = this;
            r0 = 0
            byte[] r1 = new byte[r0]
            r2 = 126(0x7e, float:1.77E-43)
            tq4.pg r3 = r5.f66491e
            int r4 = r5.f66492f
            if (r4 == r2) goto L3a
            r2 = 252(0xfc, float:3.53E-43)
            if (r4 == r2) goto L20
            r2 = 763(0x2fb, float:1.069E-42)
            if (r4 == r2) goto L20
            r2 = 877(0x36d, float:1.229E-42)
            if (r4 == r2) goto L3a
            r2 = 701(0x2bd, float:9.82E-43)
            if (r4 == r2) goto L20
            r2 = 702(0x2be, float:9.84E-43)
            if (r4 == r2) goto L20
            goto L4c
        L20:
            r2 = r3
            tq4.kg r2 = (tq4.kg) r2
            wq4.qe6 r2 = r2.f366612a
            wq4.ab r2 = r2.f408226e
            wq4.nh5 r2 = r2.f394575g
            if (r2 == 0) goto L4c
            tq4.kg r3 = (tq4.kg) r3
            wq4.qe6 r1 = r3.f366612a
            wq4.ab r1 = r1.f408226e
            wq4.nh5 r1 = r1.f394575g
            com.tencent.mm.protobuf.g r1 = r1.f405660f
            byte[] r1 = r1.g()
            goto L4c
        L3a:
            tq4.rh r3 = (tq4.rh) r3
            wq4.mk4 r2 = r3.f366661a
            wq4.jl5 r2 = r2.f404968J
            if (r2 == 0) goto L4c
            wq4.nh5 r2 = r2.f402520d
            if (r2 == 0) goto L4c
            com.tencent.mm.protobuf.g r1 = r2.f405660f
            byte[] r1 = r1.g()
        L4c:
            r2 = 2
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r2[r0] = r3
            int r0 = r1.length
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3 = 1
            r2[r3] = r0
            java.lang.String r0 = "MicroMsg.RemoteResp"
            java.lang.String r3 = "summerauths getAutoAuthKey type[%s] key[%s]"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r3, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelbase.b3.Hg():byte[]");
    }

    @Override // tq4.zf
    public int Sa() {
        return this.f66491e.getHeadExtFlags();
    }

    @Override // tq4.zf
    public String getErrMsg() {
        return this.f66491e.getErrMsg();
    }

    @Override // tq4.zf
    public int getUin() {
        pg pgVar = this.f66491e;
        int i16 = this.f66492f;
        if (i16 != 126) {
            if (i16 != 252 && i16 != 763) {
                if (i16 != 877) {
                    if (i16 != 701 && i16 != 702) {
                        return 0;
                    }
                }
            }
            return ((kg) pgVar).f366612a.f408226e.f394572d;
        }
        return ((rh) pgVar).f366661a.f404969d;
    }

    @Override // tq4.zf
    public int hc() {
        qe6 qe6Var;
        ab abVar;
        int i16 = this.f66492f;
        if (i16 != 252 && i16 != 763 && i16 != 701 && i16 != 702) {
            return 0;
        }
        pg pgVar = this.f66491e;
        if (!(pgVar instanceof kg) || (qe6Var = ((kg) pgVar).f366612a) == null || (abVar = qe6Var.f408226e) == null) {
            return 0;
        }
        return abVar.f394589x;
    }

    @Override // tq4.zf
    public String ke() {
        i65 i65Var;
        if (this.f66492f != 381 || (i65Var = ((jh) this.f66491e).f366609a.f408684d) == null) {
            return "";
        }
        String str = i65Var.f401375e;
        boolean z16 = x8.f182599a;
        return str == null ? "" : str;
    }

    @Override // tq4.zf
    public byte[] l5() {
        return this.f66491e.getAuthResponse();
    }

    @Override // tq4.zf
    public byte[] n() {
        return this.f66493g;
    }

    @Override // tq4.zf
    public String o() {
        pg pgVar = this.f66491e;
        int i16 = this.f66492f;
        if (i16 != 126) {
            if (i16 != 252 && i16 != 763) {
                if (i16 != 877) {
                    if (i16 != 701 && i16 != 702) {
                        return "";
                    }
                }
            }
            return ((kg) pgVar).f366613b;
        }
        return ((rh) pgVar).f366661a.f404980r;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    @Override // tq4.zf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] p(int r10) {
        /*
            r9 = this;
            r0 = 0
            byte[] r1 = new byte[r0]
            r2 = 126(0x7e, float:1.77E-43)
            r3 = -1
            tq4.pg r4 = r9.f66491e
            r5 = 2
            r6 = 1
            r7 = 3
            int r8 = r9.f66492f
            if (r8 == r2) goto L55
            r2 = 252(0xfc, float:3.53E-43)
            if (r8 == r2) goto L24
            r2 = 763(0x2fb, float:1.069E-42)
            if (r8 == r2) goto L24
            r2 = 877(0x36d, float:1.229E-42)
            if (r8 == r2) goto L55
            r2 = 701(0x2bd, float:9.82E-43)
            if (r8 == r2) goto L24
            r2 = 702(0x2be, float:9.84E-43)
            if (r8 == r2) goto L24
            goto L6b
        L24:
            tq4.kg r4 = (tq4.kg) r4
            byte[] r1 = new byte[r0]
            if (r10 == r6) goto L38
            if (r10 == r5) goto L35
            if (r10 == r7) goto L32
            r4.getClass()
            goto L3a
        L32:
            byte[] r1 = r4.f366617f
            goto L3a
        L35:
            byte[] r1 = r4.f366616e
            goto L3a
        L38:
            byte[] r1 = r4.f366615d
        L3a:
            java.lang.Object[] r2 = new java.lang.Object[r5]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r10)
            r2[r0] = r4
            if (r1 != 0) goto L46
            r4 = r3
            goto L47
        L46:
            int r4 = r1.length
        L47:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r2[r6] = r4
            java.lang.String r4 = "MicroMsg.MMAuth"
            java.lang.String r8 = "summerauths getSession seesionKeyType[%s] [%s]"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r8, r2)
            goto L6b
        L55:
            tq4.rh r4 = (tq4.rh) r4
            byte[] r1 = new byte[r0]
            if (r10 == r6) goto L69
            if (r10 == r5) goto L66
            if (r10 == r7) goto L63
            r4.getClass()
            goto L6b
        L63:
            byte[] r1 = r4.f366665e
            goto L6b
        L66:
            byte[] r1 = r4.f366664d
            goto L6b
        L69:
            byte[] r1 = r4.f366663c
        L6b:
            java.lang.Object[] r2 = new java.lang.Object[r7]
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r2[r0] = r10
            if (r1 != 0) goto L76
            goto L77
        L76:
            int r3 = r1.length
        L77:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)
            r2[r6] = r10
            boolean r10 = com.tencent.mm.sdk.platformtools.x8.f182599a
            com.tencent.mm.sdk.platformtools.c4 r10 = new com.tencent.mm.sdk.platformtools.c4
            r10.<init>()
            r2[r5] = r10
            java.lang.String r10 = "MicroMsg.RemoteResp"
            java.lang.String r0 = "summerauths getSessionKey seesionKeyType[%s] [%s] [%s]"
            com.tencent.mm.sdk.platformtools.m2.j(r10, r0, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelbase.b3.p(int):byte[]");
    }

    @Override // tq4.zf
    public byte[] q() {
        byte[] bArr = new byte[0];
        pg pgVar = this.f66491e;
        int i16 = this.f66492f;
        if (i16 != 126) {
            if (i16 != 252 && i16 != 763) {
                if (i16 != 877) {
                    if (i16 != 701 && i16 != 702) {
                        return bArr;
                    }
                }
            }
            return ((kg) pgVar).f366614c;
        }
        return ((rh) pgVar).f366662b;
    }

    @Override // tq4.zf
    public void u8(byte[] bArr) {
        this.f66491e.setProfile(bArr);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:63|(8:208|65|(1:67)(1:68)|69|(1:71)|72|(1:74)(1:75)|76)(2:80|(7:82|(1:84)(1:85)|86|(1:88)|89|(1:91)(1:92)|93)(2:96|(5:98|(3:110|(1:112)(1:113)|114)(3:102|(2:104|(1:106)(1:107))(1:108)|109)|115|(1:117)(1:118)|119)))|120|121|(4:(11:148|(3:216|150|153)|155|156|220|157|(1:159)|160|210|161|(6:163|(1:169)|170|171|172|173)(1:222))(3:200|141|(1:143))|210|161|(0)(0))|154|155|156|220|157|(0)|160) */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x04c2, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0412 A[Catch: Exception -> 0x0288, TRY_LEAVE, TryCatch #8 {Exception -> 0x0288, blocks: (B:120:0x035e, B:141:0x0389, B:143:0x03cb, B:155:0x044c, B:146:0x03e9, B:148:0x0412, B:153:0x0429, B:152:0x0424, B:71:0x01ca, B:72:0x01d8, B:76:0x0212, B:75:0x0211, B:82:0x022c, B:88:0x0237, B:89:0x0245, B:93:0x027d, B:92:0x027c, B:85:0x0232, B:98:0x028e, B:100:0x0295, B:102:0x029a, B:106:0x02da, B:109:0x02f4, B:115:0x0336, B:119:0x0354, B:118:0x0353, B:107:0x02e8, B:108:0x02ee, B:110:0x0313, B:112:0x0316, B:114:0x0331, B:113:0x0324, B:150:0x0419), top: B:213:0x016f, inners: #0, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0463 A[Catch: Exception -> 0x04c2, TRY_LEAVE, TryCatch #12 {Exception -> 0x04c2, blocks: (B:157:0x0459, B:159:0x0463), top: B:220:0x0459 }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x046e A[Catch: Exception -> 0x04bd, TryCatch #6 {Exception -> 0x04bd, blocks: (B:161:0x046a, B:163:0x046e, B:170:0x049f, B:167:0x0481, B:169:0x0487), top: B:210:0x046a }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0419 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:222:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v35, types: [com.tencent.mm.pointers.PInt] */
    @Override // tq4.zf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean yc(int r48, byte[] r49, byte[] r50, long r51) {
        /*
            Method dump skipped, instructions count: 1351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelbase.b3.yc(int, byte[], byte[], long):boolean");
    }

    @Override // tq4.zf
    public int z7() {
        return this.f66491e.getRetCode();
    }
}
