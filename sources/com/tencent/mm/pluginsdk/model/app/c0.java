package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.autogen.events.DelWalletAppMsgEvent;
import com.tencent.mm.autogen.events.VoiceReminderDeleteRecordMessageEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import gl.tb;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Random;
import nt0.g9;
import nt0.n8;

/* loaded from: classes7.dex */
public class c0 implements com.tencent.mm.modelbase.i1 {
    static {
        new HashMap();
    }

    public static void b(s53.e0 e0Var, i8 i8Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMessageExtension", "autoDownloadFile1 %s %s", Long.valueOf(i8Var.P0()), Long.valueOf(i8Var.getMsgId()));
        ((rd5.t0) rd5.t0.f344539d).g(new b0(i8Var));
    }

    public static void c(i8 i8Var, int i16) {
        if (i8Var == null) {
            return;
        }
        com.tencent.mm.ui.report.a aVar = com.tencent.mm.ui.report.a.f196447a;
        String strA = dy4.a.f217018a.a(i8Var);
        if (strA.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.File.FilePreviewReportHelper", "reportFileBubbleReceived fileExt is null", null);
            return;
        }
        com.tencent.mm.ui.report.k kVar = new com.tencent.mm.ui.report.k(i8Var, strA, null, 4, null);
        com.tencent.mm.ui.report.j0.f196520e.getClass();
        com.tencent.mm.ui.report.j0 j0Var = (com.tencent.mm.ui.report.j0) ((LinkedHashMap) com.tencent.mm.ui.report.j0.f196521f).get(Integer.valueOf(i16));
        if (j0Var == null) {
            j0Var = com.tencent.mm.ui.report.j0.f196522g;
        }
        kVar.f196536l = j0Var;
        com.tencent.mm.ui.report.y.f196550a.c(com.tencent.mm.ui.report.l.f196538e, kVar);
    }

    public static String l(String str, String str2, String str3) {
        int iT;
        if (x8.K0(str3)) {
            return null;
        }
        if (!com.tencent.mm.storage.d3.E4(str) || (iT = g9.t(str3)) == -1) {
            return str3;
        }
        return (str3 + " ").substring(iT + 2).trim();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void p(com.tencent.mm.storage.i8 r11, rn0.q r12, int r13) {
        /*
            if (r11 == 0) goto L26
            if (r12 != 0) goto L5
            goto L26
        L5:
            long r0 = r11.P0()
            java.lang.Class<tn0.b> r2 = tn0.b.class
            rn0.h r2 = r12.x(r2)
            tn0.b r2 = (tn0.b) r2
            if (r2 == 0) goto L1d
            long r2 = r2.f365970b
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 == 0) goto L1d
            r9 = r2
            goto L1e
        L1d:
            r9 = r0
        L1e:
            ph3.a r5 = ph3.a.f327337a
            r6 = r11
            r7 = r12
            r8 = r13
            r5.a(r6, r7, r8, r9)
        L26:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.app.c0.p(com.tencent.mm.storage.i8, rn0.q, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair r(com.tencent.mm.storage.i8 r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.app.c0.r(com.tencent.mm.storage.i8, boolean):android.util.Pair");
    }

    @Override // com.tencent.mm.modelbase.t0
    public void S6(com.tencent.mm.modelbase.r0 r0Var) {
        int iF;
        String strX1;
        rn0.q qVarU;
        i8 i8Var = r0Var.f66658a;
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMessageExtension", "[onPreDelMessage] msg == null", null);
            return;
        }
        i8Var.I0();
        VoiceReminderDeleteRecordMessageEvent voiceReminderDeleteRecordMessageEvent = new VoiceReminderDeleteRecordMessageEvent();
        voiceReminderDeleteRecordMessageEvent.f52279g.f213889a = i8Var.I0();
        voiceReminderDeleteRecordMessageEvent.e();
        if (i8Var.getType() == 436207665 || i8Var.getType() == 419430449) {
            DelWalletAppMsgEvent delWalletAppMsgEvent = new DelWalletAppMsgEvent();
            delWalletAppMsgEvent.f51429g.f214331a = i8Var.getMsgId();
            delWalletAppMsgEvent.e();
        }
        if (i8Var.getType() == 436207665) {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_lucky_money_delete_database_config, true) && (strX1 = i8Var.X1()) != null && (qVarU = rn0.q.u(strX1)) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMessageExtension", "checkPayMsgLogic content.c2cSceneId:%s", qVarU.f347461o1);
                if (!x8.K0(qVarU.f347461o1)) {
                    String str = qVarU.f347461o1;
                    str.getClass();
                    switch (str) {
                        case "1002":
                        case "1004":
                        case "1005":
                            if (((pb0.a3) ((qb0.b0) bv4.n0.c(qb0.b0.class))).Ba().G0(qVarU.f347465p1) != null) {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMessageExtension", "delete lucky money msg result\uff1a%s", Integer.valueOf(((pb0.a3) ((qb0.b0) bv4.n0.c(qb0.b0.class))).Ba().delete(tb.f252710s.f300486a, "mNativeUrl=?", new String[]{qVarU.f347465p1})));
                                break;
                            }
                            break;
                    }
                }
            }
        }
        ((ep4.l) ((uv.h0) bv4.n0.c(uv.h0.class))).Ca(i8Var.getMsgId(), i8Var.V0());
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        String strP3 = com.tencent.mm.modelimage.c2.ya().p3(i8Var, i8Var.I0(), true);
        if (w6.k(strP3)) {
            w6.h(strP3);
        }
        if (i8Var.getMsgId() != 0) {
            oh3.g2.m(i8Var.V0(), i8Var.getMsgId());
        }
        try {
            lt4.i0 i0Var = gl.n0.f251104p;
            gl.m0 m0Var = new gl.m0();
            m0Var.b(i8Var.getMsgId());
            iF = m0Var.a().f(rg0.j1.u().f345459f);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppMessageExtension", th6, "delete appMsg err", new Object[0]);
            iF = -2;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppMessageExtension", "onPreDelMessage, clean file, thumbPath:%s, attachFullPath:%s deleteAppMsgResult:%s deleteQuoteRet:%b", strP3, null, Integer.valueOf(iF), Boolean.valueOf(((j73.e) ((o50.e) bv4.n0.c(o50.e.class))).aa(i8Var.V0(), i8Var.getMsgId())));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:213|(4:215|(1:222)(1:221)|223|(7:225|(2:227|(1:229))|433|232|435|(2:234|(2:235|(3:237|(1:443)(2:241|(1:445)(1:440))|248)(2:441|249)))(2:250|(2:252|(5:254|(1:256)(1:257)|258|(1:260)(1:261)|262)(0))(0))|269))(1:230)|231|433|232|435|(0)(0)|269) */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x06f1, code lost:
    
        r13.i1(r13.F0() | 8);
        com.tencent.mm.sdk.platformtools.m2.i(r3, "check c2c payer list, myself is payer, add red flag");
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0703, code lost:
    
        r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x0707, code lost:
    
        s(true, r13.V0());
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x07fa, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x07fc, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x07fd, code lost:
    
        r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0800, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e(r3, "check c2c payer list error: %s", r0.getMessage());
        r6 = r6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0558  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0604  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x06c0 A[Catch: Exception -> 0x07fc, TryCatch #0 {Exception -> 0x07fc, blocks: (B:232:0x06b8, B:234:0x06c0, B:235:0x06c8, B:237:0x06ce, B:239:0x06dc, B:241:0x06df, B:243:0x06e7, B:245:0x06f1), top: B:433:0x06b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0716 A[Catch: Exception -> 0x07fa, TryCatch #1 {Exception -> 0x07fa, blocks: (B:247:0x0707, B:250:0x0716, B:252:0x0723, B:254:0x074c, B:256:0x079b, B:258:0x07bc, B:260:0x07e2, B:262:0x07ee, B:261:0x07e9, B:257:0x07ac), top: B:435:0x06be }] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0819  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0825  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x084a  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0867 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0869  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x091b  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0b41  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0c05  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02cb  */
    /* JADX WARN: Type inference failed for: r0v148, types: [y40.b] */
    /* JADX WARN: Type inference failed for: r0v27, types: [y40.b] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r1v45, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r50v0, types: [com.tencent.mm.pluginsdk.model.app.c0] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v69, types: [dl.o1] */
    /* JADX WARN: Type inference failed for: r6v73, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v74, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v76, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.modelbase.q0 f(com.tencent.mm.modelbase.p0 r51, java.lang.String r52, rn0.q r53) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3149
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.app.c0.f(com.tencent.mm.modelbase.p0, java.lang.String, rn0.q):com.tencent.mm.modelbase.q0");
    }

    public boolean n(long j16, i8 i8Var, String str, String str2, String str3, int i16, boolean z16, int i17) {
        o(j16, i8Var, str, str2, str3, i16, z16, i17, "", false);
        return true;
    }

    public boolean o(long j16, i8 i8Var, String str, String str2, String str3, int i16, boolean z16, int i17, String str4, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMessageExtension", "getThumbByCdn msgsvrid:%d aes:%s thumblen:%d url:%s talker:%s bigThumb:%b", Long.valueOf(i8Var.P0()), str2, Integer.valueOf(i16), str3, str, Boolean.valueOf(z16));
        boolean z18 = x8.f182599a;
        System.currentTimeMillis();
        String str5 = "wcf://temp/appmsgext-cdnthumb-" + new Random().nextLong();
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_AppMessageExtension_1";
        lVar.field_mediaId = hu0.x1.b("downappthumb", i8Var.getCreateTime(), str, "" + j16);
        lVar.field_fullpath = str5;
        if (z17) {
            lVar.field_fileType = 19;
            lVar.f214975z = str3;
        } else {
            lVar.field_fileId = str3;
            lVar.field_fileType = 3;
        }
        lVar.field_totalLen = i16;
        lVar.field_aesKey = str2;
        lVar.field_priority = 3;
        lVar.field_authKey = str4;
        lVar.field_chattype = com.tencent.mm.storage.d3.E4(str) ? 1 : 0;
        lVar.f214949f = new a0(this, j16, str3, str5, str, i17, z16, i16);
        ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).aa(lVar);
        return true;
    }

    public final void s(boolean z16, String str) {
        if (x8.K0(str)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMessageExtension", "updateC2CAAMsgMark, mark: %s, talker: %s", Boolean.valueOf(z16), str);
        com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) n8.b().s()).p(str);
        if (p3VarP != null) {
            if (z16) {
                p3VarP.f2(TPMediaCodecProfileLevel.HEVCMainTierLevel62);
            } else {
                p3VarP.h2(TPMediaCodecProfileLevel.HEVCMainTierLevel62);
            }
            ((com.tencent.mm.storage.q3) n8.b().s()).Y(p3VarP, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:235:0x07cb  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0854  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x08b3  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x08ee  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0927  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x09b1 A[RETURN] */
    @Override // com.tencent.mm.modelbase.t0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.modelbase.q0 v5(com.tencent.mm.modelbase.p0 r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2485
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.app.c0.v5(com.tencent.mm.modelbase.p0):com.tencent.mm.modelbase.q0");
    }
}
