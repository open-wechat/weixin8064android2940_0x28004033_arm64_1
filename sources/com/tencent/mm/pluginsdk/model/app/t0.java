package com.tencent.mm.pluginsdk.model.app;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Pair;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NotifyGroupSolitatireEvent;
import com.tencent.mm.autogen.events.UpdateFailedMsgIdEvent;
import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;
import com.tencent.mm.opensdk.modelmsg.WXDesignerSharedObject;
import com.tencent.mm.opensdk.modelmsg.WXEmojiObject;
import com.tencent.mm.opensdk.modelmsg.WXEmojiPageSharedObject;
import com.tencent.mm.opensdk.modelmsg.WXEmojiSharedObject;
import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXLiteAppObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject;
import com.tencent.mm.opensdk.modelmsg.WXMusicObject;
import com.tencent.mm.opensdk.modelmsg.WXMusicVideoObject;
import com.tencent.mm.opensdk.modelmsg.WXMusicVipInfo;
import com.tencent.mm.opensdk.modelmsg.WXNativeGamePageObject;
import com.tencent.mm.opensdk.modelmsg.WXTextObject;
import com.tencent.mm.opensdk.modelmsg.WXVideoObject;
import com.tencent.mm.opensdk.modelmsg.WXWeWorkObject;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.plugin.gamesharecard.LiteAppBizDataInfo;
import com.tencent.mm.repairer.config.chatting.mvvmitem.RepairerConfigMvvmItem_AskShare;
import com.tencent.mm.sdk.coroutines.SequenceLifecycleScope;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.tavkit.component.TAVPlayer;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import dl.ol;
import dl.sz;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import nt0.g9;
import nt0.kc;
import nt0.n8;
import nt0.u6;
import wq4.s95;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class t0 {

    /* renamed from: a */
    public static oh3.l0 f178853a;

    public static int A(i8 i8Var, String str) {
        if (((gs.g) ((hs.z) bv4.n0.c(hs.z.class))).Fa()) {
            d dVarR0 = l5.aa().R0(i8Var.getMsgId(), i8Var.V0());
            if (dVarR0 == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "ERR:" + eo.k.c() + " getinfo failed: " + str, null);
                return -1;
            }
            long j16 = dVarR0.field_status;
            if (j16 != 105) {
                m(true);
                if (j16 != 101) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "ERR:" + eo.k.c() + " get status failed: " + str + " status:" + dVarR0.field_status, null);
                    return -1;
                }
            }
            m(true);
            dVarR0.field_status = 101;
            dVarR0.field_lastModifyTime = kc.e();
            l5.aa().update(dVarR0, new String[0]);
            b45.z.f12482a.b(i8Var, "file_resend_attach");
        } else {
            if (!((ep4.l) ((uv.h0) bv4.n0.c(uv.h0.class))).Fa()) {
                d dVarR02 = l5.aa().R0(i8Var.getMsgId(), i8Var.V0());
                if (dVarR02 == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "ERR:" + eo.k.c() + " getinfo failed: " + str, null);
                    return -1;
                }
                long j17 = dVarR02.field_status;
                if (j17 != 105) {
                    m(true);
                    if (j17 != 101) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "ERR:" + eo.k.c() + " get status failed: " + str + " status:" + dVarR02.field_status, null);
                        return -1;
                    }
                }
                m(true);
                dVarR02.field_status = 101;
                dVarR02.field_lastModifyTime = kc.e();
                l5.aa().update(dVarR02, new String[0]);
                l5.ma().d();
                return 0;
            }
            ((ep4.l) bv4.n0.c(ep4.l.class)).Ia(i8Var.V0(), i8Var.getMsgId());
        }
        return 0;
    }

    public static String B(i8 i8Var, byte[] bArr, boolean z16, Bitmap.CompressFormat compressFormat, boolean z17) {
        String strU6;
        if (z17) {
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            strU6 = com.tencent.mm.modelimage.c2.ya().S0(i8Var, v55.w.f378984i, bArr);
        } else {
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            com.tencent.mm.modelimage.o0 o0VarYa = com.tencent.mm.modelimage.c2.ya();
            o0VarYa.getClass();
            strU6 = o0VarYa.u6(i8Var, bArr, compressFormat, false, z16 ? 128 : 120, z16 ? 128 : 120);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "saveAppMsgDirThumb directSave:" + z17 + "  path:" + strU6, null);
        return strU6;
    }

    public static String C(byte[] bArr) {
        if (x8.M0(bArr)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", eo.k.c() + " attachBuf is null", null);
            return null;
        }
        String str = n8.b().d() + "ua_" + System.currentTimeMillis();
        eo.k.c();
        if (w6.T(str, bArr, 0, bArr.length) == 0) {
            return str;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", eo.k.c() + " writeFile error file:" + str, null);
        return null;
    }

    public static int D(WXMediaMessage wXMediaMessage, String str, String str2, String str3, int i16, String str4) {
        return E(wXMediaMessage, str, str2, str3, i16, str4, null, 0, null);
    }

    public static int E(WXMediaMessage wXMediaMessage, String str, String str2, String str3, int i16, String str4, String str5, int i17, a aVar) {
        return F(wXMediaMessage, str, str2, str3, i16, str4, str5, i17, aVar, null, null, null, null, null);
    }

    public static int F(WXMediaMessage wXMediaMessage, String str, String str2, String str3, int i16, String str4, String str5, int i17, a aVar, Map map, String str6, String str7, String str8, String str9) {
        rn0.q qVar = new rn0.q();
        qVar.f347415d = str;
        qVar.G = str2;
        qVar.f347471r = i16;
        return H(qVar, wXMediaMessage, str3, str4, str5, i17, aVar, map, str6, str7, str8, str9);
    }

    public static int G(rn0.q qVar, WXMediaMessage wXMediaMessage, String str, String str2, int i16, a aVar) {
        return H(qVar, wXMediaMessage, str, str2, null, i16, aVar, null, null, null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x02c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int H(rn0.q r21, com.tencent.mm.opensdk.modelmsg.WXMediaMessage r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, int r26, com.tencent.mm.pluginsdk.model.app.a r27, java.util.Map r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1038
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.app.t0.H(rn0.q, com.tencent.mm.opensdk.modelmsg.WXMediaMessage, java.lang.String, java.lang.String, java.lang.String, int, com.tencent.mm.pluginsdk.model.app.a, java.util.Map, java.lang.String, java.lang.String, java.lang.String, java.lang.String):int");
    }

    public static Pair I(rn0.q qVar, String str, String str2, String str3, String str4, byte[] bArr) {
        return J(qVar, str, str2, str3, str4, bArr, null);
    }

    public static Pair J(rn0.q qVar, String str, String str2, String str3, String str4, byte[] bArr, String str5) {
        return K(qVar, str, str2, str3, str4, bArr, str5, "", "", g73.a.f236579c);
    }

    public static Pair K(rn0.q qVar, String str, String str2, String str3, String str4, byte[] bArr, String str5, String str6, String str7, g73.a aVar) {
        return M(qVar, str, str2, str3, str4, bArr, str5, str6, str7, aVar, aVar.f236580a > 0, null);
    }

    public static Pair L(rn0.q qVar, String str, String str2, String str3, String str4, byte[] bArr, String str5, String str6, String str7, g73.a aVar, String str8) {
        return M(qVar, str, str2, str3, str4, bArr, str5, str6, str7, aVar, aVar.f236580a > 0, str8);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:(4:527|407|408|(3:413|409|525))|534|421|422|423|424) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:432:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:521:0x04ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0595 A[EXC_TOP_SPLITTER, PHI: r0 r3 r5 r14
  0x0595: PHI (r0v49 java.lang.String) = (r0v48 java.lang.String), (r0v53 java.lang.String) binds: [B:459:0x0572, B:467:0x0593] A[DONT_GENERATE, DONT_INLINE]
  0x0595: PHI (r3v29 com.tencent.mm.storage.i8) = (r3v28 com.tencent.mm.storage.i8), (r3v31 com.tencent.mm.storage.i8) binds: [B:459:0x0572, B:467:0x0593] A[DONT_GENERATE, DONT_INLINE]
  0x0595: PHI (r5v20 boolean) = (r5v19 boolean), (r5v22 boolean) binds: [B:459:0x0572, B:467:0x0593] A[DONT_GENERATE, DONT_INLINE]
  0x0595: PHI (r14v15 java.io.OutputStream) = (r14v14 java.io.OutputStream), (r14v17 java.io.OutputStream) binds: [B:459:0x0572, B:467:0x0593] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:530:0x05ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:534:0x049f A[EXC_TOP_SPLITTER, PHI: r7 r8 r12
  0x049f: PHI (r7v19 int) = (r7v16 int), (r7v23 int), (r7v23 int) binds: [B:420:0x049d, B:410:0x047d, B:412:0x0481] A[DONT_GENERATE, DONT_INLINE]
  0x049f: PHI (r8v19 java.io.ByteArrayOutputStream) = (r8v17 java.io.ByteArrayOutputStream), (r8v20 java.io.ByteArrayOutputStream), (r8v20 java.io.ByteArrayOutputStream) binds: [B:420:0x049d, B:410:0x047d, B:412:0x0481] A[DONT_GENERATE, DONT_INLINE]
  0x049f: PHI (r12v12 int) = (r12v10 int), (r12v16 int), (r12v16 int) binds: [B:420:0x049d, B:410:0x047d, B:412:0x0481] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v13, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r14v9, types: [int] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair M(rn0.q r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, java.lang.String r44, byte[] r45, java.lang.String r46, java.lang.String r47, java.lang.String r48, g73.a r49, boolean r50, java.lang.String r51) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1858
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.app.t0.M(rn0.q, java.lang.String, java.lang.String, java.lang.String, java.lang.String, byte[], java.lang.String, java.lang.String, java.lang.String, g73.a, boolean, java.lang.String):android.util.Pair");
    }

    public static void N(long j16, ms.b bVar) {
        i8 i8VarCh;
        l5.aa().m1(j16, 198L);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "setError rowid:%s, stack:%s", Long.valueOf(j16), new com.tencent.mm.sdk.platformtools.c4());
        d dVar = new d();
        l5.aa().get(j16, dVar);
        long j17 = dVar.field_msgInfoId;
        if (j17 > 0 && (i8VarCh = sn0.g0.ch(dVar.field_msgInfoTalker, j17)) != null && i8VarCh.getMsgId() == dVar.field_msgInfoId) {
            if (i8VarCh.S0() == 2 && i8VarCh.getType() == 1090519089 && i8VarCh.c2() == 0) {
                ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Ma(i8VarCh, dVar, 100, true);
                ((rd5.t0) rd5.t0.f344539d).g(new vz4.x(null, i8VarCh, 3));
            } else {
                i8VarCh.C1(5);
            }
            if (i8VarCh.getMsgId() > 0 && i8VarCh.J0() == 1 && bVar != null) {
                ms.a.e(i8VarCh.getMsgId(), bVar);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "record err msg, %s, %s, %s", Long.valueOf(i8VarCh.getMsgId()), Integer.valueOf(bVar.f306463a), bVar.f306464b);
            }
            ((k8) n8.b().v()).vb(i8VarCh.getMsgId(), i8VarCh, true);
        }
    }

    public static void O(i8 i8Var, String str) {
        if (sn0.g0.U0.h() || i8Var == null) {
            return;
        }
        i8Var.Q = str;
        i8Var.f253154r = true;
    }

    public static void P(nx4.c cVar, i8 i8Var, int i16, rn0.q qVar) {
        tw4.e1.z(cVar.g(), cVar.q().getString(i16), "", cVar.q().getString(R.string.wd), cVar.q().getString(R.string.sg), new k0(i8Var, cVar), new l0());
        i8 i8VarCh = sn0.g0.ch(i8Var.V0(), i8Var.getMsgId());
        ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Ma(i8VarCh, null, 101, true);
        i8VarCh.C1(5);
        ms.a.e(i8VarCh.getMsgId(), ms.a.d(-1));
        ((k8) n8.b().v()).vb(i8Var.getMsgId(), i8VarCh, true);
        ((rd5.t0) rd5.t0.f344539d).g(new vz4.x(qVar, i8VarCh, 5));
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x01b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean Q(java.lang.String r26, com.tencent.mm.storage.i8 r27) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.app.t0.Q(java.lang.String, com.tencent.mm.storage.i8):boolean");
    }

    public static void R(i8 i8Var, d dVar, u6 u6Var) {
        if (i8Var.q2()) {
            kp4.g.f293499a.a(null, i8Var);
        }
        if (dVar == null || i8Var.getType() != 1090519089) {
            l5.ma().d();
            return;
        }
        yt.u2 u2Var = (yt.u2) bv4.n0.c(yt.u2.class);
        String strV0 = i8Var.V0();
        ((xt.o) u2Var).getClass();
        if (bu0.z.f(strV0)) {
            i8Var.C1(2);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(i8Var.getMsgId(), i8Var, true);
            l5.ma().d();
        }
        if (((ep4.l) ((uv.h0) bv4.n0.c(uv.h0.class))).Fa()) {
            ((ep4.l) ((uv.h0) bv4.n0.c(uv.h0.class))).Na(i8Var.V0(), i8Var.getMsgId(), u6Var);
        } else {
            com.tencent.mm.modelbase.c3.d(new ep4.b(dVar).f66557f, new r0(dVar.field_msgInfoId, i8Var, dVar.systemRowid), false);
        }
    }

    public static d a(String str, rn0.q qVar, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", eo.k.c() + " summerbig buildUploadAttachInfo clientAppDataId:" + str + " attach file :" + str2, null);
        String strReplace = str2.replace("//", "/");
        if (!q7.d(strReplace) && strReplace.startsWith(vj0.b.Y())) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "summerbig Error attach path:%s", strReplace);
            return null;
        }
        d dVar = new d();
        dVar.field_totalLen = qVar.f347447l;
        dVar.field_fileFullPath = str2;
        dVar.field_sdkVer = qVar.f347419e;
        dVar.field_appId = qVar.f347415d;
        dVar.field_clientAppDataId = str;
        dVar.field_type = qVar.f347435i;
        dVar.field_status = 200L;
        dVar.field_isUpload = true;
        dVar.field_createTime = kc.a();
        dVar.field_lastModifyTime = kc.e();
        StringBuilder sb6 = new StringBuilder("");
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        dVar.field_mediaSvrId = sb6.toString();
        dVar.field_isUseCdn = 0;
        l5.aa().insert(dVar);
        eo.k.c();
        if (dVar.systemRowid >= 0) {
            return dVar;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", eo.k.c() + " summerbig uploadAttach insert appattach info failed :" + dVar.systemRowid, null);
        return null;
    }

    public static boolean b(String str) {
        return (x8.K0(str) || str.equals("0:0")) ? false : true;
    }

    public static int c(int i16) {
        switch (i16) {
            case -2130706383:
            case -2097151951:
            case -1879048191:
            case -1879048190:
            case -1879048189:
            case -1879048186:
            case -1879048185:
            case -1879048183:
            case -1879048176:
            case 74:
            case 83:
            case com.tencent.mm.plugin.appbrand.jsapi.picker.l.CTRL_INDEX /* 84 */:
            case 87:
            case PlayerException.EXCEPTION_IN_SEEK /* 95 */:
            case 102:
            case 103:
            case 1048625:
            case 16777265:
            case 268435505:
            case 285212721:
            case 301989937:
            case 318767153:
            case 335544369:
            case 352321585:
            case 369098801:
            case 385876017:
            case 402653233:
            case 419430449:
            case 436207665:
            case 452984881:
            case 469762097:
            case 486539313:
            case 503316529:
            case 520093745:
            case 536870961:
            case 536936497:
            case 553648177:
            case 587202609:
            case 603979825:
            case 687865905:
            case 704643121:
            case 738197553:
            case 754974769:
            case 771751985:
            case 805306417:
            case 822083633:
            case 838860849:
            case 855638065:
            case 905969713:
            case 922746929:
            case 939524145:
            case 973078577:
            case 974127153:
            case 975175729:
            case 976224305:
            case 977272881:
            case 978321457:
            case 979370033:
            case 1040187441:
            case 1077936177:
            case 1090519089:
            case 1107296305:
            case 1140850737:
            case 1157627953:
            case 1174405169:
            case 1191182385:
            case 1207959601:
            case 1224736817:
            case 1241514033:
            case 1409286193:
            case 1426063409:
            case 1442840625:
            case 1627390001:
            case 1895825457:
                return 49;
            default:
                return i16;
        }
    }

    public static void d(i8 i8Var, s0 s0Var) {
        rn0.q qVarU = rn0.q.u(i8Var.j());
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "parse msgContent error, %s", i8Var.j());
            return;
        }
        if (x8.K0(qVarU.f347459o) && !x8.K0(qVarU.K)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "msgContent format error, %s", i8Var.j());
            qVarU.f347459o = "" + qVarU.K.hashCode();
        }
        String str = qVarU.f347459o;
        if (u(i8Var, f(str, i8Var.getMsgId(), i8Var.V0())) || !Q(str, i8Var)) {
            return;
        }
        f178853a = new oh3.l0(i8Var.getMsgId(), i8Var.V0(), str, new o0(s0Var));
        n8.e().g(f178853a);
    }

    public static String e(String str, String str2, String str3) {
        String str4;
        z7 z7VarA = z7.a(str);
        String str5 = z7VarA.f199965f;
        if (str5 != null) {
            String strK = e8.k(str5, false, false);
            if (!str5.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        if (x8.K0(str2)) {
            str4 = str + "da_" + System.currentTimeMillis();
            if (!x8.K0(str3)) {
                str4 = str4 + "." + str3;
            }
        } else {
            if (!x8.K0(str3) && !str2.endsWith(str3)) {
                str2 = str2 + "." + str3;
            }
            str4 = str + str2;
            if (w6.k(str4)) {
                int i16 = 1;
                while (true) {
                    if (i16 >= 20) {
                        break;
                    }
                    if (!w6.k(str + i16 + "_" + str2)) {
                        str4 = str + i16 + "_" + str2;
                        break;
                    }
                    i16++;
                }
                if (i16 == 20) {
                    str4 = str + "da_" + System.currentTimeMillis();
                    if (!x8.K0(str3)) {
                        str4 = str4 + "." + str3;
                    }
                }
            }
        }
        try {
            if (new r6(str4).r().o().equalsIgnoreCase(new r6(z7.a(str)).o())) {
                return str4;
            }
            String str6 = str + "da_" + System.currentTimeMillis();
            if (!x8.K0(str2)) {
                str6 = str6 + str2;
            }
            if (!x8.K0(str3)) {
                str6 = str6 + "." + str3;
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppMsgLogic", "maybe DirTraversal attach. %s", str6);
            return str6;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppMsgLogic", e16, "", new Object[0]);
            String str7 = str + "da_" + System.currentTimeMillis();
            if (x8.K0(str3)) {
                return str7;
            }
            return str7 + "." + str3;
        }
    }

    public static d f(String str, long j16, String str2) {
        d dVarG = g(str);
        if (dVarG == null) {
            dVarG = l5.aa().R0(j16, str2);
        }
        if (dVarG != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "summerbig getAppAttachInfo info[%s], rowid[%d], isUpload[%b], fullpath[%s], totallen[%d], offset[%d], mediaSvrId[%s], mediaid[%s], msgid[%d], type[%d], stack[%s]", dVarG, Long.valueOf(dVarG.systemRowid), Boolean.valueOf(dVarG.field_isUpload), dVarG.field_fileFullPath, Long.valueOf(dVarG.field_totalLen), Long.valueOf(dVarG.field_offset), dVarG.field_mediaSvrId, dVarG.field_mediaId, Long.valueOf(dVarG.field_msgInfoId), Long.valueOf(dVarG.field_type), new com.tencent.mm.sdk.platformtools.c4());
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppMsgLogic", "summerbig getAppAttachInfo is null stack[%s]", new com.tencent.mm.sdk.platformtools.c4());
        }
        return dVarG;
    }

    public static d g(String str) {
        d dVar = new d();
        if (x8.K0(str)) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "getAppAttachInfoByAttachId %s", str);
        long jU = x8.U(str, -1L);
        if (jU != -1) {
            l5.aa().get(jU, dVar);
            if (dVar.systemRowid != jU && ((dVar = l5.aa().O0(str)) == null || !dVar.field_mediaSvrId.equals(str))) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "summerbig getAppAttachInfoByAttachId set appAttachInfo null 1", null);
                dVar = null;
            }
        } else {
            dVar = l5.aa().O0(str);
            if (dVar == null || !dVar.field_mediaSvrId.equals(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "summerbig getAppAttachInfoByAttachId set appAttachInfo null 2", null);
                dVar = null;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "getAppAttachInfoByAttachId %s id %s", str, Long.valueOf(jU));
        return dVar;
    }

    public static d h(String str, long j16, String str2, int i16, String str3, String str4, long j17, boolean z16) {
        d dVar = new d();
        dVar.field_fileFullPath = str;
        dVar.field_appId = str3;
        dVar.field_sdkVer = i16;
        dVar.field_mediaSvrId = str4;
        dVar.field_totalLen = j17;
        StringBuilder sb6 = new StringBuilder("getFileSendStatus: isSend = ");
        sb6.append(z16);
        sb6.append(", stack = ");
        boolean z17 = x8.f182599a;
        sb6.append(new com.tencent.mm.sdk.platformtools.c4());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilePreviewUtil", sb6.toString(), null);
        dVar.field_status = 101;
        dVar.field_isUpload = false;
        dVar.field_createTime = kc.a();
        dVar.field_lastModifyTime = kc.e();
        dVar.field_msgInfoId = j16;
        dVar.field_msgInfoTalker = str2;
        dVar.field_netTimes = 0L;
        return dVar;
    }

    public static d i(i8 i8Var) {
        rn0.q qVarU = rn0.q.u(i8Var.j());
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "parse msgContent error, %s", i8Var.j());
            return null;
        }
        if (x8.K0(qVarU.f347459o) && !x8.K0(qVarU.K)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "msgContent format error, %s", i8Var.j());
            qVarU.f347459o = "" + qVarU.K.hashCode();
        }
        String str = qVarU.f347459o;
        d dVarF = f(str, i8Var.getMsgId(), i8Var.V0());
        if (dVarF != null) {
            return dVarF;
        }
        Q(str, i8Var);
        return f(str, i8Var.getMsgId(), i8Var.V0());
    }

    public static String j() {
        return q7.b("attachment") + '/';
    }

    public static String k() {
        return q7.b("attachment") + '/';
    }

    public static String l(i8 i8Var) {
        if (i8Var == null) {
            return "";
        }
        bn4.b bVar = new bn4.b();
        bVar.fromXml(i8Var.j());
        int i16 = bVar.f17155e;
        return (((qn4.d) bVar.getCustom(i16 + 30)) == null || ((qn4.d) bVar.getCustom(i16 + 30)).m() == null) ? "" : ((qn4.d) bVar.getCustom(i16 + 30)).m().k();
    }

    public static int m(boolean z16) {
        StringBuilder sb6 = new StringBuilder("getFileSendStatus: isSend = ");
        sb6.append(z16);
        sb6.append(", stack = ");
        boolean z17 = x8.f182599a;
        sb6.append(new com.tencent.mm.sdk.platformtools.c4());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilePreviewUtil", sb6.toString(), null);
        return 101;
    }

    public static u6 n(String str, String str2) throws NumberFormatException {
        u6 u6Var = new u6();
        if (!x8.K0(str) && !x8.K0(str2)) {
            try {
                i8 i8VarH2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().H2(str2, Long.parseLong(str));
                u6Var.f314488c = i8VarH2.V0();
                u6Var.f314487b = i8VarH2.getMsgId();
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppMsgLogic", "parseLong error, %s", str);
            }
        }
        return u6Var;
    }

    public static d o(i8 i8Var, String str) {
        d dVarG = g(str);
        if (dVarG != null) {
            return dVarG;
        }
        s(i8Var.getMsgId(), i8Var.V0(), i8Var.j(), null);
        return g(str);
    }

    public static int p(rn0.q qVar) {
        int i16;
        if (qVar == null) {
            return 49;
        }
        int i17 = qVar.f347435i;
        int i18 = qVar.I;
        int i19 = qVar.Z;
        int i26 = qVar.f347404a0;
        int i27 = qVar.f347501y1;
        int i28 = qVar.E1;
        if (i17 == 76) {
            return 1040187441;
        }
        if (i17 == 92) {
            return 1409286193;
        }
        if (i17 == 93) {
            return 1426063409;
        }
        if (i17 == 118) {
            return 1442840625;
        }
        if (i17 == 3) {
            y50.r0 r0Var = (y50.r0) bv4.n0.c(y50.r0.class);
            String str = qVar.f347415d;
            ((x50.o0) r0Var).getClass();
            if (da3.j2.i(str) || "wx485a97c844086dc9".equals(qVar.f347415d)) {
                return 1040187441;
            }
        }
        if (i17 == 116) {
            return 1191182385;
        }
        if (i19 == 4 || i26 != 0) {
            return 318767153;
        }
        if (i17 == 2001) {
            if (i18 == 1 || i28 == 1) {
                return 469762097;
            }
            return i27 == 4 ? 503316529 : 436207665;
        }
        if (i17 == 2002) {
            return 536870961;
        }
        if (i17 == 2003) {
            return 536936497;
        }
        if (i17 == 66) {
            return 905969713;
        }
        if (i18 == 1) {
            return i17 == 21 ? -1879048185 : 285212721;
        }
        if (i18 == 2) {
            return i17 == 21 ? -1879048183 : 301989937;
        }
        if (i18 == 3) {
            return i17 == 21 ? -1879048176 : -1879048189;
        }
        if (i18 == 4) {
            return i17 == 21 ? -1879048183 : -1879048190;
        }
        if (i18 == 5) {
            return -1879048191;
        }
        if (i18 == 17) {
            return -1879048186;
        }
        if (i17 == 1) {
            return 16777265;
        }
        if (i17 == 2) {
            return 268435505;
        }
        if (i17 == 16) {
            return 452984881;
        }
        if (i17 == 17) {
            return -1879048186;
        }
        if (i17 != 33) {
            if (i17 == 34) {
                return 520093745;
            }
            if (i17 == 59) {
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_entry, 0) == 1) {
                    return 838860849;
                }
                return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_no_support_share_switch, 0) == 1 ? 49 : 838860849;
            }
            if (i17 == 60) {
                return 855638065;
            }
            if (i17 == 62) {
                return 922746929;
            }
            if (i17 == 63) {
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_entry, 0) == 1) {
                    return 973078577;
                }
                return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_no_support_share_switch, 0) == 1 ? 49 : 973078577;
            }
            switch (i17) {
                case 6:
                    return 1090519089;
                case 8:
                    return 1048625;
                case 10:
                    return 335544369;
                case 13:
                    return 369098801;
                case 20:
                    return 402653233;
                case 36:
                    break;
                case 50:
                    if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_entry, 0) == 1) {
                        return 771751985;
                    }
                    return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_no_support_share_switch, 0) == 1 ? 49 : 771751985;
                case 51:
                    if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_entry, 0) == 1) {
                        return 754974769;
                    }
                    return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_no_support_share_switch, 0) == 1 ? 49 : 754974769;
                case 52:
                    if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_entry, 0) == 1) {
                        return 788529201;
                    }
                    return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_no_support_share_switch, 0) == 1 ? 49 : 788529201;
                case 53:
                    return 805306417;
                case 54:
                    rn0.f fVar = (rn0.f) qVar.x(rn0.f.class);
                    return (fVar == null || fVar.f347265l == null) ? 49 : 486539313;
                case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                    return 822083633;
                case 65:
                    if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_entry, 0) == 1) {
                        return 989855793;
                    }
                    return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_no_support_share_switch, 0) == 1 ? 49 : 989855793;
                case 69:
                    return 939524145;
                case TPCodecParamers.TP_PROFILE_H264_MAIN /* 77 */:
                    return 1074790449;
                case 94:
                    return 976224305;
                case PlayerException.EXCEPTION_IN_SEEK /* 95 */:
                    return 1080033329;
                case PlayerException.EXCEPTION_IN_SETAUDIOEFFECT /* 96 */:
                    return 977272881;
                case 101:
                    return 1140850737;
                case 105:
                    return 1157627953;
                case 106:
                    if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_entry, 0) == 1) {
                        return 1174405169;
                    }
                    return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_no_support_share_switch, 0) == 1 ? 49 : 1174405169;
                case 109:
                    return 1627390001;
                case 111:
                    return 978321457;
                case 112:
                    return 1081081905;
                case 113:
                    return 979370033;
                case 114:
                    return 1895825457;
                case 115:
                    return -2130706383;
                case 119:
                    return 1207959601;
                case 120:
                    return 1224736817;
                case 124:
                    return -2113929167;
                case 126:
                    return -2097151951;
                case 128:
                    return -2080374735;
                case 129:
                    if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_entry, 0) == 1) {
                        return 1241514033;
                    }
                    return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_no_support_share_switch, 0) == 1 ? 49 : 1241514033;
                case 2000:
                case TXLiveConstants.PLAY_EVT_CHANGE_ROTATION /* 2011 */:
                    return 419430449;
                case 671088689:
                    return 671088689;
                default:
                    switch (i17) {
                        case 46:
                            return 687865905;
                        case 47:
                            return 704643121;
                        case 48:
                            return 738197553;
                        default:
                            switch (i17) {
                                case 71:
                                    if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_entry, 0) == 1) {
                                        return 1023410225;
                                    }
                                    return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_no_support_share_switch, 0) == 1 ? 49 : 1023410225;
                                case 72:
                                    if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_entry, 0) == 1) {
                                        return 1006633009;
                                    }
                                    return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_no_support_share_switch, 0) == 1 ? 49 : 1006633009;
                                case com.tencent.mm.plugin.appbrand.jsapi.share.h.CTRL_INDEX /* 73 */:
                                    if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_entry, 0) == 1) {
                                        return 956301361;
                                    }
                                    return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_no_support_share_switch, 0) == 1 ? 49 : 956301361;
                                case 74:
                                    return 1090519089;
                                case 75:
                                    int iB = pp2.h4.b(qVar.D2, qVar.A2);
                                    if (iB == 2) {
                                        return 1057030193;
                                    }
                                    if (iB == 3) {
                                        return 1023541297;
                                    }
                                    if (iB == 4 || iB == 5) {
                                        return 1023606833;
                                    }
                                    if (iB != 6) {
                                        return iB != 100000000 ? 49 : 1023475761;
                                    }
                                    return 1023672369;
                                default:
                                    switch (i17) {
                                        case 80:
                                            return 1075839025;
                                        case 81:
                                            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_entry, 0) == 1) {
                                                return 1076887601;
                                            }
                                            return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_no_support_share_switch, 0) == 1 ? 49 : 1076887601;
                                        case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                                            return 974127153;
                                        default:
                                            switch (i17) {
                                                case 87:
                                                    return 1107296305;
                                                case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                                                    return 975175729;
                                                case PlayerException.EXCEPTION_IN_CHECK_STATE /* 89 */:
                                                    return 1078984753;
                                                default:
                                                    return 49;
                                            }
                                    }
                            }
                    }
            }
        }
        rn0.a aVar = (rn0.a) qVar.x(rn0.a.class);
        if (aVar != null && aVar.f347162b && ((i16 = qVar.f347438i2) == 2 || i16 == 3)) {
            return 553648177;
        }
        return (aVar == null || !((aVar.f347165e || aVar.O) && qVar.f347438i2 == 3)) ? 49 : 587202609;
    }

    public static Pair q(String str) {
        rn0.q qVarU = rn0.q.u(str);
        if (qVarU == null) {
            return new Pair(0, "");
        }
        int i16 = qVarU.f347435i;
        if (i16 == 2000 || i16 == 2001) {
            String str2 = qVarU.f347473r1;
            if (str2 != null && !str2.isEmpty()) {
                return new Pair(Integer.valueOf(i16), qVarU.f347473r1);
            }
            String str3 = qVarU.K0;
            if (str3 != null && !str3.isEmpty()) {
                return new Pair(Integer.valueOf(i16), qVarU.J0);
            }
            String str4 = qVarU.f347497x1;
            if (str4 != null && !str4.isEmpty()) {
                return new Pair(Integer.valueOf(i16), qVarU.f347497x1);
            }
        } else if (i16 == 115) {
            qn4.c cVar = new qn4.c();
            cVar.fromXml(str);
            bn4.b bVarM = cVar.m();
            if (bVarM == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "getMsgKey, ecsGiftAppMsg is null", null);
                return new Pair(0, "");
            }
            cn4.a aVar = (cn4.a) bVarM.getCustom(bVarM.f17155e + 64);
            if (aVar != null) {
                return new Pair(Integer.valueOf(i16), aVar.w());
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "getMsgKey, ecsGiftAppMsgInfo is null", null);
            return new Pair(0, "");
        }
        return new Pair(0, "");
    }

    public static int r(String str) {
        rn0.q qVarU = rn0.q.u(str);
        if (qVarU == null || !b(qVarU.f347459o)) {
            return -1;
        }
        d dVar = new d();
        long jU = x8.U(qVarU.f347459o, -1L);
        if (jU != -1) {
            l5.aa().get(jU, dVar);
            if (dVar.systemRowid != jU && ((dVar = l5.aa().O0(qVarU.f347459o)) == null || !dVar.field_mediaSvrId.equals(qVarU.f347459o))) {
                return -1;
            }
        } else {
            dVar = l5.aa().O0(qVarU.f347459o);
            if (dVar == null || !dVar.field_mediaSvrId.equals(qVarU.f347459o)) {
                return -1;
            }
        }
        long j16 = dVar.field_totalLen;
        if (j16 == 0) {
            return -1;
        }
        return (int) ((dVar.field_offset * 100) / j16);
    }

    public static String s(long j16, String str, String str2, String str3) {
        String strE = str3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "summerbig initDownloadAttach msgLocalId[%d], msgXml[%s], downloadPath[%s]", Long.valueOf(j16), str2, strE);
        rn0.q qVarU = rn0.q.u(str2);
        if (qVarU == null) {
            return null;
        }
        if (strE == null) {
            strE = e(k(), qVarU.f347423f, qVarU.f347455n);
        }
        String str4 = strE;
        if (x8.K0(qVarU.f347459o) && !x8.K0(qVarU.K)) {
            qVarU.f347459o = "" + qVarU.K.hashCode();
        }
        int i16 = qVarU.f347419e;
        String str5 = qVarU.f347415d;
        String str6 = qVarU.f347459o;
        t(str4, j16, str, i16, str5, str6, qVarU.f347447l, qVarU.f347435i, qVarU.S, qVarU.f347479t);
        return str6;
    }

    public static String t(String str, long j16, String str2, int i16, String str3, String str4, long j17, int i17, String str5, int i18) {
        d dVar = new d();
        dVar.field_fileFullPath = str;
        dVar.field_appId = str3;
        dVar.field_sdkVer = i16;
        dVar.field_mediaSvrId = str4;
        dVar.field_totalLen = j17;
        m(false);
        dVar.field_status = 101;
        dVar.field_isUpload = false;
        dVar.field_createTime = kc.a();
        dVar.field_lastModifyTime = kc.e();
        dVar.field_msgInfoId = j16;
        dVar.field_msgInfoTalker = str2;
        dVar.field_netTimes = 0L;
        dVar.field_type = i17;
        Boolean boolValueOf = Boolean.valueOf(l5.aa().insert(dVar));
        Long lValueOf = Long.valueOf(dVar.systemRowid);
        Long lValueOf2 = Long.valueOf(dVar.field_totalLen);
        Long lValueOf3 = Long.valueOf(dVar.field_type);
        Integer numValueOf = Integer.valueOf(i18);
        Long lValueOf4 = Long.valueOf(j16);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "summerbig initDownloadAttach ret[%b], rowid[%d], field_totalLen[%d], type[%d], isLargeFile[%d], destFile[%s], msgLocalId[%s], stack[%s]", boolValueOf, lValueOf, lValueOf2, lValueOf3, numValueOf, str, lValueOf4, new com.tencent.mm.sdk.platformtools.c4());
        return str4;
    }

    public static boolean u(i8 i8Var, d dVar) {
        if (dVar == null || !w6.k(dVar.field_fileFullPath)) {
            return false;
        }
        return dVar.y0() || (i8Var.J0() == 1 && dVar.field_isUpload);
    }

    public static boolean v(int i16) {
        switch (i16) {
            case -1879048191:
            case -1879048190:
            case -1879048189:
                return true;
            default:
                return false;
        }
    }

    public static String w(rn0.q qVar, WXMediaMessage wXMediaMessage, String str, a aVar) throws Throwable {
        com.tencent.mm.pluginsdk.ui.tools.h0 h0Var;
        int i16;
        eo.k.c();
        int i17 = wXMediaMessage.sdkVer;
        wXMediaMessage.mediaObject.type();
        qVar.f347419e = wXMediaMessage.sdkVer;
        qVar.f347423f = wXMediaMessage.title;
        qVar.f347427g = wXMediaMessage.description;
        qVar.W = wXMediaMessage.mediaTagName;
        qVar.X = wXMediaMessage.messageAction;
        qVar.Y = wXMediaMessage.messageExt;
        WXMediaMessage.IMediaObject iMediaObject = wXMediaMessage.mediaObject;
        qVar.f347435i = iMediaObject.type();
        if (aVar != null && !x8.K0(aVar.f178587d)) {
            rn0.l lVar = (rn0.l) qVar.x(rn0.l.class);
            rn0.l lVar2 = lVar != null ? lVar : new rn0.l();
            lVar2.f347353d = aVar.f178587d;
            lVar2.f347351b = wXMediaMessage.thumbDataHash;
            WXMediaMessage.IMediaObject iMediaObject2 = wXMediaMessage.mediaObject;
            if (iMediaObject2 instanceof WXMusicVideoObject) {
                lVar2.f347352c = ((WXMusicVideoObject) iMediaObject2).hdAlbumThumbFileHash;
            }
            if (lVar == null) {
                qVar.f(lVar2);
            }
        }
        int i18 = qVar.f347435i;
        if (i18 == 7) {
            WXAppExtendObject wXAppExtendObject = (WXAppExtendObject) iMediaObject;
            qVar.f347467q = wXAppExtendObject.extInfo;
            if (!x8.M0(wXAppExtendObject.fileData)) {
                eo.k.c();
                byte[] bArr = wXAppExtendObject.fileData;
                int length = bArr.length;
                qVar.f347447l = bArr.length;
                return C(bArr);
            }
            qVar.f347447l = w6.l(wXAppExtendObject.filePath);
            eo.k.c();
            String str2 = wXAppExtendObject.filePath;
            if (qVar.f347447l <= 0) {
                return null;
            }
            qVar.f347455n = w6.o(str2);
            return wXAppExtendObject.filePath;
        }
        if (i18 == 49) {
            int i19 = ((WXWeWorkObject) iMediaObject).subType;
            qVar.f347435i = (i19 == 1 || i19 == 2) ? 19 : -1;
            return null;
        }
        if (i18 == 6) {
            WXFileObject wXFileObject = (WXFileObject) iMediaObject;
            if (!x8.M0(wXFileObject.fileData)) {
                eo.k.c();
                byte[] bArr2 = wXFileObject.fileData;
                int length2 = bArr2.length;
                qVar.f347447l = bArr2.length;
                return C(bArr2);
            }
            qVar.f347447l = w6.l(wXFileObject.filePath);
            eo.k.c();
            String str3 = wXFileObject.filePath;
            if (qVar.f347447l <= 0) {
                return null;
            }
            String strO = w6.o(str3);
            qVar.f347455n = strO;
            if (x8.K0(strO)) {
                qVar.f347455n = w6.o(wXMediaMessage.title);
            }
            return wXFileObject.filePath;
        }
        if (i18 == 2) {
            WXImageObject wXImageObject = (WXImageObject) iMediaObject;
            if (!x8.M0(wXImageObject.imageData)) {
                eo.k.c();
                byte[] bArr3 = wXImageObject.imageData;
                int length3 = bArr3.length;
                qVar.f347447l = bArr3.length;
                return C(bArr3);
            }
            if (x8.K0(wXImageObject.imagePath)) {
                return null;
            }
            qVar.f347447l = w6.l(wXImageObject.imagePath);
            eo.k.c();
            String str4 = wXImageObject.imagePath;
            if (qVar.f347447l > 0) {
                qVar.f347455n = w6.o(str4);
                String strO2 = new r6(n8.b().d(), "appmsg_img_" + System.currentTimeMillis()).o();
                BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(wXImageObject.imagePath);
                if (optionsJ0 != null && optionsJ0.outWidth > 0 && optionsJ0.outHeight > 0) {
                    if (nt0.w1.a(wXImageObject.imagePath, "", true)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "this picture can send raw image but must copy [%s] to [%s]", wXImageObject.imagePath, strO2);
                        if (w6.d(wXImageObject.imagePath, strO2, false) >= 0) {
                            return strO2;
                        }
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppMsgLogic", "copy file error path[%s, %s]", wXImageObject.imagePath, strO2);
                        return null;
                    }
                    if (optionsJ0.outWidth > 960 || optionsJ0.outHeight > 960) {
                        Bitmap bitmapO = com.tencent.mm.sdk.platformtools.x.O(wXImageObject.imagePath, TAVPlayer.VIDEO_PLAYER_HEIGHT, TAVPlayer.VIDEO_PLAYER_HEIGHT, false);
                        if (bitmapO == null) {
                            return null;
                        }
                        try {
                            com.tencent.mm.sdk.platformtools.x.z0(bitmapO, 100, Bitmap.CompressFormat.JPEG, strO2, true);
                        } catch (IOException e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppMsgLogic", e16, "", new Object[0]);
                            return null;
                        }
                    } else if (w6.d(wXImageObject.imagePath, strO2, false) < 0) {
                        return null;
                    }
                    return strO2;
                }
                Object[] objArr = new Object[3];
                objArr[0] = Boolean.valueOf(optionsJ0 == null);
                objArr[1] = Integer.valueOf(optionsJ0 == null ? -1 : optionsJ0.outWidth);
                objArr[2] = Integer.valueOf(optionsJ0 == null ? -1 : optionsJ0.outHeight);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "options is null! %B, bitmapWidth = %d, bitmapHeight = %d", objArr);
            }
            return null;
        }
        if (i18 == 3) {
            WXMusicObject wXMusicObject = (WXMusicObject) iMediaObject;
            qVar.f347439j = wXMusicObject.musicUrl;
            qVar.f347443k = wXMusicObject.musicLowBandUrl;
            qVar.U = wXMusicObject.musicDataUrl;
            qVar.V = wXMusicObject.musicLowBandDataUrl;
            com.tencent.mm.pluginsdk.ui.tools.i0 i0Var = new com.tencent.mm.pluginsdk.ui.tools.i0();
            i0Var.f181228b = wXMusicObject.songAlbumUrl;
            i0Var.f181229c = wXMusicObject.songLyric;
            qVar.f(i0Var);
            return null;
        }
        if (i18 == 76) {
            WXMusicVideoObject wXMusicVideoObject = (WXMusicVideoObject) iMediaObject;
            String str5 = wXMusicVideoObject.hdAlbumThumbFilePath;
            if (w6.k(str5)) {
                byte[] bArrDa = ((s74.m0) ((qa0.t) bv4.n0.c(qa0.t.class))).da(w6.O(str5, 0, -1));
                if (bArrDa != null) {
                    wXMediaMessage.thumbData = bArrDa;
                }
            }
            qVar.f347439j = wXMusicVideoObject.musicUrl;
            qVar.U = wXMusicVideoObject.musicDataUrl;
            com.tencent.mm.pluginsdk.ui.tools.i0 i0Var2 = new com.tencent.mm.pluginsdk.ui.tools.i0();
            i0Var2.f181228b = aVar != null ? aVar.f178586c : "";
            i0Var2.f181234h = wXMusicVideoObject.singerName;
            i0Var2.f181235i = wXMusicVideoObject.albumName;
            i0Var2.f181229c = wXMusicVideoObject.songLyric;
            i0Var2.f181236j = wXMusicVideoObject.musicGenre;
            i0Var2.f181237k = String.valueOf(wXMusicVideoObject.issueDate);
            i0Var2.f181238l = wXMusicVideoObject.identification;
            i0Var2.f181240n = wXMusicVideoObject.duration;
            i0Var2.f181239m = qVar.Y;
            i0Var2.f181241o = wXMusicVideoObject.musicOperationUrl;
            WXMusicVipInfo wXMusicVipInfo = wXMusicVideoObject.musicVipInfo;
            i0Var2.f181242p = wXMusicVipInfo != null ? iv0.m.e(wXMusicVipInfo.musicId) : "";
            Object[] objArr2 = new Object[4];
            objArr2[0] = wXMusicVideoObject.singerName;
            objArr2[1] = Boolean.valueOf(wXMusicVideoObject.musicVipInfo != null);
            objArr2[2] = wXMusicVideoObject.identification;
            objArr2[3] = qVar.Y;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "share music mv to chatting, singerName:%s, musicVipInfo is valid:%b, identification: %s, extInfo: %s", objArr2);
            qVar.f(i0Var2);
            return null;
        }
        if (i18 == 4) {
            WXVideoObject wXVideoObject = (WXVideoObject) iMediaObject;
            qVar.f347439j = wXVideoObject.videoUrl;
            qVar.f347443k = wXVideoObject.videoLowBandUrl;
            return null;
        }
        if (i18 == 5 || i18 == 54 || i18 == 69) {
            WXWebpageObject wXWebpageObject = (WXWebpageObject) iMediaObject;
            qVar.f347439j = wXWebpageObject.webpageUrl;
            if (!x8.K0(wXWebpageObject.extInfo)) {
                qVar.f347467q = wXWebpageObject.extInfo;
            }
            if (!x8.K0(wXWebpageObject.canvasPageXml)) {
                qVar.f347506z2 = wXWebpageObject.canvasPageXml;
            }
            if (qVar.f347435i != 69 || !(wXWebpageObject instanceof lv2.b)) {
                return null;
            }
            lv2.b bVar = (lv2.b) wXWebpageObject;
            lv2.a aVar2 = new lv2.a();
            aVar2.f300858b = bVar.f300867a;
            aVar2.f300859c = bVar.f300868b;
            aVar2.f300860d = bVar.f300869c;
            aVar2.f300861e = bVar.f300870d;
            aVar2.f300862f = bVar.f300871e;
            aVar2.f300863g = bVar.f300872f;
            aVar2.f300864h = bVar.f300873g;
            aVar2.f300865i = bVar.f300874h;
            aVar2.f300866j = bVar.f300875i;
            qVar.f(aVar2);
            return null;
        }
        if (i18 == 36 || i18 == 46 || i18 == 48) {
            WXMiniProgramObject wXMiniProgramObject = (WXMiniProgramObject) iMediaObject;
            qVar.f347430g2 = wXMiniProgramObject.userName;
            qVar.f347426f2 = wXMiniProgramObject.path;
            qVar.f347439j = wXMiniProgramObject.webpageUrl;
            h21.b5 b5VarDa = ((h21.m3) ((com.tencent.mm.plugin.appbrand.service.z4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.z4.class))).da(wXMiniProgramObject.userName);
            if (b5VarDa == null) {
                return null;
            }
            if (b5VarDa.F0() != null) {
                qVar.f347498x2 = b5VarDa.F0().f73023d;
            }
            qVar.f347502y2 = b5VarDa.field_brandIconURL;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", "add appbrand version and appbrand icon url : %d, %s", Integer.valueOf(qVar.f347498x2), qVar.f347502y2);
            return null;
        }
        if (i18 == 1) {
            qVar.f347423f = ((WXTextObject) iMediaObject).text;
            if (aVar == null || (i16 = aVar.f178590g) <= 0) {
                return null;
            }
            tn0.c cVar = new tn0.c();
            cVar.f365972b = i16;
            qVar.f(cVar);
            return null;
        }
        if (i18 == 8) {
            WXEmojiObject wXEmojiObject = (WXEmojiObject) iMediaObject;
            if (!x8.M0(wXEmojiObject.emojiData)) {
                eo.k.c();
                byte[] bArr4 = wXEmojiObject.emojiData;
                int length4 = bArr4.length;
                qVar.f347447l = bArr4.length;
                return C(bArr4);
            }
            if (x8.K0(wXEmojiObject.emojiPath)) {
                qVar.f347463p = str;
                return null;
            }
            qVar.f347447l = w6.l(wXEmojiObject.emojiPath);
            eo.k.c();
            String str6 = wXEmojiObject.emojiPath;
            if (qVar.f347447l <= 0) {
                return null;
            }
            qVar.f347455n = w6.o(str6);
            return wXEmojiObject.emojiPath;
        }
        if (i18 == 15) {
            WXEmojiSharedObject wXEmojiSharedObject = (WXEmojiSharedObject) iMediaObject;
            qVar.f347499y = wXEmojiSharedObject.thumburl;
            qVar.f347444k0 = wXEmojiSharedObject.packageflag;
            qVar.f347440j0 = wXEmojiSharedObject.packageid;
            qVar.I = 8;
            qVar.f347439j = wXEmojiSharedObject.url;
            return null;
        }
        if (i18 == 13) {
            WXEmojiSharedObject wXEmojiSharedObject2 = (WXEmojiSharedObject) iMediaObject;
            qVar.f347499y = wXEmojiSharedObject2.thumburl;
            qVar.f347444k0 = wXEmojiSharedObject2.packageflag;
            qVar.f347440j0 = wXEmojiSharedObject2.packageid;
            qVar.I = 8;
            qVar.f347439j = wXEmojiSharedObject2.url;
            return null;
        }
        if (i18 == 68) {
            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
            if (iMediaObject instanceof WXLiteAppObject) {
                WXLiteAppObject wXLiteAppObject = (WXLiteAppObject) iMediaObject;
                h0Var = new com.tencent.mm.pluginsdk.ui.tools.h0();
                h0Var.f181205b = wXLiteAppObject.userName;
                h0Var.f181206c = wXLiteAppObject.path;
                h0Var.f181207d = wXLiteAppObject.query;
                h0Var.f181208e = wXLiteAppObject.source;
                if (iMediaObject instanceof m03.a) {
                    m03.a aVar3 = (m03.a) wXLiteAppObject;
                    h0Var.f181209f = aVar3.f301660a;
                    h0Var.f181210g = aVar3.f301661b;
                    h0Var.f181211h = aVar3.f301662c;
                    h0Var.f181212i = aVar3.f301663d;
                    if (qy1.d.g().c(new RepairerConfigMvvmItem_AskShare()) == 1) {
                        h0Var.f181213j = aVar3.f301664e;
                        h0Var.f181215l = aVar3.f301665f;
                    }
                }
            } else {
                h0Var = null;
            }
            if (h0Var != null) {
                qVar.f347439j = ((WXLiteAppObject) iMediaObject).webpageUrl;
                qVar.f(h0Var);
            }
            qVar.I = 0;
            return null;
        }
        if (i18 == 25) {
            WXDesignerSharedObject wXDesignerSharedObject = (WXDesignerSharedObject) iMediaObject;
            qVar.f347499y = wXDesignerSharedObject.thumburl;
            qVar.f347439j = wXDesignerSharedObject.url;
            qVar.K1 = wXDesignerSharedObject.designerUIN;
            qVar.L1 = wXDesignerSharedObject.designerName;
            qVar.M1 = wXDesignerSharedObject.designerRediretctUrl;
            qVar.I = 18;
            return null;
        }
        if (i18 == 27 || i18 == 26) {
            WXEmojiPageSharedObject wXEmojiPageSharedObject = (WXEmojiPageSharedObject) iMediaObject;
            String str7 = wXEmojiPageSharedObject.iconUrl;
            qVar.f347499y = str7;
            qVar.f347439j = wXEmojiPageSharedObject.url;
            qVar.N1 = wXEmojiPageSharedObject.tid;
            qVar.O1 = wXEmojiPageSharedObject.title;
            qVar.P1 = wXEmojiPageSharedObject.desc;
            qVar.Q1 = str7;
            qVar.R1 = wXEmojiPageSharedObject.secondUrl;
            qVar.S1 = wXEmojiPageSharedObject.pageType;
            qVar.I = 20;
            return null;
        }
        if (i18 == 97) {
            s.e.a(iMediaObject);
            throw null;
        }
        if (i18 != 101) {
            return null;
        }
        WXNativeGamePageObject wXNativeGamePageObject = (WXNativeGamePageObject) iMediaObject;
        com.tencent.mm.pluginsdk.ui.tools.g0 g0Var = new com.tencent.mm.pluginsdk.ui.tools.g0();
        qVar.f347439j = "https://support.weixin.qq.com/update/";
        LiteAppBizDataInfo liteAppBizDataInfo = aVar.f178589f;
        if (liteAppBizDataInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "johnjh msg gamepageobject or liteappbizdatainfo is null", null);
            return null;
        }
        com.tencent.mm.pluginsdk.ui.tools.h0 h0Var2 = new com.tencent.mm.pluginsdk.ui.tools.h0();
        h0Var2.f181205b = liteAppBizDataInfo.f133650d;
        h0Var2.f181206c = liteAppBizDataInfo.f133651e;
        h0Var2.f181207d = liteAppBizDataInfo.f133652f;
        h0Var2.f181208e = liteAppBizDataInfo.f133654h.intValue();
        qVar.f(h0Var2);
        LiteAppBizDataInfo liteAppBizDataInfo2 = aVar.f178589f;
        g0Var.f181181b = liteAppBizDataInfo2.f133653g;
        g0Var.f181182c = liteAppBizDataInfo2.f133655i;
        if (wXNativeGamePageObject.isVideo) {
            g0Var.f181186g = 1;
        } else {
            g0Var.f181186g = 0;
        }
        g0Var.f181187h = wXNativeGamePageObject.videoDuration;
        g0Var.f181185f = wXNativeGamePageObject.shareData;
        g0Var.f181184e = aVar.f178588e;
        g0Var.f181188i = 0;
        qVar.f(g0Var);
        return null;
    }

    public static int x(long j16, String str, String str2) {
        d dVarR0 = l5.aa().R0(j16, str);
        if (dVarR0 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "ERR:" + eo.k.c() + " getinfo failed: " + str2, null);
            return -1;
        }
        long j17 = dVarR0.field_status;
        m(true);
        if (j17 != 101) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "ERR:" + eo.k.c() + " get status failed: " + str2 + " status:" + dVarR0.field_status, null);
            return -1;
        }
        if (!x8.K0(dVarR0.field_clientAppDataId) || x8.K0(dVarR0.field_mediaSvrId)) {
            dVarR0.field_status = 105L;
        } else {
            dVarR0.field_status = 102L;
        }
        dVarR0.field_lastModifyTime = kc.e();
        l5.aa().update(dVarR0, new String[0]);
        if (((gs.g) ((hs.z) bv4.n0.c(hs.z.class))).Fa()) {
            hs.z zVar = (hs.z) bv4.n0.c(hs.z.class);
            String clientAppId = dVarR0.field_clientAppDataId;
            ((gs.g) zVar).getClass();
            kotlin.jvm.internal.o.g(clientAppId, "clientAppId");
            if (wk5.i0.w(clientAppId, "newSendFile", false)) {
                hs.y yVar = (hs.y) bv4.n0.c(hs.y.class);
                g73.a aVar = new g73.a(j16, str);
                ((gs.e) yVar).getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsg.AppMsgFeatureService", "cancelTask " + aVar, null);
                oh5.g gVar = ys.e0.f439014m;
                gs.e eVar = (gs.e) bv4.n0.c(gs.e.class);
                ug0.f fVar = ug0.g.f372751e;
                kotlin.jvm.internal.o.d(eVar);
                ys.e0 e0Var = (ys.e0) fVar.a(eVar, ys.e0.class);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsg.FileAsyncSendFSC", "cancelTask " + aVar, null);
                kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                zs4.c cVar = (zs4.c) ((ConcurrentHashMap) ((oh5.n) ys.e0.f439014m).getValue()).get(aVar.toString());
                i73.k kVar = cVar != null ? (i73.k) cVar.get() : null;
                h0Var.f292782d = kVar;
                if (kVar != null) {
                    ((i73.c) kVar).k();
                }
                us4.i.d((SequenceLifecycleScope) ((oh5.n) e0Var.f439017h).getValue(), null, new ys.u(aVar, h0Var, null), 1, null);
                oh5.g gVar2 = ys.k.f439035i;
                gs.e eVar2 = (gs.e) bv4.n0.c(gs.e.class);
                kotlin.jvm.internal.o.d(eVar2);
                us4.i.d((SequenceLifecycleScope) ((oh5.n) ((ys.k) fVar.a(eVar2, ys.k.class)).f439038h).getValue(), null, new ys.c(aVar, null), 1, null);
            }
        }
        return 0;
    }

    public static int y(long j16, String str, String str2, dm.g gVar, boolean z16) {
        int iA;
        i8 i8VarCh = sn0.g0.ch(str, j16);
        if (i8VarCh == null || i8VarCh.getMsgId() != j16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", eo.k.c() + " getmsgFailed id:" + j16, null);
            iA = eo.k.a();
        } else {
            rn0.q qVarU = rn0.q.u(i8VarCh.j());
            if (qVarU != null) {
                if (qVarU.f347435i == 6 && i8VarCh.getType() == 10000) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "rebuildXMLAtUploadFin: stop send revoke msg(%s)", Long.valueOf(i8VarCh.getMsgId()));
                    return -1;
                }
                qVarU.f347459o = str2;
                if (z16 && gVar != null) {
                    qVarU.S = gVar.field_aesKey.equals("") ? qVarU.S : gVar.field_aesKey;
                    qVarU.K = gVar.field_fileId.equals("") ? qVarU.K : gVar.field_fileId;
                    qVarU.f347475s = gVar.field_filemd5.equals("") ? qVarU.f347475s : gVar.field_filemd5;
                    long j17 = gVar.field_fileLength;
                    if (j17 == 0) {
                        j17 = qVarU.f347447l;
                    }
                    qVarU.f347447l = j17;
                    qVarU.L = gVar.field_thumbUrl.equals("") ? qVarU.L : gVar.field_thumbUrl;
                }
                i8VarCh.g1(rn0.q.t(qVarU, qVarU.f347459o, gVar));
                ((k8) n8.b().v()).vb(i8VarCh.getMsgId(), i8VarCh, true);
                rn0.t tVarX0 = l5.sa().x0(str, j16);
                if (tVarX0 != null) {
                    tVarX0.field_xml = i8VarCh.j();
                    l5.sa().update(tVarX0, "msgId");
                }
                if (z16) {
                    d dVarR0 = l5.aa().R0(j16, str);
                    dVarR0.field_mediaSvrId = str2;
                    dVarR0.field_offset = dVarR0.field_totalLen;
                    l5.aa().update(dVarR0, new String[0]);
                }
                return 0;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", eo.k.c() + " getmsgFailed id:" + j16, null);
            iA = eo.k.a();
        }
        return 0 - iA;
    }

    public static Pair z(i8 i8Var) throws Throwable {
        String strE;
        byte[] bArrO;
        d dVarA;
        String strB;
        String str;
        rn0.q qVarU = rn0.q.u(i8Var.j());
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", "resend app message error: app content null", null);
            return null;
        }
        if (qVarU.f347435i == 6 && ((gs.g) ((hs.z) bv4.n0.c(hs.z.class))).Fa()) {
            long jO = g9.o(i8Var.V0());
            if (jO == i8Var.getCreateTime()) {
                jO++;
            }
            i8Var.h1(jO);
            sn0.g0.U0.s(i8Var.V0(), i8Var.getMsgId(), i8Var);
            b45.z.f12482a.b(i8Var, "file_resend_appmsg");
            return new Pair(Integer.valueOf(-eo.k.a()), Long.valueOf(i8Var.getMsgId()));
        }
        d dVarG = g(qVarU.f347459o);
        if (dVarG == null || (str = dVarG.field_fileFullPath) == null || str.equals("")) {
            strE = "";
        } else {
            strE = e(n8.b().d(), qVarU.f347423f, qVarU.f347455n);
            w6.c(dVarG.field_fileFullPath, strE);
        }
        try {
            bArrO = w6.O(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8Var, i8Var.I0(), true), 0, -1);
        } catch (Exception unused) {
            bArrO = null;
        }
        rn0.q qVarI = rn0.q.i(qVarU);
        String str2 = qVarU.G;
        String str3 = System.currentTimeMillis() + "";
        if (x8.K0(strE)) {
            dVarA = null;
        } else {
            dVarA = a(str3, qVarI, strE);
            if (dVarA == null) {
                return new Pair(Integer.valueOf(0 - eo.k.a()), -1L);
            }
        }
        i8 i8Var2 = new i8();
        if (dVarA != null) {
            qVarI.f347459o = "" + dVarA.systemRowid;
            if (qVarI.f347435i == 6 && x8.K0(qVarI.f347475s)) {
                qVarI.f347475s = hu0.c3.Ka().d(dVarA.field_fileFullPath);
            }
        }
        i8Var2.g1(rn0.q.t(qVarI, null, null));
        i8Var2.C1(1);
        i8Var2.G1(i8Var.V0());
        i8Var2.h1(g9.o(i8Var.V0()));
        i8Var2.p1(1);
        i8Var2.setType(p(qVarI));
        String strAa = ((dv0.k1) ((r53.w3) bv4.n0.c(r53.w3.class))).aa(i8Var2);
        if (!x8.K0(strAa)) {
            i8Var2.r3(strAa);
        }
        long jKa = ((k8) n8.b().v()).Ka(i8Var2);
        if (qVarI.f347435i == 53) {
            i8Var2.p3(i8Var.Z1());
            if (jKa > 0) {
                ((k8) n8.b().v()).vb(jKa, i8Var2, true);
            }
        }
        if (bArrO != null && bArrO.length > 0) {
            int i16 = qVarI.f347435i;
            if (i16 == 46) {
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                strB = com.tencent.mm.modelimage.c2.ya().d6(i8Var2, bArrO, 100, Bitmap.CompressFormat.JPEG);
            } else {
                strB = B(i8Var2, bArrO, i16 == 2, Bitmap.CompressFormat.PNG, false);
            }
            eo.k.c();
            if (!x8.K0(strB)) {
                sn0.f0 f0Var = sn0.g0.U0;
                if (!f0Var.c(v55.s0.b(i8Var2.getType(), null))) {
                    i8Var2.m1(strB);
                    f0Var.s(i8Var2.V0(), jKa, i8Var2);
                }
            }
        }
        if (qVarI.f347435i == 53) {
            NotifyGroupSolitatireEvent notifyGroupSolitatireEvent = new NotifyGroupSolitatireEvent();
            ol olVar = notifyGroupSolitatireEvent.f51889g;
            olVar.f213771a = 0;
            olVar.f213773c = i8Var2.Z1();
            olVar.f213772b = i8Var2.V0();
            notifyGroupSolitatireEvent.f51890h.f213855a = jKa;
            notifyGroupSolitatireEvent.e();
        }
        eo.k.c();
        if (jKa < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgLogic", eo.k.c() + "insert msg failed :" + jKa, null);
            return new Pair(Integer.valueOf(0 - eo.k.a()), Long.valueOf(jKa));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgLogic", eo.k.a() + " new msg inserted to db , local id = " + jKa, null);
        i8Var2.setMsgId(jKa);
        UpdateFailedMsgIdEvent updateFailedMsgIdEvent = new UpdateFailedMsgIdEvent();
        long msgId = i8Var.getMsgId();
        sz szVar = updateFailedMsgIdEvent.f52255g;
        szVar.f214132a = msgId;
        szVar.f214134c = i8Var.V0();
        szVar.f214133b = jKa;
        szVar.f214135d = i8Var.V0();
        updateFailedMsgIdEvent.e();
        rn0.t tVar = new rn0.t();
        tVar.field_xml = i8Var2.j();
        tVar.field_title = qVarI.f347423f;
        tVar.field_type = qVarI.f347435i;
        tVar.field_description = qVarI.f347427g;
        tVar.field_msgId = jKa;
        tVar.field_source = str2;
        tVar.field_msgSvrId = i8Var2.P0();
        tVar.field_msgTalker = i8Var2.V0();
        l5.sa().insert(tVar);
        if (dVarA != null) {
            dVarA.field_msgInfoId = jKa;
            dVarA.field_msgInfoTalker = i8Var2.V0();
            m(true);
            dVarA.field_status = 101;
            l5.aa().update(dVarA, new String[0]);
            R(i8Var2, dVarA, null);
        } else {
            int i17 = qVarI.f347435i;
            if (i17 == 24 || i17 == 19) {
                s95 s95VarA = oh3.g2.A(qVarI.f347428g0);
                tl0 tl0Var = new tl0();
                if (s95VarA != null) {
                    tl0Var.f410838f.addAll(s95VarA.f409735f);
                }
                String strV0 = i8Var.V0();
                List listSynchronizedList = Collections.synchronizedList(new ArrayList());
                Iterator it = tl0Var.f410838f.iterator();
                while (it.hasNext()) {
                    zk0 zk0Var = (zk0) it.next();
                    if (zk0Var.R > 26214400) {
                        ow.g gVar = new ow.g();
                        String strT = oh3.g2.t(zk0Var, strV0, jKa, 1);
                        String strQ = w6.q(strT);
                        gVar.f322707g = strV0;
                        i8 i8Var3 = i8Var2;
                        gVar.f322705e = zk0Var.R;
                        gVar.f322704d = zk0Var.K;
                        if (!x8.K0(zk0Var.M)) {
                            strQ = zk0Var.M;
                        }
                        gVar.f322701a = strQ;
                        gVar.f322702b = zk0Var.f416111u;
                        gVar.f322703c = zk0Var.f416077d;
                        if (!x8.K0(zk0Var.V)) {
                            strT = zk0Var.V;
                        }
                        gVar.f322706f = strT;
                        listSynchronizedList.add(gVar);
                        i8Var2 = i8Var3;
                    }
                }
                i8 i8Var4 = i8Var2;
                if (listSynchronizedList.size() > 0) {
                    rg0.j1.d().g(new mp4.a(listSynchronizedList, new q0(jKa, i8Var, strV0, qVarI, tl0Var, s95VarA, i8Var4)));
                } else {
                    l5.ma().b(i8Var.V0(), jKa);
                }
            } else {
                l5.ma().b(i8Var.V0(), jKa);
            }
        }
        return new Pair(0, Long.valueOf(jKa));
    }
}
