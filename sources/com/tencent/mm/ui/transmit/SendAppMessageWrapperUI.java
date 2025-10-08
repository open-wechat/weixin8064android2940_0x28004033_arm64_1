package com.tencent.mm.ui.transmit;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import b45.a7;
import b45.b5;
import b45.c5;
import b45.e5;
import b45.h2;
import b45.h6;
import b45.p5;
import b45.q5;
import b45.u4;
import b45.v4;
import b45.w4;
import bn4.b;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.opensdk.modelmsg.WXEnterpriseCardObject;
import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXGameVideoFileObject;
import com.tencent.mm.opensdk.modelmsg.WXImageObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXMiniProgramObject;
import com.tencent.mm.opensdk.modelmsg.WXMusicVideoObject;
import com.tencent.mm.opensdk.modelmsg.WXTextObject;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import com.tencent.mm.opensdk.modelmsg.WXVideoObject;
import com.tencent.mm.opensdk.modelmsg.WXWeWorkObject;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sns.model.h8;
import com.tencent.mm.plugin.sns.model.x7;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.model.app.d5;
import com.tencent.mm.pluginsdk.model.app.m;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.pluginsdk.ui.tools.c7;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.k1;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import cu1.h;
import cw3.q0;
import d30.c0;
import da3.j2;
import ds.i0;
import ds2.a0;
import ds2.b0;
import ds2.t;
import ds2.y;
import dv0.t1;
import dv0.u1;
import dv0.v1;
import e50.i;
import f50.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kp4.g;
import nt0.b2;
import nt0.i2;
import nt0.k2;
import nt0.qc;
import nt0.ub;
import org.apache.commons.logging.LogFactory;
import qn4.c;
import qt1.s;
import rn0.q;
import tw4.a;
import v55.w;
import x50.o0;
import xp4.h1;
import xp4.i1;
import y50.r0;
import zm4.d;

@a(3)
/* loaded from: classes7.dex */
public class SendAppMessageWrapperUI extends MMActivity {
    public static final /* synthetic */ int C = 0;

    /* renamed from: m */
    public String f197660m;

    /* renamed from: n */
    public r3 f197661n;

    /* renamed from: r */
    public String f197665r;

    /* renamed from: e */
    public String f197655e = null;

    /* renamed from: f */
    public m f197656f = null;

    /* renamed from: g */
    public String f197657g = null;

    /* renamed from: h */
    public WXMediaMessage f197658h = null;

    /* renamed from: i */
    public int f197659i = 0;

    /* renamed from: o */
    public boolean f197662o = false;

    /* renamed from: p */
    public boolean f197663p = false;

    /* renamed from: q */
    public String f197664q = "";

    /* renamed from: s */
    public boolean f197666s = false;

    /* renamed from: t */
    public boolean f197667t = false;

    /* renamed from: u */
    public int f197668u = 0;

    /* renamed from: v */
    public int f197669v = 0;

    /* renamed from: w */
    public int f197670w = 0;

    /* renamed from: x */
    public String f197671x = "";

    /* renamed from: y */
    public boolean f197672y = false;

    /* renamed from: z */
    public boolean f197673z = false;
    public int A = 0;
    public final e4 B = new e4(new c5(this), true);

    static {
        LogFactory.getLog(SendAppMessageWrapperUI.class);
    }

    public static void K6(SendAppMessageWrapperUI sendAppMessageWrapperUI) throws Throwable {
        boolean z16;
        boolean zAa;
        boolean zAa2;
        String strX6;
        WXMediaMessage wXMediaMessage = sendAppMessageWrapperUI.f197658h;
        bArr = null;
        byte[] bArr = null;
        if (wXMediaMessage == null) {
            m2.e("MicroMsg.SendAppMessageWrapperUI", "deal fail, WXMediaMessage is null", null);
            sendAppMessageWrapperUI.finish();
            return;
        }
        int type = wXMediaMessage.getType();
        y yVar = y.f215832a;
        if (type == 36) {
            z16 = false;
            WXMediaMessage wXMediaMessage2 = sendAppMessageWrapperUI.f197658h;
            if (wXMediaMessage2 != null && (wXMediaMessage2.mediaObject instanceof WXMiniProgramObject)) {
                ((b0) n0.c(b0.class)).getClass();
                WXMiniProgramObject wXMiniProgramObject = (WXMiniProgramObject) wXMediaMessage2.mediaObject;
                String strX62 = sendAppMessageWrapperUI.X6(wXMediaMessage2.thumbData);
                d dVar = new d();
                dVar.O(qc.c(wXMiniProgramObject.userName, ""));
                b bVar = new b();
                int i16 = bVar.f437858d;
                bVar.set(i16 + 6, 36);
                bVar.set(i16 + 2, qc.c(sendAppMessageWrapperUI.f197658h.title, ""));
                bVar.set(i16 + 3, qc.c(sendAppMessageWrapperUI.f197658h.description, ""));
                bVar.set(bVar.f17155e + 38, dVar);
                dx4.b bVar2 = new dx4.b();
                bVar2.p(strX62);
                bVar2.o(bVar);
                q5 q5Var = new q5(sendAppMessageWrapperUI, wXMediaMessage2, strX62);
                t tVar = new t();
                tVar.f215826b = q5Var;
                a0.bc();
                tVar.f215827c = yVar;
                tVar.f215829e.f215830a = 4;
                zAa = ((b45.b0) ((a0) n0.c(a0.class))).aa(sendAppMessageWrapperUI, bVar2, sendAppMessageWrapperUI.f197657g, tVar);
                zAa2 = zAa;
            }
            zAa2 = z16;
        } else if (type == 38) {
            int iW1 = 0;
            WXMediaMessage wXMediaMessage3 = sendAppMessageWrapperUI.f197658h;
            ((b0) n0.c(b0.class)).getClass();
            WXVideoFileObject wXVideoFileObject = (WXVideoFileObject) wXMediaMessage3.mediaObject;
            try {
                fo.d dVar2 = new fo.d();
                try {
                    dVar2.setDataSource(wXVideoFileObject.filePath);
                    iW1 = x8.W1(x8.U(dVar2.extractMetadata(9), 0L));
                    dVar2.release();
                    dVar2.close();
                } finally {
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.SendAppMessageWrapperUI", "dealVideoFile, failed to extract duration, msg = " + e16.getMessage(), null);
            }
            byte[] bArr2 = wXMediaMessage3.thumbData;
            if (bArr2 == null || bArr2.length == 0) {
                l lVar = (l) n0.c(l.class);
                String str = wXVideoFileObject.filePath;
                ((i) lVar).getClass();
                wXMediaMessage3.thumbData = x.a(s63.d.p(str));
            }
            String strX63 = sendAppMessageWrapperUI.X6(wXMediaMessage3.thumbData);
            rz4.a aVar = new rz4.a();
            aVar.s(qc.c(wXVideoFileObject.filePath, ""));
            aVar.o(strX63);
            aVar.r(iW1);
            t tVar2 = new t();
            tVar2.f215825a = new v4(sendAppMessageWrapperUI, wXMediaMessage3);
            tVar2.f215828d = new u4(sendAppMessageWrapperUI, strX63);
            tVar2.f215829e.f215830a = 4;
            zAa2 = ((b45.b0) ((a0) n0.c(a0.class))).aa(sendAppMessageWrapperUI, aVar, sendAppMessageWrapperUI.f197657g, tVar2);
        } else if (type == 49) {
            z16 = false;
            WXMediaMessage wXMediaMessage4 = sendAppMessageWrapperUI.f197658h;
            if (wXMediaMessage4 != null) {
                WXMediaMessage.IMediaObject iMediaObject = wXMediaMessage4.mediaObject;
                if (iMediaObject instanceof WXWeWorkObject) {
                    if (((WXWeWorkObject) iMediaObject).subType == 2) {
                        i2 i2VarC = k2.d().c("kWXEntryActivity_data_center_session_id", true);
                        if (i2VarC == null) {
                            m2.e("MicroMsg.SendAppMessageWrapperUI", "dealWXWeWorkObjectMulti fail values is null", null);
                        } else {
                            List list = (List) i2VarC.b("kWXEntryActivity_data_center_wework_msg_list");
                            String string = sendAppMessageWrapperUI.getContext().getString(R.string.i25, Integer.valueOf(list.size()));
                            StringBuffer stringBuffer = new StringBuffer(sendAppMessageWrapperUI.getResources().getString(R.string.wk));
                            stringBuffer.append(string);
                            String string2 = stringBuffer.toString();
                            ((b0) n0.c(b0.class)).getClass();
                            ky4.b bVar3 = new ky4.b();
                            bVar3.p(string2);
                            t tVar3 = new t();
                            tVar3.f215825a = new w4(sendAppMessageWrapperUI, list);
                            a0.bc();
                            tVar3.f215827c = yVar;
                            tVar3.f215829e.f215830a = 4;
                            ((b45.b0) ((a0) n0.c(a0.class))).aa(sendAppMessageWrapperUI, bVar3, sendAppMessageWrapperUI.f197657g, tVar3);
                            zAa2 = true;
                        }
                    } else {
                        i2 i2VarC2 = k2.d().c("kWXEntryActivity_data_center_session_id", true);
                        if (i2VarC2 == null) {
                            m2.e("MicroMsg.SendAppMessageWrapperUI", "dealWXWeWorkObject fail values is null", null);
                        } else {
                            q qVarU = q.u((String) i2VarC2.c("kWXEntryActivity_data_center_wework_msgcontent", ""));
                            if (qVarU == null) {
                                m2.e("MicroMsg.SendAppMessageWrapperUI", "dealWXWeWorkObject fail msg content is null", null);
                            } else if (qVarU.f347428g0 == null) {
                                m2.e("MicroMsg.SendAppMessageWrapperUI", "dealWXWeWorkObject fail record info is null", null);
                            } else {
                                p5 p5Var = new p5(sendAppMessageWrapperUI, qVarU);
                                ((b0) n0.c(b0.class)).getClass();
                                b bVar4 = new b();
                                String strC = qc.c(qVarU.f347423f, "");
                                int i17 = bVar4.f437858d;
                                bVar4.set(i17 + 2, strC);
                                bVar4.set(i17 + 3, qc.c(qVarU.P1, ""));
                                bVar4.set(bVar4.f17155e + 43, qc.c(qVarU.f347428g0, ""));
                                c cVar = new c();
                                cVar.r(bVar4);
                                ky4.a aVar2 = new ky4.a();
                                aVar2.p(cVar);
                                t tVar4 = new t();
                                tVar4.f215825a = new v4(sendAppMessageWrapperUI, wXMediaMessage4);
                                tVar4.f215827c = p5Var;
                                tVar4.f215829e.f215830a = 4;
                                ((b45.b0) ((a0) n0.c(a0.class))).aa(sendAppMessageWrapperUI, aVar2, sendAppMessageWrapperUI.f197657g, tVar4);
                                zAa2 = true;
                            }
                        }
                    }
                }
            }
            zAa2 = z16;
        } else if (type == 76) {
            zAa2 = sendAppMessageWrapperUI.O6(sendAppMessageWrapperUI.f197658h);
        } else if (type == 101) {
            WXMediaMessage wXMediaMessage5 = sendAppMessageWrapperUI.f197658h;
            ((b0) n0.c(b0.class)).getClass();
            String strX64 = sendAppMessageWrapperUI.X6(wXMediaMessage5.thumbData);
            b bVar5 = new b();
            String strC2 = qc.c(wXMediaMessage5.title, "");
            int i18 = bVar5.f437858d;
            bVar5.set(i18 + 2, strC2);
            bVar5.set(i18 + 3, qc.c(wXMediaMessage5.description, ""));
            c cVar2 = new c();
            cVar2.r(bVar5);
            oz4.a aVar3 = new oz4.a();
            aVar3.m(strX64);
            aVar3.o(cVar2);
            t tVar5 = new t();
            tVar5.f215825a = new v4(sendAppMessageWrapperUI, wXMediaMessage5);
            tVar5.f215828d = new u4(sendAppMessageWrapperUI, strX64);
            tVar5.f215829e.f215830a = 4;
            zAa2 = ((b45.b0) ((a0) n0.c(a0.class))).aa(sendAppMessageWrapperUI, aVar3, sendAppMessageWrapperUI.f197657g, tVar5);
        } else if (type != 45) {
            if (type != 46) {
                switch (type) {
                    case 1:
                        WXMediaMessage wXMediaMessage6 = sendAppMessageWrapperUI.f197658h;
                        WXTextObject wXTextObject = (WXTextObject) wXMediaMessage6.mediaObject;
                        String str2 = wXTextObject.text;
                        if (str2 != null && !str2.isEmpty()) {
                            ((b0) n0.c(b0.class)).getClass();
                            kz4.a aVar4 = new kz4.a();
                            aVar4.m(qc.c(wXTextObject.text, ""));
                            a0 a0Var = (a0) n0.c(a0.class);
                            String str3 = sendAppMessageWrapperUI.f197657g;
                            t tVarA = t.a(new v4(sendAppMessageWrapperUI, wXMediaMessage6));
                            tVarA.f215829e.f215830a = 4;
                            zAa = ((b45.b0) a0Var).aa(sendAppMessageWrapperUI, aVar4, str3, tVarA);
                            zAa2 = zAa;
                            break;
                        } else {
                            m2.e("MicroMsg.SendAppMessageWrapperUI", "dealText fail, text is empty", null);
                            zAa2 = false;
                            break;
                        }
                    case 2:
                        WXMediaMessage wXMediaMessage7 = sendAppMessageWrapperUI.f197658h;
                        WXImageObject wXImageObject = (WXImageObject) wXMediaMessage7.mediaObject;
                        String str4 = wXImageObject.imagePath;
                        byte[] bArr3 = wXMediaMessage7.thumbData;
                        if (bArr3 == null || bArr3.length <= 0) {
                            byte[] bArr4 = wXImageObject.imageData;
                            if (bArr4 != null && bArr4.length > 0) {
                                bArr = bArr4;
                            }
                        } else {
                            bArr = bArr3;
                        }
                        ((b0) n0.c(b0.class)).getClass();
                        if (w6.k(str4)) {
                            strX6 = "";
                        } else {
                            strX6 = sendAppMessageWrapperUI.X6(bArr);
                            if (!strX6.isEmpty()) {
                                str4 = strX6;
                            }
                        }
                        ey4.a aVar5 = new ey4.a();
                        aVar5.s(qc.c(str4, ""));
                        t tVar6 = new t();
                        tVar6.f215825a = new v4(sendAppMessageWrapperUI, wXMediaMessage7);
                        tVar6.f215828d = new u4(sendAppMessageWrapperUI, strX6);
                        tVar6.f215829e.f215830a = 4;
                        zAa2 = ((b45.b0) ((a0) n0.c(a0.class))).aa(sendAppMessageWrapperUI, aVar5, sendAppMessageWrapperUI.f197657g, tVar6);
                        break;
                    case 3:
                        r0 r0Var = (r0) n0.c(r0.class);
                        String str5 = sendAppMessageWrapperUI.f197660m;
                        ((o0) r0Var).getClass();
                        if (!j2.i(str5)) {
                            WXMediaMessage wXMediaMessage8 = sendAppMessageWrapperUI.f197658h;
                            byte[] bArr5 = wXMediaMessage8.thumbData;
                            if (bArr5 != null && bArr5.length > 0) {
                                i1.q(sendAppMessageWrapperUI.mController, bArr5, wXMediaMessage8.title, wXMediaMessage8.description, sendAppMessageWrapperUI.f197655e, true, 2, new v4(sendAppMessageWrapperUI, wXMediaMessage8));
                                break;
                            } else {
                                i1.o(sendAppMessageWrapperUI.mController, R.raw.app_attach_file_icon_music, wXMediaMessage8.title, wXMediaMessage8.description, sendAppMessageWrapperUI.f197655e, true, new v4(sendAppMessageWrapperUI, wXMediaMessage8));
                                break;
                            }
                        } else {
                            zAa2 = sendAppMessageWrapperUI.O6(sendAppMessageWrapperUI.f197658h);
                            break;
                        }
                        break;
                    case 4:
                        WXMediaMessage wXMediaMessage9 = sendAppMessageWrapperUI.f197658h;
                        ((b0) n0.c(b0.class)).getClass();
                        WXVideoObject wXVideoObject = (WXVideoObject) wXMediaMessage9.mediaObject;
                        String strX65 = sendAppMessageWrapperUI.X6(wXMediaMessage9.thumbData);
                        String str6 = wXVideoObject.videoUrl;
                        if (str6 == null && (str6 = wXVideoObject.videoLowBandUrl) == null) {
                            str6 = "";
                        }
                        b bVar6 = new b();
                        String strC3 = qc.c(wXMediaMessage9.title, "");
                        int i19 = bVar6.f437858d;
                        bVar6.set(i19 + 2, strC3);
                        bVar6.set(i19 + 3, qc.c(wXMediaMessage9.description, ""));
                        bVar6.set(i19 + 9, str6);
                        bVar6.set(i19 + 6, 5);
                        c cVar3 = new c();
                        cVar3.r(bVar6);
                        oz4.a aVar6 = new oz4.a();
                        aVar6.m(strX65);
                        aVar6.o(cVar3);
                        t tVar7 = new t();
                        tVar7.f215825a = new v4(sendAppMessageWrapperUI, wXMediaMessage9);
                        tVar7.f215828d = new u4(sendAppMessageWrapperUI, strX65);
                        tVar7.f215829e.f215830a = 4;
                        zAa2 = ((b45.b0) ((a0) n0.c(a0.class))).aa(sendAppMessageWrapperUI, aVar6, sendAppMessageWrapperUI.f197657g, tVar7);
                        break;
                    case 5:
                        WXMediaMessage wXMediaMessage10 = sendAppMessageWrapperUI.f197658h;
                        ((b0) n0.c(b0.class)).getClass();
                        WXWebpageObject wXWebpageObject = (WXWebpageObject) wXMediaMessage10.mediaObject;
                        String strX66 = sendAppMessageWrapperUI.X6(wXMediaMessage10.thumbData);
                        b bVar7 = new b();
                        String strC4 = qc.c(wXMediaMessage10.title, "");
                        int i26 = bVar7.f437858d;
                        bVar7.set(i26 + 2, strC4);
                        bVar7.set(i26 + 3, qc.c(wXMediaMessage10.description, ""));
                        bVar7.set(i26 + 9, qc.c(wXWebpageObject.webpageUrl, ""));
                        bVar7.set(i26 + 6, 5);
                        c cVar4 = new c();
                        cVar4.r(bVar7);
                        oz4.a aVar7 = new oz4.a();
                        aVar7.m(strX66);
                        aVar7.o(cVar4);
                        t tVar8 = new t();
                        tVar8.f215825a = new v4(sendAppMessageWrapperUI, wXMediaMessage10);
                        tVar8.f215828d = new u4(sendAppMessageWrapperUI, strX66);
                        tVar8.f215829e.f215830a = 4;
                        zAa2 = ((b45.b0) ((a0) n0.c(a0.class))).aa(sendAppMessageWrapperUI, aVar7, sendAppMessageWrapperUI.f197657g, tVar8);
                        break;
                    case 6:
                        WXMediaMessage wXMediaMessage11 = sendAppMessageWrapperUI.f197658h;
                        ((b0) n0.c(b0.class)).getClass();
                        String str7 = ((WXFileObject) wXMediaMessage11.mediaObject).filePath;
                        String strR = w6.r(str7);
                        String str8 = wXMediaMessage11.title;
                        if (str8 != null) {
                            strR = str8;
                        }
                        String strO = w6.o(str7);
                        long jL = w6.l(str7);
                        b bVar8 = new b();
                        String str9 = strR == null ? "" : strR;
                        int i27 = bVar8.f437858d;
                        bVar8.set(i27 + 2, str9);
                        bn4.a aVar8 = new bn4.a();
                        if (strO == null) {
                            strO = "";
                        }
                        aVar8.M(strO);
                        aVar8.set(aVar8.f437857d + 0, Long.valueOf(jL));
                        bVar8.set(bVar8.f17155e + 8, aVar8);
                        bVar8.set(i27 + 6, 6);
                        c cVar5 = new c();
                        cVar5.r(bVar8);
                        tx4.a aVar9 = new tx4.a();
                        aVar9.o(qc.c(str7, ""));
                        aVar9.m(cVar5);
                        g.f293499a.b(strR, 104);
                        t tVar9 = new t();
                        tVar9.f215825a = new v4(sendAppMessageWrapperUI, wXMediaMessage11);
                        a0.bc();
                        tVar9.f215827c = yVar;
                        tVar9.f215829e.f215830a = 4;
                        zAa2 = ((b45.b0) ((a0) n0.c(a0.class))).aa(sendAppMessageWrapperUI, aVar9, sendAppMessageWrapperUI.f197657g, tVar9);
                        break;
                    case 7:
                        WXMediaMessage wXMediaMessage12 = sendAppMessageWrapperUI.f197658h;
                        Bitmap bitmapGa = ((cs.c) ((i0) n0.c(i0.class))).ga(sendAppMessageWrapperUI.f197656f.field_appId, 1, is4.a.g(sendAppMessageWrapperUI));
                        ((b0) n0.c(b0.class)).getClass();
                        byte[] bArr6 = wXMediaMessage12.thumbData;
                        if (bArr6 == null || bArr6.length == 0) {
                            wXMediaMessage12.thumbData = x.a(bitmapGa);
                        }
                        String strX67 = sendAppMessageWrapperUI.X6(wXMediaMessage12.thumbData);
                        b bVar9 = new b();
                        String strC5 = qc.c(wXMediaMessage12.title, "");
                        int i28 = bVar9.f437858d;
                        bVar9.set(i28 + 2, strC5);
                        bVar9.set(i28 + 3, qc.c(wXMediaMessage12.description, ""));
                        bVar9.set(i28 + 0, qc.c(sendAppMessageWrapperUI.f197656f.field_appId, ""));
                        c cVar6 = new c();
                        cVar6.r(bVar9);
                        oz4.a aVar10 = new oz4.a();
                        aVar10.m(strX67);
                        aVar10.o(cVar6);
                        t tVar10 = new t();
                        tVar10.f215825a = new v4(sendAppMessageWrapperUI, wXMediaMessage12);
                        tVar10.f215828d = new u4(sendAppMessageWrapperUI, strX67);
                        tVar10.f215829e.f215830a = 4;
                        zAa2 = ((b45.b0) ((a0) n0.c(a0.class))).aa(sendAppMessageWrapperUI, aVar10, sendAppMessageWrapperUI.f197657g, tVar10);
                        break;
                    case 8:
                        WXMediaMessage wXMediaMessage13 = sendAppMessageWrapperUI.f197658h;
                        String strJ = ((h) ((gz.g) ((s) n0.c(s.class))).aa()).J(sendAppMessageWrapperUI, wXMediaMessage13, sendAppMessageWrapperUI.f197656f.field_appId);
                        String string3 = sendAppMessageWrapperUI.mController.x().getIntent().getExtras().getString("Select_Conv_User", null);
                        ((b0) n0.c(b0.class)).getClass();
                        bx4.a aVar11 = new bx4.a();
                        aVar11.o(qc.c(strJ, ""));
                        a0 a0Var2 = (a0) n0.c(a0.class);
                        t tVarA2 = t.a(new v4(sendAppMessageWrapperUI, wXMediaMessage13));
                        tVarA2.f215829e.f215830a = 4;
                        zAa2 = ((b45.b0) a0Var2).aa(sendAppMessageWrapperUI, aVar11, string3, tVarA2);
                        break;
                    default:
                        m2.e("MicroMsg.SendAppMessageWrapperUI", "unknown type = " + type, null);
                        z16 = false;
                        zAa2 = z16;
                        break;
                }
            } else {
                WXMediaMessage wXMediaMessage14 = sendAppMessageWrapperUI.f197658h;
                h1 h1Var = new h1(sendAppMessageWrapperUI.getContext());
                h1Var.l(sendAppMessageWrapperUI.mController.x().getIntent().getExtras().getString("Select_Conv_User", null));
                byte[] bArr7 = wXMediaMessage14.thumbData;
                if (bArr7 != null && bArr7.length > 0) {
                    int length = bArr7.length;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(length));
                    arrayList.add(0);
                    arrayList.add(bArr7);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/transmit/SendAppMessageWrapperUI", "dealWeiShiAppBrand", "(Lcom/tencent/mm/opensdk/modelmsg/WXMediaMessage;)Z", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
                    ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/ui/transmit/SendAppMessageWrapperUI", "dealWeiShiAppBrand", "(Lcom/tencent/mm/opensdk/modelmsg/WXMediaMessage;)Z", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                    if (bitmapDecodeByteArray != null) {
                        h1Var.d(bitmapDecodeByteArray, 2);
                    }
                }
                h1Var.g(Boolean.TRUE);
                h1Var.j(R.string.ya);
                h1Var.a(new v4(sendAppMessageWrapperUI, wXMediaMessage14));
                h1Var.k();
            }
            zAa2 = true;
        } else {
            z16 = false;
            WXMediaMessage wXMediaMessage15 = sendAppMessageWrapperUI.f197658h;
            WXEnterpriseCardObject wXEnterpriseCardObject = (WXEnterpriseCardObject) wXMediaMessage15.mediaObject;
            String str10 = wXEnterpriseCardObject.cardInfo;
            if (str10 == null || str10.length() == 0) {
                m2.e("MicroMsg.SendAppMessageWrapperUI", "dealCard fail, card info is empty", null);
            } else {
                Map mapC = da.c(wXEnterpriseCardObject.cardInfo, "msg", null);
                if (mapC != null) {
                    String str11 = (String) mapC.get(".msg.$nickname");
                    if (x8.K0(str11)) {
                        m2.j("MicroMsg.SendAppMessageWrapperUI", "dealBusinessCard error, nickname not in xml", null);
                    } else {
                        StringBuilder sb6 = new StringBuilder();
                        String strMa = wXEnterpriseCardObject.msgType == 66 ? ((ox0.i2) ((mx0.b0) n0.c(mx0.b0.class))).ma("3552365301", "openim_card_type_name", mx0.a0.TYPE_WORDING) : null;
                        sb6.append(TextUtils.isEmpty(strMa) ? sendAppMessageWrapperUI.getResources().getString(R.string.vb) : String.format("[%s]", strMa));
                        sb6.append(str11);
                        if (i1.l(sendAppMessageWrapperUI.mController, sb6.toString(), sendAppMessageWrapperUI.f197656f.field_appId.equals("wx4310bbd51be7d979") ? "" : sendAppMessageWrapperUI.f197655e, true, "", new v4(sendAppMessageWrapperUI, wXMediaMessage15)) != null) {
                            zAa2 = true;
                        }
                    }
                }
            }
            zAa2 = z16;
        }
        if (zAa2) {
            return;
        }
        m2.e("MicroMsg.SendAppMessageWrapperUI", "deal fail, result is false, wxMsg.getType()=%d", Integer.valueOf(type));
        sendAppMessageWrapperUI.finish();
    }

    public static void L6(SendAppMessageWrapperUI sendAppMessageWrapperUI) {
        int i16 = sendAppMessageWrapperUI.f197659i;
        if (i16 == 0 || i16 == 3) {
            Intent intent = new Intent();
            intent.putExtra("Select_Report_Args", d5.a(sendAppMessageWrapperUI.getIntent().getExtras(), -2));
            sendAppMessageWrapperUI.setResult(0, intent);
        } else {
            d5.c(sendAppMessageWrapperUI, d5.a(sendAppMessageWrapperUI.getIntent().getExtras(), -2), true, false);
        }
        sendAppMessageWrapperUI.finish();
    }

    public static void M6(SendAppMessageWrapperUI sendAppMessageWrapperUI) {
        sendAppMessageWrapperUI.getClass();
        m2.j("MicroMsg.SendAppMessageWrapperUI", "finishOKWhenCancel", null);
        sendAppMessageWrapperUI.f197672y = true;
        d5.c(sendAppMessageWrapperUI, d5.a(sendAppMessageWrapperUI.getIntent().getExtras(), 0), true, true);
        sendAppMessageWrapperUI.finish();
    }

    public final boolean N6() {
        m2.j("MicroMsg.SendAppMessageWrapperUI", "blockInvalidToken block %b", Boolean.valueOf(this.f197667t));
        return this.f197667t;
    }

    public final boolean O6(WXMediaMessage wXMediaMessage) {
        ((b0) n0.c(b0.class)).getClass();
        WXMusicVideoObject wXMusicVideoObject = (WXMusicVideoObject) wXMediaMessage.mediaObject;
        String str = wXMusicVideoObject.hdAlbumThumbFilePath;
        String strX6 = X6(wXMediaMessage.thumbData);
        if (!strX6.isEmpty()) {
            str = strX6;
        }
        jn4.b bVar = new jn4.b();
        bVar.G(qc.c(wXMusicVideoObject.singerName, ""));
        bVar.C(qc.c(wXMusicVideoObject.albumName, ""));
        bVar.E(qc.c(wXMusicVideoObject.musicGenre, ""));
        bVar.D(qc.c(Long.valueOf(wXMusicVideoObject.issueDate), ""));
        bVar.B(qc.b(Integer.valueOf(wXMusicVideoObject.duration), 0));
        b bVar2 = new b();
        String strC = qc.c(wXMediaMessage.title, "");
        int i16 = bVar2.f437858d;
        bVar2.set(i16 + 2, strC);
        bVar2.set(i16 + 3, qc.c(wXMediaMessage.description, ""));
        bVar2.set(i16 + 9, qc.c(wXMusicVideoObject.musicUrl, ""));
        String strC2 = qc.c(wXMusicVideoObject.musicDataUrl, "");
        int i17 = bVar2.f17155e;
        bVar2.set(i17 + 2, strC2);
        bVar2.set(i17 + 46, qc.c(wXMusicVideoObject.songLyric, ""));
        bVar2.set(i17 + 45, str);
        bVar2.set(i17 + 48, bVar);
        c cVar = new c();
        cVar.r(bVar2);
        lz4.c cVar2 = new lz4.c();
        cVar2.m(str);
        cVar2.o(cVar);
        t tVar = new t();
        tVar.f215825a = new v4(this, wXMediaMessage);
        tVar.f215828d = new u4(this, strX6);
        a0.bc();
        tVar.f215827c = y.f215832a;
        tVar.f215829e.f215830a = 4;
        return ((b45.b0) ((a0) n0.c(a0.class))).aa(this, cVar2, this.f197657g, tVar);
    }

    public final void P6(WXMediaMessage wXMediaMessage, String str, int i16) {
        int i17 = this.f197659i;
        if (i17 == 0 || i17 == 3) {
            ub.d().a(38, 1);
            LinkedList linkedList = new LinkedList(x8.P1(this.f197657g.split(",")));
            int i18 = this.f197659i == 3 ? 1 : 0;
            h6 h6Var = new h6();
            h6Var.f12124a = this.f197673z;
            h6Var.f12125b = this.f197665r;
            h6Var.f12128e = this.A;
            a7.l(this, getIntent(), this.f197656f, wXMediaMessage, linkedList, i18, this.f197663p, N6(), this.f197664q, this.f197670w, this.f197671x, 1, new b5(this, wXMediaMessage, str, i16, linkedList), h6Var);
            return;
        }
        if (q0.g() != null) {
            cw3.n0 n0VarG = q0.g();
            m mVar = this.f197656f;
            String str2 = mVar.field_appId;
            String str3 = mVar.field_appName;
            x7 x7Var = (x7) n0VarG;
            x7Var.getClass();
            SnsMethodCalculate.markStartTimeMs("shareAppMsg", "com.tencent.mm.plugin.sns.model.UploadManager");
            h8 h8VarS = x7Var.s(wXMediaMessage, str, str2, str3);
            if (h8VarS == null) {
                SnsMethodCalculate.markEndTimeMs("shareAppMsg", "com.tencent.mm.plugin.sns.model.UploadManager");
            } else {
                h8VarS.R(wXMediaMessage.mediaTagName);
                h8VarS.T(str2, wXMediaMessage.messageExt, wXMediaMessage.messageAction);
                if (i16 > dw3.a.f216871a) {
                    h8VarS.t(1, 1);
                }
                h8VarS.i();
                SnsMethodCalculate.markEndTimeMs("shareAppMsg", "com.tencent.mm.plugin.sns.model.UploadManager");
            }
            ((x7) q0.g()).d();
        }
        d5.c(this, d5.a(getIntent().getExtras(), 0), true, false);
        finish();
    }

    public final void Q6(int i16, Object obj, WXMediaMessage wXMediaMessage, String str, int i17, LinkedList linkedList) {
        if (i16 == 1) {
            c7.c(this.f197668u, this.f197656f, wXMediaMessage, linkedList);
        } else if (i16 == 2 || i16 == 3) {
            S6(str, linkedList, i17);
        }
    }

    public final void R6() {
        try {
            r3 r3Var = this.f197661n;
            if (r3Var == null || !r3Var.isShowing()) {
                return;
            }
            this.f197661n.dismiss();
        } catch (Exception unused) {
        }
    }

    public final void S6(String str, LinkedList linkedList, int i16) {
        String string;
        boolean z16;
        if (this.f197656f.field_appId.equals("wx4310bbd51be7d979")) {
            string = null;
        } else {
            i0 i0Var = (i0) n0.c(i0.class);
            m mVar = this.f197656f;
            string = getString(R.string.bay, ((cs.c) i0Var).Ba(this, mVar, mVar.field_appName));
        }
        if ((!this.f197663p && N6()) || string == null) {
            string = getString(R.string.bax);
        }
        String str2 = string;
        String string2 = getString(R.string.bb5);
        b45.d5 d5Var = new b45.d5(this);
        e5 e5Var = new e5(this);
        g45.a aVar = g45.b.f236073a;
        if (g45.b.f236073a == g45.a.f236070e) {
            AtomicInteger atomicInteger = g45.b.f236075c;
            atomicInteger.incrementAndGet();
            z16 = atomicInteger.get() == g45.b.f236074b;
            if (z16) {
                g45.b.f236073a = g45.a.f236071f;
                atomicInteger.set(0);
            }
        } else {
            z16 = true;
        }
        if (z16) {
            if (this.f197666s) {
                e5Var.a(true, str, i16);
            } else {
                yi1.h.a(this.mController, getString(R.string.bb2), str2, string2, e5Var, d5Var);
            }
        }
        if (str == null || str.length() == 0) {
            m2.j("MicroMsg.SendAppMessageWrapperUI", "summerbig dealSucc, text is empty", null);
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            W6((String) it.next(), str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x02c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void T6(com.tencent.mm.opensdk.modelmsg.WXStateSceneDataObject r17, java.lang.String r18, java.lang.String r19, boolean r20, java.lang.String r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 884
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.transmit.SendAppMessageWrapperUI.T6(com.tencent.mm.opensdk.modelmsg.WXStateSceneDataObject, java.lang.String, java.lang.String, boolean, java.lang.String):void");
    }

    public final void U6(boolean z16, boolean z17, Bundle bundle) {
        Intent intentB;
        String strA;
        if (this.f197663p || !N6()) {
            int i16 = this.f197668u;
            WXMediaMessage wXMediaMessage = this.f197658h;
            m mVar = this.f197656f;
            intentB = tv0.b.b(i16, wXMediaMessage, "", mVar.field_appId, mVar.field_appName, mVar.k(), bundle);
        } else {
            intentB = tv0.b.b(this.f197668u, this.f197658h, "", "", "", this.f197656f.k(), bundle);
        }
        if (intentB == null) {
            finish();
            return;
        }
        if (this.f197658h.getType() == 5 || this.f197658h.getType() == 2 || this.f197658h.getType() == 38) {
            String str = this.f197656f.field_appId;
            strA = k2.a("app_" + this.f197656f.field_appId);
            i2 i2VarC = k2.d().c(strA, true);
            i2VarC.i("prePublishId", "app_" + this.f197656f.field_appId);
            WXMediaMessage.IMediaObject iMediaObject = this.f197658h.mediaObject;
            if (iMediaObject instanceof WXWebpageObject) {
                i2VarC.i("url", ((WXWebpageObject) iMediaObject).webpageUrl);
            }
        } else {
            strA = null;
        }
        if ("wx5dfbe0a95623607b".equals(this.f197656f.field_appId)) {
            if (this.f197658h.getType() == 5) {
                m2.j("MicroMsg.SendAppMessageWrapperUI", "report(17256) url, to timeline, appId : %s", this.f197656f.field_appId);
                g0.INSTANCE.c(17256, strA, 2);
            } else if (this.f197658h.getType() == 38) {
                m2.j("MicroMsg.SendAppMessageWrapperUI", "report(17256) video file, to timeline, appId : %s", this.f197656f.field_appId);
                g0.INSTANCE.c(17256, strA, 1);
            }
        }
        intentB.putExtra("reportSessionId", strA);
        intentB.putExtra("KSnsUploadFromSkipCompress", z17);
        intentB.putExtra("SendAppMessageWrapper_TokenValid", this.f197663p);
        intentB.putExtra("SendAppMessageWrapper_PkgName", this.f197664q);
        if (z16) {
            oq4.l.n(this, "sns", ".ui.SnsUploadUI", intentB, 1);
        } else {
            oq4.l.j(this, "sns", ".ui.SnsUploadUI", intentB, null);
        }
    }

    public final void V6(List list, String str) {
        for (int i16 = 0; i16 < list.size(); i16++) {
            W6((String) list.get(i16), str);
        }
    }

    public final boolean W6(String str, String str2) {
        HashMap mapA;
        int i16 = 0;
        int i17 = 4;
        if (d3.E4(str)) {
            mapA = k1.a(str2);
            if (mapA != null) {
                i17 = 5;
                i16 = 1;
            }
        } else {
            mapA = null;
        }
        if (v1.a(str)) {
            t1 t1VarA = u1.a(str);
            t1VarA.h(str);
            t1VarA.e(str2);
            t1VarA.i(b2.A(str));
            t1VarA.f216435f = i16;
            t1VarA.f216437h = mapA;
            t1VarA.b();
        } else {
            t1 t1VarA2 = u1.a(str);
            t1VarA2.h(str);
            t1VarA2.e(str2);
            t1VarA2.i(b2.A(str));
            t1VarA2.f216435f = i16;
            t1VarA2.f216437h = mapA;
            t1VarA2.f216438i = i17;
            t1VarA2.a().a();
        }
        return true;
    }

    public final String X6(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        r7 r7Var = q7.f199827a;
        r6 r6VarI0 = vj0.b.i0("OpenSdk");
        if (!r6VarI0.m()) {
            r6VarI0.H();
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(r6VarI0.n());
        sb6.append("/");
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        String string = sb6.toString();
        int iT = w6.T(string, bArr, 0, bArr.length);
        if (iT == 0) {
            return string;
        }
        m2.e("MicroMsg.SendAppMessageWrapperUI", "saveBytesToTemp, failed to write temp file, ret = " + iT, null);
        return "";
    }

    public final void Y6(List list, WXMediaMessage wXMediaMessage) {
        if (x8.L0(list) || wXMediaMessage == null || wXMediaMessage.mediaObject == null) {
            m2.s("MicroMsg.SendAppMessageWrapperUI", "sendAppMsg: error toUserList:%s wxMediaMessage:%s", list, wXMediaMessage);
            return;
        }
        m2.j("MicroMsg.SendAppMessageWrapperUI", "sendWxMediaMessage() called with: toUserList = [" + list + "], wxMediaMessage = [" + wXMediaMessage + "]", null);
        for (int i16 = 0; i16 < list.size(); i16++) {
            String str = (String) list.get(i16);
            if (x8.K0(str) || wXMediaMessage.mediaObject == null) {
                m2.s("MicroMsg.SendAppMessageWrapperUI", "sendAppMsg: error userName:%s wxMediaMessage:%s", str, wXMediaMessage);
            } else {
                m mVar = this.f197656f;
                t0.E(wXMediaMessage, mVar.field_appId, mVar.field_appName, str, 2, null, null, 0, new com.tencent.mm.pluginsdk.model.app.a());
            }
        }
    }

    public final void Z6(DialogInterface.OnCancelListener onCancelListener) {
        R6();
        this.f197661n = r3.g(this, getString(R.string.ggc), true, 0, onCancelListener);
    }

    public final void a7(String str, byte[] bArr, b45.j2 j2Var) {
        if (x8.K0(str) && bArr != null && bArr.length > 0) {
            m2.j("MicroMsg.SendAppMessageWrapperUI", "uploadMusicVideoImage upload thumbData: %s", Integer.valueOf(bArr.length));
            ((c30.i) ((c0) n0.c(c0.class))).getClass();
            str = c2.ya().S0(null, w.f378984i, bArr);
        }
        if (x8.K0(str)) {
            j2Var.a(null, true);
            return;
        }
        Z6(null);
        ((rd5.t0) rd5.t0.f344539d).h(new h2(str, j2Var), "MusicVideoShareUploadImage");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.SendAppMessageWrapperUI", "onActivityResult requestCode " + i16 + " resultCode " + i17, null);
        if (i16 == 1) {
            if (i17 == -1) {
                d5.c(this, d5.a(getIntent().getExtras(), 0), true, false);
            } else {
                d5.c(this, d5.a(getIntent().getExtras(), 0), true, true);
            }
            finish();
            return;
        }
        if (i16 != 2 || i17 != -1) {
            if (i16 == 3) {
                if (i17 == -1) {
                    d5.c(this, d5.a(getIntent().getExtras(), 0), true, false);
                } else {
                    d5.c(this, d5.a(getIntent().getExtras(), 0), true, true);
                }
                finish();
                return;
            }
            return;
        }
        WXMediaMessage.IMediaObject iMediaObject = this.f197658h.mediaObject;
        if (!(iMediaObject instanceof WXVideoFileObject)) {
            if (iMediaObject instanceof WXGameVideoFileObject) {
                WXGameVideoFileObject wXGameVideoFileObject = (WXGameVideoFileObject) iMediaObject;
                String stringExtra = intent.getStringExtra("K_SEGMENTVIDEOPATH");
                wXGameVideoFileObject.filePath = stringExtra;
                if (!x8.K0(stringExtra) && w6.k(wXGameVideoFileObject.filePath)) {
                    U6(true, false, null);
                    return;
                } else {
                    setResult(-5);
                    finish();
                    return;
                }
            }
            return;
        }
        WXVideoFileObject wXVideoFileObject = (WXVideoFileObject) iMediaObject;
        String stringExtra2 = intent.getStringExtra("K_SEGMENTVIDEOPATH");
        wXVideoFileObject.filePath = stringExtra2;
        m2.j("MicroMsg.SendAppMessageWrapperUI", "handleVideoFileMsgCompressResult videoPath: %s", stringExtra2);
        if (x8.K0(wXVideoFileObject.filePath) || !w6.k(wXVideoFileObject.filePath)) {
            m2.e("MicroMsg.SendAppMessageWrapperUI", "handleVideoFileMsgCompressResult videoFile invalid", null);
            setResult(-5);
            finish();
        } else {
            int i18 = this.f197659i;
            if (i18 == 1) {
                U6(true, false, null);
            } else {
                m2.e("MicroMsg.SendAppMessageWrapperUI", "handleVideoFileMsgCompressResult unexpected scene: %s", Integer.valueOf(i18));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:364:0x0302 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0416  */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.transmit.SendAppMessageWrapperUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f197662o) {
            SharedPreferences sharedPreferences = getSharedPreferences(a3.e(), 0);
            setRequestedOrientation(1);
            sharedPreferences.edit().putBoolean("settings_landscape_mode", false).commit();
        }
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        hideVKB();
        return super.onTouchEvent(motionEvent);
    }
}
