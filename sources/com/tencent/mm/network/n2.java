package com.tencent.mm.network;

import android.os.RemoteException;
import com.tencent.mars.Mars;
import com.tencent.mars.stn.StnLogic;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import tq4.zf;
import wq4.hu;

/* loaded from: classes11.dex */
public final class n2 {

    /* renamed from: a */
    public final int f67974a;

    /* renamed from: b */
    public final m2[] f67975b;

    public n2() {
        int iMax = nl.k.f312579v1.h() ? Math.max(150, 200) : 150;
        this.f67974a = iMax;
        this.f67975b = new m2[iMax];
    }

    public static Map k(StnLogic.Task task, int i16, String str) {
        HashMap map = new HashMap();
        if (i16 != 2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetTaskAdapter", "no pay business tag, cgiUrl: %s, cgiId: %d", str, Long.valueOf(task.cgiID));
            return map;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetTaskAdapter", "marked as pay cgi, cgiUrl: %s, cgiId: %d", str, Long.valueOf(task.cgiID));
        map.put("business_type", "pay");
        map.put("task_id", String.valueOf(task.taskID));
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x0197 A[Catch: all -> 0x019f, TryCatch #6 {, blocks: (B:101:0x000d, B:103:0x0014, B:105:0x0016, B:107:0x001b, B:108:0x001f, B:112:0x0032, B:114:0x003e, B:118:0x0046, B:178:0x0159, B:183:0x0197, B:184:0x019d, B:181:0x0178, B:119:0x0055, B:121:0x0059, B:126:0x0073, B:129:0x007b, B:131:0x007f, B:132:0x009b, B:135:0x00a2, B:137:0x00ab, B:138:0x00ad, B:155:0x00ce, B:157:0x00d8, B:159:0x00dc, B:160:0x0101, B:162:0x0109, B:164:0x0111, B:167:0x012b, B:168:0x0132, B:149:0x00c1, B:150:0x00c3, B:152:0x00c6, B:153:0x00ca, B:154:0x00cc, B:171:0x013b), top: B:189:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(int r23, java.lang.Object r24, byte[] r25, int[] r26, int[] r27, int r28, int[] r29) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.network.n2.a(int, java.lang.Object, byte[], int[], int[], int, int[]):int");
    }

    public void b(int i16, int i17, String str) {
        int i18;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetTaskAdapter", "clearTaskAndCallback errType=" + i16 + ", errCode=" + i17 + ", errMsg=" + str, null);
        StnLogic.clearTask();
        m2[] m2VarArr = new m2[this.f67974a];
        synchronized (this.f67975b) {
            for (int i19 = 0; i19 < this.f67974a; i19++) {
                m2[] m2VarArr2 = this.f67975b;
                m2VarArr[i19] = m2VarArr2[i19];
                m2VarArr2[i19] = null;
            }
        }
        int i26 = 0;
        while (i26 < this.f67974a) {
            m2 m2Var = m2VarArr[i26];
            if (m2Var != null) {
                try {
                    zf respObj = m2Var.f67957g.getRespObj();
                    int type = m2VarArr[i26].f67957g.getType();
                    int iZ7 = respObj.z7();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetTaskAdapter", "mmcgi clearTaskAndCallback outQueue: netId:%d hash:%d type:%d", Integer.valueOf(i26), Integer.valueOf(type), Integer.valueOf(m2VarArr[i26].f67957g.c2()));
                    m2 m2Var2 = m2VarArr[i26];
                    boolean z16 = x8.f182599a;
                    m2Var2.f67970t = System.currentTimeMillis();
                    m2VarArr[i26].f67957g.t9(c(m2Var2));
                    m2 m2Var3 = m2VarArr[i26];
                    i18 = i26;
                    try {
                        m2Var3.f67958h.F3(i26, i16, i17, str, m2Var3.f67957g, null, type, iZ7);
                    } catch (Exception e16) {
                        e = e16;
                        boolean z17 = x8.f182599a;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMNativeNetTaskAdapter", "exception:%s", c4.c(e));
                        i26 = i18 + 1;
                    }
                } catch (Exception e17) {
                    e = e17;
                    i18 = i26;
                }
            } else {
                i18 = i26;
            }
            i26 = i18 + 1;
        }
    }

    public final Map c(m2 m2Var) {
        HashMap map = new HashMap();
        map.put("startTaskBegin", String.valueOf(m2Var.f67962l));
        map.put("marsStartTaskBegin", String.valueOf(m2Var.f67963m));
        map.put("startTaskEnd", String.valueOf(m2Var.f67964n));
        map.put("req2BufBegin", String.valueOf(m2Var.f67965o));
        map.put("req2BufEnd", String.valueOf(m2Var.f67966p));
        map.put("buf2RespBegin", String.valueOf(m2Var.f67967q));
        map.put("buf2RespEnd", String.valueOf(m2Var.f67968r));
        map.put("onTaskEndBegin", String.valueOf(m2Var.f67969s));
        map.put("onTaskEndEnd", String.valueOf(m2Var.f67970t));
        return map;
    }

    public int d(int i16) {
        synchronized (this.f67975b) {
            int iF = f(i16);
            if (-1 == iF) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMNativeNetTaskAdapter", "-1 == index", null);
                return 0;
            }
            try {
                return this.f67975b[iF].f67955e;
            } catch (Exception e16) {
                boolean z16 = x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMNativeNetTaskAdapter", "exception:%s", c4.c(e16));
                return 0;
            }
        }
    }

    public final boolean e() {
        m2 m2Var;
        int type;
        synchronized (this.f67975b) {
            for (int i16 = 0; i16 < this.f67974a; i16++) {
                try {
                    m2Var = this.f67975b[i16];
                } catch (RemoteException e16) {
                    this.f67975b[i16] = null;
                    boolean z16 = x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMNativeNetTaskAdapter", "exception:%s, remove index:%d", c4.c(e16), Integer.valueOf(i16));
                }
                if (m2Var != null && (252 == (type = m2Var.f67957g.getType()) || 701 == type || 702 == type || 763 == type || 3941 == type)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMNativeNetTaskAdapter", "hasAuthCmd Auth inQueue: netid=" + i16 + " type=" + type, null);
                    return true;
                }
            }
            return false;
        }
    }

    public final int f(int i16) {
        int i17;
        m2 m2Var;
        int i18 = 0;
        while (true) {
            i17 = this.f67974a;
            if (i18 >= i17 || ((m2Var = this.f67975b[i18]) != null && i16 == m2Var.f67961k)) {
                break;
            }
            i18++;
        }
        if (i17 <= i18) {
            return -1;
        }
        return i18;
    }

    public void finalize() throws Throwable {
        i();
        super.finalize();
    }

    public void g(hu huVar, StnLogic.CgiProfile cgiProfile) {
        huVar.f401048q = cgiProfile.taskStartTime;
        huVar.f401053v = cgiProfile.startTaskTick;
        huVar.f401054w = cgiProfile.startTaskTS;
        huVar.f401055x = cgiProfile.endTaskTick;
        huVar.f401038d = cgiProfile.startConnectTime;
        huVar.f401039e = cgiProfile.connectSuccessfulTime;
        huVar.f401040f = cgiProfile.startHandshakeTime;
        huVar.f401041g = cgiProfile.handshakeSuccessfulTime;
        huVar.f401042h = cgiProfile.startSendPacketTime;
        huVar.f401043i = cgiProfile.sendPacketFinishedTime;
        huVar.f401044m = cgiProfile.startReadPacketTime;
        huVar.f401045n = cgiProfile.readPacketFinishedTime;
        huVar.f401046o = cgiProfile.startDecodePacketTime;
        huVar.f401047p = cgiProfile.decodePacketFinishedTime;
        huVar.f401049r = cgiProfile.rtt;
        huVar.f401050s = cgiProfile.channelType;
        huVar.f401051t = cgiProfile.protocolType;
        huVar.f401052u = cgiProfile.netType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0099 A[Catch: all -> 0x0017, Exception -> 0x00bd, IOException -> 0x00c1, RemoteException -> 0x00c5, TryCatch #19 {RemoteException -> 0x00c5, blocks: (B:399:0x006a, B:402:0x0077, B:403:0x007c, B:412:0x0099, B:421:0x00cf, B:423:0x0100, B:426:0x0121, B:464:0x01e7, B:470:0x01fd, B:493:0x025c, B:498:0x0292, B:500:0x02a7, B:502:0x02af, B:516:0x02d4, B:476:0x021b, B:479:0x022a, B:481:0x0232, B:427:0x0135, B:424:0x0116, B:443:0x0197, B:451:0x01b3), top: B:702:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:419:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x00cf A[Catch: all -> 0x0017, Exception -> 0x00bd, IOException -> 0x00c1, RemoteException -> 0x00c5, TryCatch #19 {RemoteException -> 0x00c5, blocks: (B:399:0x006a, B:402:0x0077, B:403:0x007c, B:412:0x0099, B:421:0x00cf, B:423:0x0100, B:426:0x0121, B:464:0x01e7, B:470:0x01fd, B:493:0x025c, B:498:0x0292, B:500:0x02a7, B:502:0x02af, B:516:0x02d4, B:476:0x021b, B:479:0x022a, B:481:0x0232, B:427:0x0135, B:424:0x0116, B:443:0x0197, B:451:0x01b3), top: B:702:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:467:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x020b A[Catch: Exception -> 0x04ed, IOException -> 0x04f6, RemoteException -> 0x04ff, all -> 0x05ab, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x04ed, blocks: (B:468:0x01f7, B:474:0x020b, B:485:0x0247, B:488:0x024f, B:429:0x014c, B:441:0x017a, B:449:0x01af, B:454:0x01ba, B:457:0x01c1, B:460:0x01c8), top: B:691:0x014c }] */
    /* JADX WARN: Removed duplicated region for block: B:476:0x021b A[Catch: all -> 0x0017, Exception -> 0x00bd, IOException -> 0x00c1, RemoteException -> 0x00c5, TRY_ENTER, TryCatch #19 {RemoteException -> 0x00c5, blocks: (B:399:0x006a, B:402:0x0077, B:403:0x007c, B:412:0x0099, B:421:0x00cf, B:423:0x0100, B:426:0x0121, B:464:0x01e7, B:470:0x01fd, B:493:0x025c, B:498:0x0292, B:500:0x02a7, B:502:0x02af, B:516:0x02d4, B:476:0x021b, B:479:0x022a, B:481:0x0232, B:427:0x0135, B:424:0x0116, B:443:0x0197, B:451:0x01b3), top: B:702:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x022a A[Catch: all -> 0x0017, Exception -> 0x00bd, IOException -> 0x00c1, RemoteException -> 0x00c5, TryCatch #19 {RemoteException -> 0x00c5, blocks: (B:399:0x006a, B:402:0x0077, B:403:0x007c, B:412:0x0099, B:421:0x00cf, B:423:0x0100, B:426:0x0121, B:464:0x01e7, B:470:0x01fd, B:493:0x025c, B:498:0x0292, B:500:0x02a7, B:502:0x02af, B:516:0x02d4, B:476:0x021b, B:479:0x022a, B:481:0x0232, B:427:0x0135, B:424:0x0116, B:443:0x0197, B:451:0x01b3), top: B:702:0x006a }] */
    /* JADX WARN: Removed duplicated region for block: B:492:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x040a A[Catch: Exception -> 0x043a, IOException -> 0x043e, RemoteException -> 0x0448, all -> 0x05a8, TryCatch #5 {all -> 0x05a8, blocks: (B:564:0x03c8, B:566:0x03e1, B:568:0x03ec, B:570:0x040a, B:572:0x040d, B:574:0x041a, B:676:0x058a, B:681:0x059e, B:682:0x05a6, B:680:0x058f, B:575:0x0421, B:668:0x0521, B:671:0x0547, B:674:0x056d), top: B:693:0x001b, inners: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:571:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x041a A[Catch: Exception -> 0x043a, IOException -> 0x043e, RemoteException -> 0x0448, all -> 0x05a8, TryCatch #5 {all -> 0x05a8, blocks: (B:564:0x03c8, B:566:0x03e1, B:568:0x03ec, B:570:0x040a, B:572:0x040d, B:574:0x041a, B:676:0x058a, B:681:0x059e, B:682:0x05a6, B:680:0x058f, B:575:0x0421, B:668:0x0521, B:671:0x0547, B:674:0x056d), top: B:693:0x001b, inners: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:575:0x0421 A[Catch: Exception -> 0x043a, IOException -> 0x043e, RemoteException -> 0x0448, all -> 0x05a8, TRY_LEAVE, TryCatch #5 {all -> 0x05a8, blocks: (B:564:0x03c8, B:566:0x03e1, B:568:0x03ec, B:570:0x040a, B:572:0x040d, B:574:0x041a, B:676:0x058a, B:681:0x059e, B:682:0x05a6, B:680:0x058f, B:575:0x0421, B:668:0x0521, B:671:0x0547, B:674:0x056d), top: B:693:0x001b, inners: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:691:0x014c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:725:0x02cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:736:0x0064 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean h(int r39, java.lang.Object r40, java.io.ByteArrayOutputStream r41, int[] r42, int r43, java.lang.String r44, int r45) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.network.n2.h(int, java.lang.Object, java.io.ByteArrayOutputStream, int[], int, java.lang.String, int):boolean");
    }

    public void i() {
        com.tencent.mm.booter.s sVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetTaskAdapter", "reset", null);
        StnLogic.resetAndInitEncoderVersion(Mars.currentCertVer(), "default");
        if (vs4.c.a() && (sVar = ((vg0.c) rg0.j1.p().a()).f381494g) != null) {
            sVar.f(sVar.f60657f);
        }
        synchronized (this.f67975b) {
            for (int i16 = 0; i16 < this.f67974a; i16++) {
                if (this.f67975b[i16] != null) {
                    try {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetTaskAdapter", "mmcgi reset outQueue: netId:%d hash:%d type:%d", Integer.valueOf(i16), Integer.valueOf(this.f67975b[i16].f67957g.getType()), Integer.valueOf(this.f67975b[i16].f67957g.c2()));
                        this.f67975b[i16] = null;
                    } catch (RemoteException e16) {
                        boolean z16 = x8.f182599a;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMNativeNetTaskAdapter", "exception:%s", c4.c(e16));
                    }
                }
            }
        }
    }

    public int j(z0 z0Var, o0 o0Var, o oVar, int i16, ReqInfo reqInfo) {
        int i17;
        m2 m2Var;
        ReqInfo reqInfo2;
        int i18;
        m2 m2Var2;
        int i19;
        int i26;
        n2 n2Var = this;
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMNativeNetTaskAdapter", "startTask  rr is null", null);
            return -1;
        }
        z0Var.p6(241);
        StnLogic.Task task = new StnLogic.Task();
        int i27 = 1;
        task.retryCount = 1;
        synchronized (n2Var.f67975b) {
            ReqInfo reqInfoVb = reqInfo;
            int i28 = -1;
            m2 m2Var3 = null;
            i17 = 0;
            while (true) {
                if (i17 >= n2Var.f67974a) {
                    i17 = i28;
                    m2Var = m2Var3;
                    break;
                }
                try {
                } catch (RemoteException e16) {
                    e = e16;
                    i28 = i28;
                    m2Var3 = m2Var3;
                }
                if (n2Var.f67975b[i17] == null) {
                    if (reqInfoVb == null) {
                        try {
                            reqInfoVb = z0Var.vb();
                        } catch (RemoteException e17) {
                            e = e17;
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMNativeNetTaskAdapter", "exception:%s", c4.c(e));
                            i17++;
                            n2Var = this;
                            i27 = 1;
                        }
                    }
                    try {
                        int i29 = reqInfoVb.f67812d;
                        String str = reqInfoVb.f67813e;
                        int i36 = reqInfoVb.f67814f == i27 ? i27 : 0;
                        int i37 = reqInfoVb.f67815g;
                        int i38 = reqInfoVb.f67816h;
                        i18 = i28;
                        boolean z17 = reqInfoVb.f67817i == 1;
                        try {
                            m2Var2 = m2Var3;
                            boolean z18 = reqInfoVb.f67818m == 1;
                            try {
                                int i39 = reqInfoVb.f67819n;
                                int i46 = reqInfoVb.f67820o;
                                boolean z19 = z18;
                                int i47 = reqInfoVb.f67821p;
                                int i48 = reqInfoVb.f67823r;
                                int i49 = reqInfoVb.f67824s;
                                boolean z26 = z17;
                                boolean z27 = reqInfoVb.f67825t == 1;
                                boolean z28 = reqInfoVb.f67826u == 1;
                                boolean z29 = reqInfoVb.f67827v;
                                reqInfo2 = reqInfoVb;
                                try {
                                    m2[] m2VarArr = n2Var.f67975b;
                                    int i56 = i36;
                                    m2 m2Var4 = new m2(null);
                                    try {
                                        m2VarArr[i17] = m2Var4;
                                        m2Var4.f67957g = z0Var;
                                        m2Var4.f67951a = i29;
                                        m2Var4.f67952b = str;
                                        m2Var4.f67953c = z27;
                                        m2Var4.f67956f = z28;
                                        m2Var4.f67954d = i49;
                                        try {
                                            m2Var4.f67958h = o0Var;
                                            try {
                                                m2Var4.f67959i = oVar;
                                                m2Var4.f67960j = System.currentTimeMillis();
                                                m2 m2Var5 = n2Var.f67975b[i17];
                                                m2Var5.f67961k = task.taskID;
                                                m2Var5.f67962l = jCurrentTimeMillis;
                                                task.cmdID = i37;
                                                task.cgi = str;
                                                if (i56 != 0) {
                                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetTaskAdapter", "keep-alive for cgi=" + task.cgi, null);
                                                    task.headers.put("Connection", "Keep-Alive");
                                                }
                                                task.needAuthed = (i38 & 1) != 1;
                                                if (i29 == 126 || i29 == 252 || i29 == 701 || i29 == 702 || i29 == 763 || i29 == 3941) {
                                                    task.needAuthed = false;
                                                    if (i29 == 701 || i29 == 252) {
                                                        task.retryCount = 1;
                                                    } else if (i29 == 702 || i29 == 763) {
                                                        task.retryCount = 0;
                                                    }
                                                }
                                                if (i29 == 2962) {
                                                    task.retryCount = 2;
                                                }
                                                task.limitFlow = true;
                                                if (i29 == 149 || i29 == 193 || i29 == 110 || i29 == 220 || i29 == 323 || i29 == 324 || i29 == 326 || i29 == 327 || i29 == 703 || i29 == 2580 || i29 == 3767 || i29 == 4302 || i29 == 4316 || i29 == 4989 || i29 == 207 || i29 == 3784) {
                                                    task.limitFlow = false;
                                                }
                                                if (i29 == 703 || i29 == 3767 || i29 == 4302 || i29 == 4316 || i29 == 4989) {
                                                    i19 = 0;
                                                    task.limitFrequency = false;
                                                } else {
                                                    i19 = 0;
                                                }
                                                task.channelStrategy = i19;
                                                if (i29 == 233 || i29 == 835 || i29 == 238) {
                                                    task.channelStrategy = 1;
                                                }
                                                task.sendOnly = false;
                                                if (i29 == 10 || i29 == 268369922 || i29 == 100017) {
                                                    task.sendOnly = true;
                                                }
                                                if (z26 && str != null && !str.isEmpty()) {
                                                    task.channelSelect |= 1;
                                                }
                                                if (task.cmdID != 0) {
                                                    task.channelSelect |= 2;
                                                }
                                                task.cgiID = i29;
                                                if (i29 == 522) {
                                                    task.totalTimeout = 300000;
                                                    task.priority = 0;
                                                }
                                                if (i29 == 710) {
                                                    task.totalTimeout = 15000;
                                                    task.serverProcessCost = 0;
                                                }
                                                if (i29 != 2632 || i46 == 0) {
                                                    i26 = i46;
                                                } else {
                                                    i26 = i46;
                                                    task.totalTimeout = i26;
                                                }
                                                if (i29 == 5105 && i26 != 0) {
                                                    task.totalTimeout = i26;
                                                }
                                                if (i29 == 5057 && i26 != 0) {
                                                    task.totalTimeout = i26;
                                                }
                                                if (i29 == 12220 && i26 != 0) {
                                                    task.totalTimeout = i26;
                                                }
                                                if (i29 == 3686) {
                                                    task.retryCount = 0;
                                                }
                                                if (z19) {
                                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetTaskAdapter", "this is long-polling cgi", null);
                                                    task.longPolling = true;
                                                    task.longPollingTimeout = i47;
                                                    if (i26 != 0) {
                                                        task.totalTimeout = i26;
                                                    }
                                                    task.retryCount = 0;
                                                }
                                                task.extraInfo = k(task, i39, str);
                                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMNativeNetTaskAdapter", "mmcgi startTask inQueue netid:%d hash[%d,%d] net:%d cgi:%s needAuthed:%b realtime:%b", Integer.valueOf(i17), Integer.valueOf(task.taskID), Integer.valueOf(i48), Integer.valueOf(task.channelSelect), task.cgi, Boolean.valueOf(task.needAuthed), Boolean.valueOf(task.needRealtimeNetInfo));
                                                try {
                                                    task.bindCellular = z29;
                                                    m2Var = m2Var4;
                                                    break;
                                                } catch (RemoteException e18) {
                                                    e = e18;
                                                    m2Var3 = m2Var4;
                                                    i28 = i17;
                                                    reqInfoVb = reqInfo2;
                                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMNativeNetTaskAdapter", "exception:%s", c4.c(e));
                                                    i17++;
                                                    n2Var = this;
                                                    i27 = 1;
                                                }
                                            } catch (RemoteException e19) {
                                                e = e19;
                                                i28 = i18;
                                                m2Var3 = m2Var4;
                                                reqInfoVb = reqInfo2;
                                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMNativeNetTaskAdapter", "exception:%s", c4.c(e));
                                                i17++;
                                                n2Var = this;
                                                i27 = 1;
                                            }
                                        } catch (RemoteException e26) {
                                            e = e26;
                                            i28 = i18;
                                            m2Var3 = m2Var4;
                                            reqInfoVb = reqInfo2;
                                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMNativeNetTaskAdapter", "exception:%s", c4.c(e));
                                            i17++;
                                            n2Var = this;
                                            i27 = 1;
                                        }
                                    } catch (RemoteException e27) {
                                        e = e27;
                                    }
                                } catch (RemoteException e28) {
                                    e = e28;
                                    i28 = i18;
                                    m2Var3 = m2Var2;
                                    reqInfoVb = reqInfo2;
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMNativeNetTaskAdapter", "exception:%s", c4.c(e));
                                    i17++;
                                    n2Var = this;
                                    i27 = 1;
                                }
                            } catch (RemoteException e29) {
                                e = e29;
                                reqInfo2 = reqInfoVb;
                            }
                        } catch (RemoteException e36) {
                            e = e36;
                            reqInfo2 = reqInfoVb;
                            m2Var2 = m2Var3;
                            i28 = i18;
                            m2Var3 = m2Var2;
                            reqInfoVb = reqInfo2;
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMNativeNetTaskAdapter", "exception:%s", c4.c(e));
                            i17++;
                            n2Var = this;
                            i27 = 1;
                        }
                    } catch (RemoteException e37) {
                        e = e37;
                        reqInfo2 = reqInfoVb;
                        i18 = i28;
                    }
                } else {
                    i17++;
                    n2Var = this;
                    i27 = 1;
                }
            }
        }
        if (-1 != i17) {
            if (i16 == 1) {
                task.retryCount = 0;
            }
            m2Var.f67963m = System.currentTimeMillis();
            z0Var.p6(242);
            StnLogic.startTask(task);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMNativeNetTaskAdapter", "startTask err", null);
        }
        if (m2Var != null) {
            m2Var.f67964n = System.currentTimeMillis();
        }
        return i17;
    }
}
