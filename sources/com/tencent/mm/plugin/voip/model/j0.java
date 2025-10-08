package com.tencent.mm.plugin.voip.model;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import gl.jb;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantLock;
import nt0.g9;
import wq4.b4;
import wq4.ym6;

/* loaded from: classes13.dex */
public final class j0 {

    /* renamed from: a */
    public static final j0 f166632a = new j0();

    /* renamed from: b */
    public static final Set f166633b = Collections.synchronizedSet(new HashSet(4));

    /* renamed from: c */
    public static final CopyOnWriteArraySet f166634c = new CopyOnWriteArraySet(new HashSet());

    /* renamed from: d */
    public static final ReentrantLock f166635d = new ReentrantLock();

    public static final boolean a(j0 j0Var, jb jbVar) {
        j0Var.getClass();
        if (jbVar.D0() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - jbVar.D0();
            if (1 <= jCurrentTimeMillis && jCurrentTimeMillis < 180000) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "allowInsertLocalMsg: allow insert", null);
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VoIPBubbleHelper", "allowInsertLocalMsg: time out", null);
        } else if (jbVar.I0() > 0) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jbVar.I0();
            if (1 <= jCurrentTimeMillis2 && jCurrentTimeMillis2 < 180000) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "allowInsertLocalMsg: allow insert by inviteTS", null);
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VoIPBubbleHelper", "allowInsertLocalMsg: time out by inviteTS", null);
        }
        return false;
    }

    public static final i8 b(j0 j0Var, jb jbVar, String str) {
        j0Var.getClass();
        i8 i8Var = new i8();
        i8Var.h1(System.currentTimeMillis());
        i8Var.setType(50);
        i8Var.G1(jbVar.Y0());
        i8Var.g1(jbVar.S0() == 0 ? "voip_content_video" : "voip_content_voice");
        if (jbVar.P0() == 1) {
            i8Var.p1(1);
        } else {
            i8Var.p1(0);
        }
        i8Var.C1(6);
        i8Var.r3(str);
        return i8Var;
    }

    public static final boolean c(j0 j0Var, long j16, long j17, long j18) {
        j0Var.getClass();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j16);
        sb6.append('-');
        sb6.append(j17);
        sb6.append('-');
        sb6.append(j18);
        return f166633b.contains(sb6.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean d() {
        /*
            v55.c1 r0 = v55.c1.f378898a
            v55.y r1 = v55.y.RepairerConfig_VOIP_UseSvrBubble_Int
            r2 = 0
            int r0 = r0.i(r1, r2)
            r1 = -1
            r3 = 0
            java.lang.String r4 = "MicroMsg.VoIPBubbleHelper"
            if (r0 == r1) goto L4e
            r1 = 1
            if (r0 == r1) goto L4d
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            iw1.d0 r5 = iw1.d0.clicfg_voip_svr_bubble_enable
            oy1.e r0 = (oy1.e) r0
            int r0 = r0.sa(r5, r2)
            java.lang.Class<s95.n> r5 = s95.n.class
            bv4.m r5 = bv4.n0.c(r5)
            s95.n r5 = (s95.n) r5
            z75.d0 r5 = (z75.d0) r5
            boolean r5 = r5.getEnable()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "enableSwitch: xconfig "
            r6.<init>(r7)
            r6.append(r0)
            java.lang.String r7 = " enableILink "
            r6.append(r7)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r6, r3)
            if (r0 == r1) goto L4d
            if (r5 == 0) goto L4e
        L4d:
            r2 = r1
        L4e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "enableSwitch: enable "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.model.j0.d():boolean");
    }

    public static final oh5.l g(long j16) {
        jb jbVarI = f166632a.i(jb.c1(j16));
        Long lValueOf = jbVarI != null ? Long.valueOf(jbVarI.I0()) : null;
        Long lValueOf2 = jbVarI != null ? Long.valueOf(jbVarI.F0()) : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "getInviteAndConnectTimeByRoomId: inviteTime " + lValueOf + " connectTime " + lValueOf2, null);
        return new oh5.l(Long.valueOf(lValueOf != null ? lValueOf.longValue() : 0L), Long.valueOf(lValueOf2 != null ? lValueOf2.longValue() : 0L));
    }

    public static final long h(long j16) {
        jb jbVarI = f166632a.i(jb.c1(j16));
        Long lValueOf = jbVarI != null ? Long.valueOf(jbVarI.I0()) : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "getInviteTimeByRoomId: time " + lValueOf, null);
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        return 0L;
    }

    public static final synchronized com.tencent.mm.modelbase.q0 j(String content, b4 addMsg) {
        int i16;
        com.tencent.mm.modelbase.q0 q0Var;
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(addMsg, "addMsg");
        ReentrantLock reentrantLock = f166635d;
        reentrantLock.lock();
        j0 j0Var = f166632a;
        ym6 ym6VarR = j0Var.r(content);
        if (ym6VarR == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoIPBubbleHelper", "handlerBubbleMsg: parse bubble info error", null);
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "handlerBubbleMsg: msg " + ym6VarR.f415343d + ", roomid " + ym6VarR.f415346g + ", roomkey " + ym6VarR.f415347h + ", inviteid " + ym6VarR.f415348i + ", msgType " + ym6VarR.f415349m + " identity " + ym6VarR.f415351o, null);
        jb jbVarE = j0Var.e(ym6VarR);
        if (jbVarE == null) {
            jbVarE = new jb();
            f166634c.add(jbVarE);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "handlerBubbleMsg: not find item in db", null);
            jbVarE.C1(ym6VarR.f415346g);
            jbVarE.G1(ym6VarR.f415347h);
            jbVarE.m1(ym6VarR.f415348i);
            jbVarE.A1(ym6VarR.f415344e);
            jbVarE.i1(ym6VarR.f415351o);
            jbVarE.r1(ym6VarR.f415349m);
            jbVarE.l1(System.currentTimeMillis());
            jbVarE.d1(1);
            j0Var.k(jbVarE);
        }
        String strG = yy0.j1.g(addMsg.f395284e);
        String strG2 = yy0.j1.g(addMsg.f395285f);
        if (kotlin.jvm.internal.o.b(strG, nt0.w1.s())) {
            kotlin.jvm.internal.o.d(strG2);
            i16 = 1;
        } else {
            kotlin.jvm.internal.o.d(strG);
            strG2 = strG;
            i16 = 0;
        }
        i8 i8VarO = sn0.g0.U0.o(strG2, jbVarE.O0(), true);
        if (!(i8VarO.getMsgId() > 0)) {
            i8VarO = null;
        }
        if (i8VarO != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "handlerBubbleMsg: update msg", null);
            i8VarO.r3(ym6VarR.f415343d);
            if (kotlin.jvm.internal.o.b(i8VarO.V0(), strG2)) {
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(jbVarE.O0(), i8VarO, true);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VoIPBubbleHelper", "handlerBubbleMsg: update msg error, addMsg.talker(" + strG2 + ") != it.talker(" + i8VarO.V0() + ')', null);
            }
            reentrantLock.unlock();
            q0Var = new com.tencent.mm.modelbase.q0(i8VarO, false);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "handlerBubbleMsg: no msg inserted", null);
            i8 i8Var = new i8();
            long jM = g9.m(strG, addMsg.f395291o);
            i8Var.v1(addMsg.f395294r);
            long jQ0 = jbVarE.Q0();
            if (jM >= jQ0) {
                jQ0 = jM;
            }
            if (jM > jQ0) {
                jM = jQ0;
            }
            i8Var.h1(jM);
            i8Var.setType(addMsg.f395286g);
            i8Var.g1(ym6VarR.f415344e == 0 ? "voip_content_video" : "voip_content_voice");
            i8Var.G1(strG2);
            i8Var.p1(i16);
            i8Var.C1(ym6VarR.f415345f ? 3 : 6);
            i8Var.r3(ym6VarR.f415343d);
            jbVarE.t1(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Ka(i8Var));
            jbVarE.y1(4);
            jbVarE.f1(i8Var.getCreateTime());
            jbVarE.r1(ym6VarR.f415349m);
            j0Var.u(jbVarE);
            reentrantLock.unlock();
            q0Var = new com.tencent.mm.modelbase.q0(i8Var, true);
        }
        return q0Var;
    }

    public static final void n(long j16, long j17, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "markCgiCalled() called with: roomId = " + j16 + ", roomKey = " + j17 + ", inviteId = " + i16, null);
        long j18 = (long) i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "[+] remove freshly created voip info: %s,%s,%s", Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(j18));
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j16);
        sb6.append('-');
        sb6.append(j17);
        sb6.append('-');
        sb6.append(j18);
        f166633b.remove(sb6.toString());
        ((rd5.t0) rd5.t0.f344539d).g(new i0(j16, j17, i16));
    }

    public static final void o(k0 voipInfo) {
        kotlin.jvm.internal.o.g(voipInfo, "voipInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "markRoomConnected() called with: voipInfo = " + voipInfo, null);
        j0 j0Var = f166632a;
        jb jbVarF = j0Var.f(voipInfo);
        if (jbVarF != null) {
            jbVarF.y1(2);
            jbVarF.g1(System.currentTimeMillis());
            j0Var.u(jbVarF);
        }
    }

    public static final void p(k0 voipInfo) {
        kotlin.jvm.internal.o.g(voipInfo, "voipInfo");
        ReentrantLock reentrantLock = f166635d;
        reentrantLock.lock();
        q(voipInfo, false);
        reentrantLock.unlock();
    }

    public static final void q(k0 voipInfo, boolean z16) {
        kotlin.jvm.internal.o.g(voipInfo, "voipInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "markRoomCreated() called with: voipInfo = " + voipInfo, null);
        long j16 = voipInfo.f166643a;
        long j17 = voipInfo.f166645c;
        if (j16 == 0 && j17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VoIPBubbleHelper", "markRoomCreated: not valued info", null);
            return;
        }
        Long lValueOf = Long.valueOf(j16);
        long j18 = voipInfo.f166644b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "[+] add freshly created voip info: %s,%s,%s", lValueOf, Long.valueOf(j18), Long.valueOf(j17));
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j16);
        sb6.append('-');
        sb6.append(j18);
        sb6.append('-');
        sb6.append(j17);
        f166633b.add(sb6.toString());
        j0 j0Var = f166632a;
        jb jbVarF = j0Var.f(voipInfo);
        String str = voipInfo.f166646d;
        boolean z17 = voipInfo.f166648f;
        boolean z18 = voipInfo.f166647e;
        if (jbVarF != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "markRoomCreated: already has record", null);
            jbVarF.A1(!z18 ? 1 : 0);
            jbVarF.u1(z17 ? 1 : 0);
            jbVarF.H1(str);
            jbVarF.p1(1);
            if (z16) {
                jbVarF.d1(1);
            }
            j0Var.u(jbVarF);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "markRoomCreated: insert new record", null);
        jb jbVar = new jb();
        jbVar.C1(j16);
        jbVar.G1(j18);
        jbVar.m1(j17);
        jbVar.A1(!z18 ? 1 : 0);
        jbVar.u1(z17 ? 1 : 0);
        jbVar.H1(str);
        jbVar.t1(-1L);
        jbVar.y1(1);
        jbVar.l1(System.currentTimeMillis());
        jbVar.p1(1);
        if (z16) {
            jbVar.d1(1);
        }
        f166634c.add(jbVar);
        j0Var.k(jbVar);
    }

    public static final String s(Map map, String str) {
        String str2 = (String) map.get(".VoIPBubbleMsg." + str);
        return str2 == null ? "" : str2;
    }

    public static final ym6 t(String str) {
        if (str == null) {
            return null;
        }
        Map mapC = da.c(str, "voipinvitemsg", null);
        if (mapC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoIPBubbleHelper", "parseBubbleMsg voipInviteMsgValues: parse value error", null);
            return null;
        }
        Map mapC2 = da.c(str, "voiplocalinfo", null);
        if (mapC2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoIPBubbleHelper", "parseBubbleMsg voipLocalInfoValues: parse value error", null);
            return null;
        }
        ym6 ym6Var = new ym6();
        String str2 = (String) mapC2.get(".voiplocalinfo.diaplay_content");
        if (str2 == null) {
            str2 = "";
        }
        ym6Var.f415343d = str2;
        String str3 = (String) mapC.get(".voipinvitemsg.invite_type");
        if (str3 == null) {
            str3 = "";
        }
        ym6Var.f415344e = x8.O(str3, 0);
        String str4 = (String) mapC.get(".voipinvitemsg.id");
        if (str4 == null) {
            str4 = "";
        }
        ym6Var.f415346g = x8.U(str4, 0L);
        String str5 = (String) mapC2.get(".voiplocalinfo.key");
        ym6Var.f415347h = x8.U(str5 != null ? str5 : "", 0L);
        return ym6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00ee  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final gl.jb e(wq4.ym6 r17) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.model.j0.e(wq4.ym6):gl.jb");
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final gl.jb f(com.tencent.mm.plugin.voip.model.k0 r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "getBubbleInfoByVoIPInfo() called with: voipInfo = "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "MicroMsg.VoIPBubbleHelper"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r4)
            long r5 = r1.f166643a
            r7 = 0
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            com.tencent.mm.plugin.voip.model.j0 r5 = com.tencent.mm.plugin.voip.model.j0.f166632a
            long r9 = r1.f166644b
            long r11 = r1.f166645c
            long r13 = r1.f166643a
            if (r2 <= 0) goto Lac
            java.util.concurrent.CopyOnWriteArraySet r1 = com.tencent.mm.plugin.voip.model.j0.f166634c
            java.util.Iterator r1 = r1.iterator()
        L2e:
            boolean r2 = r1.hasNext()
            r15 = 1
            if (r2 == 0) goto L4d
            java.lang.Object r2 = r1.next()
            r16 = r2
            gl.jb r16 = (gl.jb) r16
            long r16 = r16.V0()
            int r16 = (r16 > r13 ? 1 : (r16 == r13 ? 0 : -1))
            if (r16 != 0) goto L48
            r16 = r15
            goto L4a
        L48:
            r16 = 0
        L4a:
            if (r16 == 0) goto L2e
            goto L4e
        L4d:
            r2 = r4
        L4e:
            gl.jb r2 = (gl.jb) r2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r6 = "getBubbleInfoInCache "
            r1.<init>(r6)
            if (r2 != 0) goto L5b
            r6 = r15
            goto L5c
        L5b:
            r6 = 0
        L5c:
            r1.append(r6)
            java.lang.String r6 = " in "
            r1.append(r6)
            r1.append(r13)
            r6 = 32
            r1.append(r6)
            r1.append(r11)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r4)
            if (r2 == 0) goto L79
            return r2
        L79:
            lt4.g0 r1 = gl.jb.c1(r13)
            gl.jb r1 = r0.i(r1)
            if (r1 == 0) goto Lac
            long r16 = r1.W0()
            int r2 = (r16 > r9 ? 1 : (r16 == r9 ? 0 : -1))
            if (r2 != 0) goto L8d
            r6 = r15
            goto L8e
        L8d:
            r6 = 0
        L8e:
            if (r6 == 0) goto L91
            goto L92
        L91:
            r1 = r4
        L92:
            if (r1 == 0) goto Lac
            long r15 = r1.J0()
            int r2 = (r15 > r7 ? 1 : (r15 == r7 ? 0 : -1))
            if (r2 != 0) goto Lad
            int r2 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r2 == 0) goto Lad
            java.lang.String r2 = "getBubbleInfoByVoIPInfo: update inviteid"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r4)
            r1.m1(r11)
            r5.u(r1)
            goto Lad
        Lac:
            r1 = r4
        Lad:
            if (r1 != 0) goto Ld7
            int r1 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r1 <= 0) goto Ld8
            lt4.g0 r1 = gl.jb.Z0(r11)
            gl.jb r1 = r0.i(r1)
            if (r1 == 0) goto Ld8
            long r11 = r1.V0()
            int r2 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r2 != 0) goto Ld7
            int r2 = (r13 > r7 ? 1 : (r13 == r7 ? 0 : -1))
            if (r2 == 0) goto Ld7
            java.lang.String r2 = "getBubbleInfoByVoIPInfo: update roomid"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r4)
            r1.C1(r13)
            r1.G1(r9)
            r5.u(r1)
        Ld7:
            r4 = r1
        Ld8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.model.j0.f(com.tencent.mm.plugin.voip.model.k0):gl.jb");
    }

    public final jb i(lt4.g0 g0Var) {
        Object next;
        Iterator it = g0Var.k(dd4.b.f210292n.a().L2(), jb.class).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            boolean z16 = true;
            if (((jb) next).K0() != 1) {
                z16 = false;
            }
            if (z16) {
                break;
            }
        }
        return (jb) next;
    }

    public final long k(jb jbVar) {
        kotlin.jvm.internal.o.g(jbVar, "<this>");
        long j16 = 100;
        jbVar.h1((System.currentTimeMillis() * j16) + (System.nanoTime() % j16));
        return new it4.c(jbVar, true, null, null, "MicroMsg.SDK.BaseVoIPBubbleInfo").a(dd4.b.f210292n.a().L2());
    }

    public final synchronized long l(k0 voipInfo, i8 msgInfo) {
        long jM;
        kotlin.jvm.internal.o.g(voipInfo, "voipInfo");
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        ReentrantLock reentrantLock = f166635d;
        reentrantLock.lock();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "insertILinkVoIPMsg() called with: voipInfo = " + voipInfo + ", msgInfo = " + msgInfo, null);
        jb jbVarF = f(voipInfo);
        boolean z16 = true;
        if (jbVarF == null) {
            q(voipInfo, true);
            jbVarF = f166632a.f(voipInfo);
        }
        if (jbVarF == null || jbVarF.R0() != 4) {
            z16 = false;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VoIPBubbleHelper", "insertILinkVoIPMsg: already has bubble msg", null);
            reentrantLock.unlock();
            return jbVarF.O0();
        }
        if (jbVarF != null) {
            jM = f166632a.m(jbVarF, msgInfo);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoIPBubbleHelper", "insertILinkVoIPMsg: get bubble info error", null);
            jM = 0;
        }
        reentrantLock.unlock();
        return jM;
    }

    public final synchronized long m(jb jbVar, i8 i8Var) {
        if (!d()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VoIPBubbleHelper", "insertMsg: switch not enabled", null);
            return 0L;
        }
        if (jbVar.R0() == 4) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.VoIPBubbleHelper", "insertMsg: already has bubble msg", null);
            return jbVar.O0();
        }
        if (jbVar.Q0() > 0 && i8Var.getCreateTime() >= jbVar.Q0()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "insertMsg: modify bubble msg create time from " + i8Var.getCreateTime() + " to " + (jbVar.Q0() - 1), null);
            i8Var.h1(jbVar.Q0() - 1);
        }
        long jKa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Ka(i8Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPBubbleHelper", "insertMsg: insert msg " + jbVar.Y0() + ' ' + jbVar.V0() + ' ' + jbVar.J0() + ' ' + jbVar.G0() + ' ' + i8Var.G + ' ' + i8Var.getMsgId(), null);
        jbVar.t1(jKa);
        jbVar.y1(3);
        jbVar.f1(i8Var.getCreateTime());
        f166632a.u(jbVar);
        return jKa;
    }

    public final ym6 r(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        Map mapC = da.c(str, "VoIPBubbleMsg", null);
        if (mapC == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoIPBubbleHelper", "parseBubbleMsg: parse value error", null);
            return null;
        }
        ym6 ym6Var = new ym6();
        ym6Var.f415343d = s(mapC, "msg");
        ym6Var.f415344e = x8.O(s(mapC, "room_type"), 0);
        ym6Var.f415345f = x8.y(s(mapC, "red_dot"), false);
        ym6Var.f415346g = x8.U(s(mapC, "roomid"), 0L);
        ym6Var.f415347h = x8.U(s(mapC, "roomkey"), 0L);
        ym6Var.f415348i = x8.U(s(mapC, "inviteid64"), 0L);
        ym6Var.f415349m = x8.O(s(mapC, "msg_type"), 0);
        ym6Var.f415350n = x8.U(s(mapC, AppMeasurement.Param.TIMESTAMP), 0L);
        ym6Var.f415351o = s(mapC, "identity");
        ym6Var.f415352p = x8.O(s(mapC, "duration"), 0);
        return ym6Var;
    }

    public final int u(jb jbVar) {
        kotlin.jvm.internal.o.g(jbVar, "<this>");
        return new it4.e(jbVar, null, null, "MicroMsg.SDK.BaseVoIPBubbleInfo").a(dd4.b.f210292n.a().L2());
    }
}
