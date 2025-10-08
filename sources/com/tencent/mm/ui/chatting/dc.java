package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.MultiMessageForwardStruct;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.repairer.config.forward.RepairerConfigForwardToWeWorkFileProvider;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sendtowework.AppBrandData;
import com.tencent.mm.sendtowework.FileData;
import com.tencent.mm.sendtowework.LinkData;
import com.tencent.wework.api.IWWAPI;
import com.tencent.wework.api.WWAPIFactory;
import com.tencent.wework.api.model.WWMediaFile;
import com.tencent.wework.api.model.WWMediaImage;
import com.tencent.wework.api.model.WWMediaLink;
import com.tencent.wework.api.model.WWMediaLocation;
import com.tencent.wework.api.model.WWMediaMergedConvs;
import com.tencent.wework.api.model.WWMediaMessage;
import com.tencent.wework.api.model.WWMediaMiniProgram;
import com.tencent.wework.api.model.WWMediaText;
import com.tencent.wework.api.model.WWMediaVideo;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.xml.sax.SAXException;
import wq4.s95;
import wq4.uv2;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class dc {

    /* renamed from: a */
    public static com.tencent.mm.ui.widget.dialog.r3 f188468a;

    /* renamed from: b */
    public static boolean f188469b;

    /* renamed from: c */
    public static final Map f188470c = new ConcurrentHashMap();

    public static void a(final Context context, final com.tencent.mm.storage.d3 d3Var, final List msgList, final boolean z16, final IWWAPI.WWAppType wWAppType, final int i16) throws SAXException, IOException {
        s95 s95VarA;
        int type;
        rn0.q qVarU;
        if (!com.tencent.mm.sdk.platformtools.x8.L0(msgList) && msgList.size() == 1) {
            com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) msgList.get(0);
            if (i8Var != null && ((type = i8Var.getType()) == 754974769 || type == 771751985 || type == 973078577 || ((qVarU = rn0.q.u(i8Var.j())) != null && qVarU.f347435i == 24))) {
                com.tencent.mm.storage.i8 i8Var2 = (com.tencent.mm.storage.i8) msgList.get(0);
                uv2 uv2Var = new uv2();
                uv2Var.f412001d = String.valueOf(nt0.kc.c());
                uv2Var.f412002e = 49;
                uv2Var.f412003f = new com.tencent.mm.protobuf.g((i8Var2.getType() == 754974769 ? nt0.g9.r(i8Var2.j()) : i8Var2.j()).getBytes(Charset.forName(rv.f32703b)));
                ArrayList arrayList = new ArrayList();
                arrayList.add(uv2Var);
                u(context);
                ((b45.u5) p53.s1.a()).aa(context, c(wWAppType), arrayList, new p53.w0() { // from class: com.tencent.mm.ui.chatting.dc$$b
                    @Override // p53.w0
                    public final void a(int i17, int i18, List list, byte[] bArr) {
                        com.tencent.mm.ui.widget.dialog.r3 r3Var = dc.f188468a;
                        if (r3Var != null) {
                            r3Var.dismiss();
                            dc.f188468a = null;
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendToWeWorkHelper", "onCallback() called with: errorType = [" + i17 + "], errorCode = [" + i18 + "], resultList = [" + list + "]", null);
                        if (i17 == 0 && i18 == 0) {
                            return;
                        }
                        Context context2 = context;
                        tw4.u7.g(context2, context2.getString(R.string.h0a));
                    }
                });
                return;
            }
        }
        dy4.d dVar = dy4.d.f217030a;
        kotlin.jvm.internal.o.g(msgList, "msgList");
        ArrayList arrayList2 = (ArrayList) dy4.d.f217034e;
        arrayList2.clear();
        ArrayList arrayList3 = (ArrayList) dy4.d.f217035f;
        arrayList3.clear();
        ArrayList arrayList4 = (ArrayList) dy4.d.f217036g;
        arrayList4.clear();
        Iterator it = msgList.iterator();
        while (it.hasNext()) {
            com.tencent.mm.storage.i8 i8Var3 = (com.tencent.mm.storage.i8) it.next();
            switch (i8Var3.getType()) {
                case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                case 268435505:
                case 1090519089:
                    rn0.q qVarU2 = rn0.q.u(i8Var3.X1());
                    if (qVarU2 == null) {
                        break;
                    } else {
                        if (qVarU2.f347435i == 19) {
                            String strJ = i8Var3.j();
                            if (com.tencent.mm.storage.d3.E4(i8Var3.V0())) {
                                strJ = nt0.g9.u(i8Var3.j());
                            }
                            rn0.q qVarU3 = rn0.q.u(strJ);
                            if (qVarU3 != null) {
                                String recordinfo = qVarU3.f347428g0;
                                kotlin.jvm.internal.o.f(recordinfo, "recordinfo");
                                s95VarA = oh3.g2.A(recordinfo);
                            } else {
                                s95VarA = null;
                            }
                            if (s95VarA != null) {
                                Iterator it5 = s95VarA.f409735f.iterator();
                                while (it5.hasNext()) {
                                    dVar.e((zk0) it5.next());
                                }
                            }
                        }
                        if (qVarU2.f347435i != 24) {
                            break;
                        } else {
                            arrayList4.add(i8Var3);
                            uv2 uv2VarD = dVar.d(i8Var3);
                            if (!dVar.c(uv2VarD)) {
                                arrayList3.add(uv2VarD);
                                break;
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiSendToWeWorkHelper", "Message[" + uv2VarD.f412001d + "] already in pending list", null);
                                break;
                            }
                        }
                    }
                case 754974769:
                case 771751985:
                case 973078577:
                    dVar.b(dVar.d(i8Var3));
                    break;
            }
        }
        if (arrayList2.size() + arrayList3.size() <= 0) {
            g(context, d3Var, msgList, z16, wWAppType, i16);
            return;
        }
        u(context);
        f188469b = true;
        ((ConcurrentHashMap) f188470c).clear();
        dy4.d dVar2 = dy4.d.f217030a;
        di5.l lVar = new di5.l() { // from class: com.tencent.mm.ui.chatting.dc$$d
            @Override // di5.l
            public final Object invoke(Object obj) throws IOException {
                Context context2 = context;
                com.tencent.mm.storage.d3 d3Var2 = d3Var;
                List list = msgList;
                boolean z17 = z16;
                IWWAPI.WWAppType wWAppType2 = wWAppType;
                int i17 = i16;
                if (((Boolean) obj).booleanValue()) {
                    if (dc.f188469b) {
                        dc.g(context2, d3Var2, list, z17, wWAppType2, i17);
                    }
                    com.tencent.mm.ui.widget.dialog.r3 r3Var = dc.f188468a;
                    if (r3Var != null) {
                        r3Var.dismiss();
                        dc.f188468a = null;
                    }
                    dc.f188469b = false;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SendToWeWorkHelper", "doMultiShare: doGetBuffer failed", null);
                    com.tencent.mm.ui.widget.dialog.r3 r3Var2 = dc.f188468a;
                    if (r3Var2 != null) {
                        r3Var2.dismiss();
                        dc.f188468a = null;
                    }
                    dc.f188469b = false;
                }
                return null;
            }
        };
        kotlin.jvm.internal.o.g(context, "context");
        LifecycleScope lifecycleScope = dy4.d.f217031b;
        if (lifecycleScope != null) {
            kotlinx.coroutines.l.d(lifecycleScope, null, null, new dy4.c(lVar, context, null), 3, null);
        }
    }

    public static String b(String str) {
        String strI = "";
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return "";
        }
        if (qy1.d.g().c(new RepairerConfigForwardToWeWorkFileProvider()) != 1) {
            strI = com.tencent.mm.vfs.w6.i(str, false);
        } else if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            Uri uriB = com.tencent.mm.sdk.platformtools.i1.b(com.tencent.mm.sdk.platformtools.a3.f181960a, new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str)));
            if (uriB != null) {
                strI = uriB.toString();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendToWeWorkHelper", "getFileProviderUri: filePath\uff1a%s ,fileProviderUri:%s", str, strI);
            } else {
                strI = com.tencent.mm.vfs.w6.i(str, false);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendToWeWorkHelper", "getFilePath() called with: filePath = [" + str + "] , result = [" + strI + "]", null);
        if (!com.tencent.mm.sdk.platformtools.y1.g(strI)) {
            return strI;
        }
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        String strD1 = com.tencent.mm.modelimage.c2.ya().d1(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendToWeWorkHelper", "exportToJpgAndGetFullPath, jpgFile = " + strD1, null);
        return strD1;
    }

    public static int c(IWWAPI.WWAppType wWAppType) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendToWeWorkHelper", "getIntWWAppType() called with: type = [" + wWAppType + "]", null);
        return (wWAppType != IWWAPI.WWAppType.WwAppTypeWxwork && wWAppType == IWWAPI.WWAppType.WwAppTypeLocal) ? 2 : 1;
    }

    public static IWWAPI.WWAppType d(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendToWeWorkHelper", "getWWAppType() called with: type = [" + i16 + "]", null);
        IWWAPI.WWAppType wWAppType = IWWAPI.WWAppType.WwAppTypeWxwork;
        return (i16 != 1 && i16 == 2) ? IWWAPI.WWAppType.WwAppTypeLocal : wWAppType;
    }

    /* JADX WARN: Removed duplicated region for block: B:470:0x0764  */
    /* JADX WARN: Type inference failed for: r0v101, types: [com.tencent.wework.api.model.WWMediaText] */
    /* JADX WARN: Type inference failed for: r0v102, types: [com.tencent.wework.api.model.WWMediaText] */
    /* JADX WARN: Type inference failed for: r0v103, types: [com.tencent.wework.api.model.WWMediaText] */
    /* JADX WARN: Type inference failed for: r0v104, types: [com.tencent.wework.api.model.WWMediaText] */
    /* JADX WARN: Type inference failed for: r0v105, types: [com.tencent.wework.api.model.WWMediaText] */
    /* JADX WARN: Type inference failed for: r0v106, types: [com.tencent.wework.api.model.WWMediaLocation, com.tencent.wework.api.model.WWMediaMessage] */
    /* JADX WARN: Type inference failed for: r0v107, types: [com.tencent.wework.api.model.WWMediaFile, com.tencent.wework.api.model.WWMediaVideo] */
    /* JADX WARN: Type inference failed for: r0v108 */
    /* JADX WARN: Type inference failed for: r0v122 */
    /* JADX WARN: Type inference failed for: r0v123 */
    /* JADX WARN: Type inference failed for: r0v28, types: [com.tencent.wework.api.model.WWMediaMergedConvs, com.tencent.wework.api.model.WWMediaMessage] */
    /* JADX WARN: Type inference failed for: r0v32, types: [com.tencent.wework.api.model.WWMediaText] */
    /* JADX WARN: Type inference failed for: r0v58, types: [com.tencent.wework.api.model.WWMediaLink, com.tencent.wework.api.model.WWMediaMessage] */
    /* JADX WARN: Type inference failed for: r0v70, types: [com.tencent.wework.api.model.WWMediaText] */
    /* JADX WARN: Type inference failed for: r0v75, types: [com.tencent.wework.api.model.WWMediaText] */
    /* JADX WARN: Type inference failed for: r0v78, types: [com.tencent.wework.api.model.WWMediaText] */
    /* JADX WARN: Type inference failed for: r0v82, types: [com.tencent.wework.api.model.WWMediaText] */
    /* JADX WARN: Type inference failed for: r0v86, types: [com.tencent.wework.api.model.WWMediaText] */
    /* JADX WARN: Type inference failed for: r0v92, types: [com.tencent.wework.api.model.WWMediaText] */
    /* JADX WARN: Type inference failed for: r0v95, types: [com.tencent.wework.api.model.WWMediaText] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.wework.api.model.WWMediaMessage.WWMediaObject e(android.content.Context r27, com.tencent.mm.storage.d3 r28, java.util.List r29, boolean r30) throws com.tencent.mm.ui.chatting.jc, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1921
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.dc.e(android.content.Context, com.tencent.mm.storage.d3, java.util.List, boolean):com.tencent.wework.api.model.WWMediaMessage$WWMediaObject");
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.wework.api.model.WWMediaMessage.WWMediaObject f(com.tencent.mm.storage.d3 r7, wq4.zk0 r8, com.tencent.mm.storage.i8 r9, boolean r10) throws com.tencent.mm.ui.chatting.jc, org.xml.sax.SAXException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 689
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.dc.f(com.tencent.mm.storage.d3, wq4.zk0, com.tencent.mm.storage.i8, boolean):com.tencent.wework.api.model.WWMediaMessage$WWMediaObject");
    }

    public static void g(Context context, com.tencent.mm.storage.d3 d3Var, List list, boolean z16, IWWAPI.WWAppType wWAppType, int i16) throws IOException {
        IWWAPI iwwapiA = WWAPIFactory.a(context);
        try {
            WWMediaMessage.WWMediaObject wWMediaObjectE = e(context, d3Var, list, z16);
            l(wWMediaObjectE, i16);
            iwwapiA.a(wWMediaObjectE, wWAppType);
            cp3.g.a().c(1);
        } catch (jc unused) {
            tw4.e1.r(context, context.getResources().getString(R.string.iik, Long.valueOf(ho.c.j() / 1048576)), context.getResources().getString(R.string.yv));
            cp3.g.a().c(2);
        }
        MultiMessageForwardStruct multiMessageForwardStruct = cp3.g.a().f205236a;
        multiMessageForwardStruct.f56439i = 1L;
        multiMessageForwardStruct.n();
        multiMessageForwardStruct.k();
    }

    public static boolean h(Context context, IWWAPI.WWAppType wWAppType) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean zC = WWAPIFactory.a(context).c(wWAppType);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendToWeWorkHelper", "isSupport: result:%s type:%s costTime:%s", Boolean.valueOf(zC), wWAppType, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        return zC;
    }

    public static boolean i(Context context) {
        boolean z16 = k() || j();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendToWeWorkHelper", "isSupportForwardToWeWork: isSupportMultiMsgForward:%s", Boolean.valueOf(z16));
        return z16;
    }

    public static boolean j() {
        boolean zB = WWAPIFactory.a(com.tencent.mm.sdk.platformtools.a3.f181960a).b(IWWAPI.WWAppType.WwAppTypeLocal);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendToWeWorkHelper", "isWeWorkLocalSupportMultiForward:%s ", Boolean.valueOf(zB));
        return zB;
    }

    public static boolean k() {
        boolean zB = WWAPIFactory.a(com.tencent.mm.sdk.platformtools.a3.f181960a).b(IWWAPI.WWAppType.WwAppTypeWxwork);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendToWeWorkHelper", "isWeWorkSupportMultiForward:%s ", Boolean.valueOf(zB));
        return zB;
    }

    public static void l(WWMediaMessage.WWMediaObject wWMediaObject, int i16) {
        uv2 uv2Var;
        String str;
        if (wWMediaObject instanceof WWMediaMergedConvs) {
            WWMediaMergedConvs wWMediaMergedConvs = (WWMediaMergedConvs) wWMediaObject;
            wWMediaMergedConvs.f204151g = i16;
            com.tencent.mm.protobuf.g gVar = dy4.d.f217033d;
            dy4.d.f217033d = null;
            if (gVar != null) {
                wWMediaMergedConvs.f204152h = gVar.f181696a;
            }
        }
        Map map = f188470c;
        for (Map.Entry entry : ((ConcurrentHashMap) map).entrySet()) {
            long jLongValue = ((Long) entry.getKey()).longValue();
            LinkedHashMap linkedHashMap = dy4.d.f217032c;
            long j16 = (!linkedHashMap.containsKey(Long.valueOf(jLongValue)) || (uv2Var = (uv2) linkedHashMap.get(Long.valueOf(jLongValue))) == null || (str = uv2Var.f412001d) == null) ? -1L : Long.parseLong(str);
            if (j16 != -1) {
                for (WWMediaMessage.WWMediaObject wWMediaObject2 : (List) entry.getValue()) {
                    if (wWMediaObject2 instanceof WWMediaText) {
                        ((WWMediaText) wWMediaObject2).f204165g = String.valueOf(j16);
                    }
                }
            }
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = f188468a;
        if (r3Var != null) {
            r3Var.dismiss();
            f188468a = null;
        }
        f188469b = false;
        ((ConcurrentHashMap) map).clear();
    }

    public static void m(Context context, FileData fileData, IWWAPI.WWAppType wWAppType) {
        if (fileData == null) {
            return;
        }
        long jLongValue = fileData.f182684e.longValue();
        StringBuilder sb6 = new StringBuilder("sendFileToWeWork() called with: context = [");
        sb6.append(context);
        sb6.append("], filePath = [");
        String str = fileData.f182683d;
        sb6.append(str);
        sb6.append("], fileSize = [");
        sb6.append(jLongValue);
        sb6.append("], title = [");
        String str2 = fileData.f182685f;
        sb6.append(str2);
        sb6.append("], appType = [");
        sb6.append(wWAppType);
        sb6.append("]");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendToWeWorkHelper", sb6.toString(), null);
        long j16 = ho.c.j();
        if (jLongValue > j16) {
            throw new jc();
        }
        WWMediaFile wWMediaFile = new WWMediaFile();
        wWMediaFile.f204142h = str2;
        wWMediaFile.f204141g = b(str);
        wWMediaFile.f204140f = (int) j16;
        WWAPIFactory.a(context).a(wWMediaFile, wWAppType);
    }

    public static void n(Context context, String str, IWWAPI.WWAppType wWAppType) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendToWeWorkHelper", "sendImgToWeWork() called with: context = [" + context + "], filePath = [" + str + "], appType = [" + wWAppType + "]", null);
        WWMediaImage wWMediaImage = new WWMediaImage();
        wWMediaImage.f204141g = b(str);
        WWAPIFactory.a(context).a(wWMediaImage, wWAppType);
    }

    public static void o(Context context, LinkData linkData, IWWAPI.WWAppType wWAppType) {
        if (linkData == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("sendLinkToWeWork() called with: context = [");
        sb6.append(context);
        sb6.append("], url = [");
        String str = linkData.f182687d;
        sb6.append(str);
        sb6.append("], title = [");
        String str2 = linkData.f182688e;
        sb6.append(str2);
        sb6.append("], description = [");
        String str3 = linkData.f182689f;
        sb6.append(str3);
        sb6.append("], imgUrl = [");
        String str4 = linkData.f182690g;
        sb6.append(str4);
        sb6.append("], appType = [");
        sb6.append(wWAppType);
        sb6.append("]");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendToWeWorkHelper", sb6.toString(), null);
        WWMediaLink wWMediaLink = new WWMediaLink();
        wWMediaLink.f204144f = str;
        wWMediaLink.f204153c = str2;
        wWMediaLink.f204154d = str3;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str4)) {
            WWAPIFactory.a(context).a(wWMediaLink, wWAppType);
        } else {
            wWMediaLink.f204145g = str4;
            WWAPIFactory.a(context).a(wWMediaLink, wWAppType);
        }
    }

    public static void p(Context context, String str, String str2, double d16, double d17, double d18, IWWAPI.WWAppType wWAppType) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendToWeWorkHelper", "sendLocationToWeWork() called with: context = [" + context + "], poiName = [" + str + "], address = [" + str2 + "], longitude = [" + d16 + "], latitude = [" + d17 + "], zoom = [" + d18 + "], appType = [" + wWAppType + "]", null);
        WWMediaLocation wWMediaLocation = new WWMediaLocation();
        wWMediaLocation.f204153c = str;
        wWMediaLocation.f204146f = str2;
        wWMediaLocation.f204147g = d16;
        wWMediaLocation.f204148h = d17;
        wWMediaLocation.f204149i = d18;
        WWAPIFactory.a(context).a(wWMediaLocation, wWAppType);
    }

    public static void q(Context context, AppBrandData appBrandData, IWWAPI.WWAppType wWAppType) {
        if (appBrandData == null) {
            return;
        }
        String str = appBrandData.f182680h;
        String str2 = appBrandData.f182681i;
        int iIntValue = appBrandData.f182682m.intValue();
        StringBuilder sb6 = new StringBuilder("sendMiniProgramToWeWork() called with: context = [");
        sb6.append(context);
        sb6.append("], appbrandUsername = [");
        String str3 = appBrandData.f182676d;
        sb6.append(str3);
        sb6.append("], appbrandPagepath = [");
        String str4 = appBrandData.f182677e;
        sb6.append(str4);
        sb6.append("], appbrandWeAappIconUrl = [");
        String str5 = appBrandData.f182678f;
        sb6.append(str5);
        sb6.append("], imgPath = [");
        String strP3 = appBrandData.f182679g;
        sb6.append(strP3);
        sb6.append("], srcDisplayname = [");
        sb6.append(str);
        sb6.append("], title = [");
        sb6.append(str2);
        sb6.append("], appbrandType = [");
        sb6.append(iIntValue);
        sb6.append("], appType = [");
        sb6.append(wWAppType);
        sb6.append("]");
        byte[] byteArray = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendToWeWorkHelper", sb6.toString(), null);
        WWMediaMiniProgram wWMediaMiniProgram = new WWMediaMiniProgram();
        wWMediaMiniProgram.f204156f = str3;
        wWMediaMiniProgram.f204157g = str4;
        wWMediaMiniProgram.f204159i = str5;
        final dc$$a dc__a = new dc$$a(wWMediaMiniProgram, str, str2, iIntValue, context, wWAppType);
        if (TextUtils.isEmpty(strP3)) {
            dc__a.a(null);
            return;
        }
        if (strP3.startsWith("http://") || strP3.startsWith("https://")) {
            wt0.d0.f417016a.o(strP3, new wt0.t() { // from class: com.tencent.mm.ui.chatting.dc$$c
                @Override // wt0.t
                public final void a(byte[] bArr) {
                    ((dc$$a) dc__a).a(bArr);
                }
            });
            return;
        }
        if (!com.tencent.mm.vfs.w6.k(strP3)) {
            strP3 = com.tencent.mm.modelimage.c2.ya().p3(null, strP3, true);
        }
        if (up4.a.b(strP3)) {
            try {
                Bitmap bitmapD = ft2.s1.d(strP3);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapD.compress(Bitmap.CompressFormat.JPEG, 70, byteArrayOutputStream);
                byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SendToWeWorkHelper", e16, "resolveMiniProgramImageData, read local file to bitmap data fail", new Object[0]);
            }
        }
        dc__a.a(byteArray);
    }

    public static void r(Context context, String str, IWWAPI.WWAppType wWAppType) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendToWeWorkHelper", "sendTextToWeWork() called with: context = [" + context + "], textContent = [" + str + "], appType = [" + wWAppType + "]", null);
        WWAPIFactory.a(context).a(new WWMediaText(str), wWAppType);
    }

    public static void s(Context context, String str, IWWAPI.WWAppType wWAppType) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendToWeWorkHelper", "sendVideoToWeWork() called with: context = [" + context + "], filePath = [" + str + "], appType = [" + wWAppType + "]", null);
        WWMediaVideo wWMediaVideo = new WWMediaVideo();
        wWMediaVideo.f204141g = b(str);
        WWAPIFactory.a(context).a(wWMediaVideo, wWAppType);
    }

    public static boolean t(Context context, com.tencent.mm.storage.d3 d3Var, List list, boolean z16, IWWAPI.WWAppType wWAppType, int i16) {
        if (list == null || list.size() == 0) {
            return false;
        }
        if (j3.p(list)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SendToWeWorkHelper", "isContainPlaceHolderMsg", null);
            tw4.e1.x(context, context.getString(R.string.bko), "", context.getString(R.string.h), new ec());
            return false;
        }
        if (j3.s(list)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SendToWeWorkHelper", "isContainUndownloadFile", null);
            tw4.e1.t(context, context.getString(R.string.bks), "", new fc(), null);
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!q9.a((com.tencent.mm.storage.i8) it.next())) {
                tw4.e1.x(context, context.getString(R.string.c96), "", context.getString(R.string.l_e), null);
                return false;
            }
        }
        if (j3.d(true, list, d3Var.h1(), null)) {
            a(context, d3Var, list, z16, wWAppType, i16);
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SendToWeWorkHelper", "handleInvalidSendToFriendMsg", null);
        tw4.e1.z(context, context.getString(R.string.g1l), "", context.getString(R.string.i24), context.getString(R.string.sg), new gc(context, d3Var, list, z16, wWAppType, i16), new hc());
        return true;
    }

    public static void u(Context context) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var = f188468a;
        if (r3Var != null) {
            r3Var.dismiss();
            f188468a = null;
        }
        if (context == null) {
            return;
        }
        f188468a = tw4.e1.P(context, context.getString(R.string.ggc), context.getString(R.string.zq), true, true, new ic());
    }
}
