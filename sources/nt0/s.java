package nt0;

import com.tencent.mm.autogen.events.NotifyGroupToolsResetEvent;
import com.tencent.mm.autogen.events.RevokeMsgEvent;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import dl.ds;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.LinkedHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes7.dex */
public class s implements r53.a4 {

    /* renamed from: f */
    public static q f314445f;

    /* renamed from: d */
    public long f314446d = -1;

    /* renamed from: e */
    public final LinkedHashMap f314447e;

    public s() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f314447e = linkedHashMap;
        linkedHashMap.put("qy_revoke_msg", new a0());
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String b(java.lang.String r9, long r10, long r12) throws java.lang.Throwable {
        /*
            java.lang.String r0 = ""
            r1 = 0
            r2 = 0
            java.lang.String r3 = "@"
            boolean r3 = r9.startsWith(r3)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            if (r3 == 0) goto L27
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            android.content.pm.ApplicationInfo r3 = r3.getApplicationInfo()     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            java.lang.String r3 = r3.sourceDir     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            java.util.zip.ZipFile r4 = new java.util.zip.ZipFile     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            r3 = 1
            java.lang.String r9 = r9.substring(r3)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L88
            java.util.zip.ZipEntry r9 = r4.getEntry(r9)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L88
            java.io.InputStream r9 = r4.getInputStream(r9)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L88
            goto L2c
        L27:
            java.io.InputStream r9 = com.tencent.mm.vfs.w6.F(r9)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            r4 = r2
        L2c:
            r2 = r9
        L2d:
            r5 = 0
            int r9 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r9 <= 0) goto L39
            long r5 = r2.skip(r10)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L88
            long r10 = r10 - r5
            goto L2d
        L39:
            java.lang.String r9 = "MD5"
            java.security.MessageDigest r9 = java.security.MessageDigest.getInstance(r9)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L88
            r10 = 2048(0x800, float:2.87E-42)
            byte[] r10 = new byte[r10]     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L88
        L43:
            int r11 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r11 <= 0) goto L5c
            r7 = 2048(0x800, double:1.012E-320)
            long r7 = java.lang.Math.min(r7, r12)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L88
            int r11 = (int) r7     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L88
            int r11 = r2.read(r10, r1, r11)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L88
            r3 = -1
            if (r11 != r3) goto L56
            goto L5c
        L56:
            r9.update(r10, r1, r11)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L88
            long r7 = (long) r11     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L88
            long r12 = r12 - r7
            goto L43
        L5c:
            byte[] r9 = r9.digest()     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L88
            java.lang.String r9 = com.tencent.mm.sdk.platformtools.x8.l(r9)     // Catch: java.lang.Exception -> L6f java.lang.Throwable -> L88
            if (r2 == 0) goto L69
            r2.close()     // Catch: java.io.IOException -> L69
        L69:
            if (r4 == 0) goto L6e
            r4.close()     // Catch: java.io.IOException -> L6e
        L6e:
            return r9
        L6f:
            r9 = move-exception
            goto L76
        L71:
            r9 = move-exception
            r4 = r2
            goto L89
        L74:
            r9 = move-exception
            r4 = r2
        L76:
            java.lang.String r10 = "MicroMsg.BigBallSysCmdMsgConsumer"
            java.lang.Object[] r11 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L88
            com.tencent.mm.sdk.platformtools.m2.n(r10, r9, r0, r11)     // Catch: java.lang.Throwable -> L88
            if (r2 == 0) goto L82
            r2.close()     // Catch: java.io.IOException -> L82
        L82:
            if (r4 == 0) goto L87
            r4.close()     // Catch: java.io.IOException -> L87
        L87:
            return r0
        L88:
            r9 = move-exception
        L89:
            if (r2 == 0) goto L8e
            r2.close()     // Catch: java.io.IOException -> L8e
        L8e:
            if (r4 == 0) goto L93
            r4.close()     // Catch: java.io.IOException -> L93
        L93:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: nt0.s.b(java.lang.String, long, long):java.lang.String");
    }

    public static long f(String str) throws Throwable {
        if (!str.startsWith("@")) {
            return com.tencent.mm.vfs.w6.l(str);
        }
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationInfo().sourceDir);
                try {
                    ZipEntry entry = zipFile2.getEntry(str.substring(1));
                    if (entry == null) {
                        try {
                            zipFile2.close();
                        } catch (IOException unused) {
                        }
                        return -1L;
                    }
                    long size = entry.getSize();
                    try {
                        zipFile2.close();
                    } catch (IOException unused2) {
                    }
                    return size;
                } catch (IOException e16) {
                    e = e16;
                    zipFile = zipFile2;
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.BigBallSysCmdMsgConsumer", e, "", new Object[0]);
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return -1L;
                } catch (Throwable th6) {
                    th = th6;
                    zipFile = zipFile2;
                    if (zipFile != null) {
                        try {
                            zipFile.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (IOException e17) {
            e = e17;
        }
    }

    public static String n(Object... objArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            for (Object obj : objArr) {
                if (obj instanceof String) {
                    byteArrayOutputStream.write(((String) obj).getBytes());
                } else if (obj instanceof Integer) {
                    int iIntValue = ((Integer) obj).intValue();
                    for (int i16 = 0; i16 < 4; i16++) {
                        byteArrayOutputStream.write(iIntValue & 255);
                        iIntValue >>= 8;
                    }
                } else if (obj instanceof Long) {
                    long jLongValue = ((Long) obj).longValue();
                    for (int i17 = 0; i17 < 8; i17++) {
                        byteArrayOutputStream.write((int) (255 & jLongValue));
                        jLongValue >>= 8;
                    }
                } else {
                    if (!(obj instanceof Boolean)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BigBallSysCmdMsgConsumer", "Invalid object class: %s", obj);
                        return "";
                    }
                    byteArrayOutputStream.write(((Boolean) obj).booleanValue() ? 1 : 0);
                }
            }
            return com.tencent.mm.sdk.platformtools.x8.l(MessageDigest.getInstance("MD5").digest(byteArrayOutputStream.toByteArray()));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.BigBallSysCmdMsgConsumer", e16, "", new Object[0]);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:1003:0x0eb0  */
    /* JADX WARN: Removed duplicated region for block: B:1007:0x0f12  */
    /* JADX WARN: Removed duplicated region for block: B:1010:0x0f2b  */
    /* JADX WARN: Removed duplicated region for block: B:1012:0x0f2f  */
    /* JADX WARN: Removed duplicated region for block: B:1024:0x0f6d  */
    /* JADX WARN: Removed duplicated region for block: B:1029:0x0f8f  */
    /* JADX WARN: Removed duplicated region for block: B:1034:0x0fde A[Catch: Exception -> 0x0ff5, TRY_LEAVE, TryCatch #5 {Exception -> 0x0ff5, blocks: (B:1032:0x0fd2, B:1034:0x0fde), top: B:1048:0x0fd2 }] */
    /* JADX WARN: Removed duplicated region for block: B:569:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:642:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:650:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:652:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:721:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:723:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:727:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:728:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:730:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:735:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:740:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:743:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:744:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:746:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:751:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:754:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:787:0x0691  */
    /* JADX WARN: Removed duplicated region for block: B:789:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:849:0x0804  */
    /* JADX WARN: Removed duplicated region for block: B:885:0x0993  */
    /* JADX WARN: Removed duplicated region for block: B:940:0x0bd3  */
    /* JADX WARN: Removed duplicated region for block: B:965:0x0cb4  */
    /* JADX WARN: Removed duplicated region for block: B:970:0x0cd7  */
    /* JADX WARN: Removed duplicated region for block: B:982:0x0d53  */
    /* JADX WARN: Removed duplicated region for block: B:995:0x0d9d  */
    /* JADX WARN: Removed duplicated region for block: B:999:0x0e4e  */
    @Override // r53.a4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.modelbase.q0 B6(java.lang.String r38, java.util.Map r39, com.tencent.mm.modelbase.p0 r40) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 4096
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nt0.s.B6(java.lang.String, java.util.Map, com.tencent.mm.modelbase.p0):com.tencent.mm.modelbase.q0");
    }

    public void l(String str, long j16, com.tencent.mm.modelbase.p0 p0Var, String str2, String str3, String str4) {
        vu4.a aVarG0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BigBallSysCmdMsgConsumer", "doRevokeMsg xmlSrvMsgId=%d talker=%s isGet=%s", Long.valueOf(j16), str, Boolean.valueOf(p0Var.f66636b));
        com.tencent.mm.storage.i8 i8VarH2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().H2(str, j16);
        com.tencent.mm.storage.i8 i8VarP1 = com.tencent.mm.storage.i8.P1(i8VarH2);
        com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) n8.b().s()).p(str);
        if (p0Var.f66636b) {
            wq4.b4 b4Var = p0Var.f66635a;
            String strG = yy0.j1.g(b4Var.f395287h);
            com.tencent.mm.storage.c7 c7Var = new com.tencent.mm.storage.c7();
            c7Var.field_originSvrId = j16;
            if (i8VarH2.getMsgId() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j(str4, "summerbadcr get a revoke but msg id is 0 originSvrId[%d]", Long.valueOf(j16));
                c7Var.field_content = strG;
                c7Var.field_createTime = b4Var.f395291o;
                c7Var.field_flag = g9.q(p0Var);
                c7Var.field_fromUserName = yy0.j1.g(b4Var.f395284e);
                c7Var.field_toUserName = yy0.j1.g(b4Var.f395285f);
                c7Var.field_newMsgId = b4Var.f395294r;
                com.tencent.mm.sdk.platformtools.m2.j(str4, "summerbadcr insert ret[%b], systemRowid[%d]", Boolean.valueOf(((dv0.y1) bv4.n0.c(dv0.y1.class)).da().insert(c7Var)), Long.valueOf(c7Var.systemRowid));
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j(str4, "summerbadcr get a revoke and has done delete info, originSvrId[%d]", Long.valueOf(j16));
            ((dv0.y1) bv4.n0.c(dv0.y1.class)).da().delete(c7Var, true, new String[0]);
            if (p3VarP != null && p3VarP.V0() == b4Var.f395295s) {
                com.tencent.mm.sdk.platformtools.m2.j(str4, "summerbadcr get a revoke and fix fault lastseq[%s], firstUnDeliverSeq[%s]", Long.valueOf(p3VarP.V0()), Long.valueOf(p3VarP.L0()));
                com.tencent.mm.storage.i8 i8VarA7 = ((com.tencent.mm.storage.k8) n8.b().v()).a7(p3VarP.l1());
                if (i8VarA7 != null) {
                    p3VarP.T1(i8VarA7.L0());
                    com.tencent.mm.sdk.platformtools.m2.j(str4, "summerbadcr get a revoke and fix fault by [%s, %s] lastseq[%s], firstUnDeliverSeq[%s], update[%s]", Long.valueOf(i8VarA7.P0()), Long.valueOf(i8VarA7.L0()), Long.valueOf(p3VarP.V0()), Long.valueOf(p3VarP.L0()), Integer.valueOf(((com.tencent.mm.storage.q3) n8.b().s()).a0(p3VarP, p3VarP.l1(), true, true)));
                }
            }
        }
        if (i8VarH2.getMsgId() == 0 && (aVarG0 = ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).aa().G0(j16)) != null && aVarG0.field_msgSvrId != 0) {
            i8VarH2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().H2(str, aVarG0.field_msgSvrId);
        }
        if (i8VarH2.getMsgId() == 0) {
            if (((ce3.r) bv4.n0.c(ce3.r.class)).fa(j16) != null) {
                ((ce3.l) ((de3.j) bv4.n0.c(de3.j.class))).fa(str, j16);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(str4, "summerbadcr get a revoke newxml, but original msg has not been found, originSvrId[%d]", Long.valueOf(j16));
                ((com.tencent.mm.storage.k8) n8.b().v()).f183580s.a(0, j16, 0L, false);
                return;
            }
        }
        if (i8VarH2.getType() == 922746929) {
            ((ce3.l) ((de3.j) bv4.n0.c(de3.j.class))).fa(str, j16);
            return;
        }
        if ((i8VarH2.F & 4) != 4) {
            i8VarH2.g1(str2);
            i8VarH2.t3(str2);
            i8VarH2.y1("");
            i8VarH2.setType(268445456);
            p53.o1.f324448a.j(i8VarH2);
            g9.n(i8VarH2, p0Var);
            ((com.tencent.mm.storage.k8) n8.b().v()).vb(i8VarH2.getMsgId(), i8VarH2, true);
        }
        RevokeMsgEvent revokeMsgEvent = new RevokeMsgEvent();
        long msgId = i8VarH2.getMsgId();
        ds dsVar = revokeMsgEvent.f52060g;
        dsVar.f212649a = msgId;
        dsVar.f212650b = str2;
        dsVar.f212651c = i8VarH2;
        dsVar.f212652d = i8VarP1;
        dsVar.f212653e = j16;
        dsVar.f212654f = str3;
        revokeMsgEvent.e();
        if (i8VarP1 != null) {
            rg0.j1.e().j(new p(this, i8VarP1));
        }
        j73.e eVar = (j73.e) ((o50.e) bv4.n0.c(o50.e.class));
        m73.b bVarO0 = eVar.ga().O0(str, j16);
        if (bVarO0 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.msgquote.PluginMsgQuote", "handleRevokeMsgBySvrId msgSvrId:%s, msgQuote is null", Long.valueOf(j16));
        } else if (bVarO0.field_status == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.msgquote.PluginMsgQuote", "handleRevokeMsgBySvrId msgSvrId:%s revoked!!", Long.valueOf(j16));
        } else {
            bVarO0.field_status = 1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.msgquote.PluginMsgQuote", "handleRevokeMsgBySelf() msgSvrId:%s result:%s", Long.valueOf(j16), Boolean.valueOf(eVar.ga().d1(bVarO0)));
        }
        if (p3VarP != null && p3VarP.g1() > 0) {
            if (p3VarP.g1() >= ((com.tencent.mm.storage.k8) n8.b().v()).W9(i8VarH2)) {
                p3VarP.b2(p3VarP.g1() - 1);
                if (p3VarP.y0() > 0) {
                    if (w1.b()) {
                        if (i8VarH2.v2(w1.s())) {
                            p3VarP.m1(p3VarP.y0() - 1);
                        } else if (i8VarH2.B2()) {
                            p3VarP.m1(p3VarP.y0() - 4096);
                        } else if (i8VarH2.u2()) {
                            p3VarP.m1(p3VarP.y0() - TPMediaCodecProfileLevel.HEVCMainTierLevel62);
                        }
                    } else if (i8VarH2.v2(w1.s()) || i8VarH2.u2()) {
                        p3VarP.m1(p3VarP.y0() - 1);
                    } else if (i8VarH2.B2()) {
                        p3VarP.m1(p3VarP.y0() - 4096);
                    }
                }
                ((com.tencent.mm.storage.q3) n8.b().s()).Y(p3VarP, p3VarP.l1());
            }
        }
        if (km.l0.a(i8VarP1)) {
            NotifyGroupToolsResetEvent notifyGroupToolsResetEvent = new NotifyGroupToolsResetEvent();
            notifyGroupToolsResetEvent.f51893g.f214103a = i8VarP1;
            notifyGroupToolsResetEvent.e();
        }
    }
}
