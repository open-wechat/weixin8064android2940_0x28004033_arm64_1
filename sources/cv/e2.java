package cv;

import android.graphics.Bitmap;
import com.tencent.mm.autogen.events.SendAppMsgEvent;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.pigeon.biz.BizShareInfo;
import dl.jt;
import dl.mt;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class e2 {

    /* renamed from: a */
    public static final e2 f206205a;

    /* renamed from: b */
    public static final int f206206b;

    /* renamed from: c */
    public static String f206207c;

    static {
        e2 e2Var = new e2();
        f206205a = e2Var;
        f206206b = e2Var.hashCode();
    }

    public static final WXMediaMessage a(e2 e2Var, BizShareInfo bizShareInfo) {
        e2Var.getClass();
        String url = bizShareInfo.getUrl();
        if (url == null || url.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizFlutterShareMsgHelper", "convert fail, link is null", null);
            return null;
        }
        WXMediaMessage wXMediaMessage = new WXMediaMessage();
        WXWebpageObject wXWebpageObject = new WXWebpageObject();
        wXWebpageObject.webpageUrl = bizShareInfo.getUrl();
        wXMediaMessage.mediaObject = wXWebpageObject;
        wXMediaMessage.title = bizShareInfo.getTitle();
        wXMediaMessage.description = bizShareInfo.getDesc();
        return wXMediaMessage;
    }

    public static final void b(e2 e2Var, WXMediaMessage wXMediaMessage, String str, BizShareInfo bizShareInfo, String str2) {
        e2Var.getClass();
        Bitmap bitmapFa = ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).fa(bizShareInfo.getImgUrl());
        if (bitmapFa != null && !bitmapFa.isRecycled()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterShareMsgHelper", "thumb image is not null", null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapFa.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            wXMediaMessage.thumbData = byteArrayOutputStream.toByteArray();
        }
        String strA = nt0.k2.a(bizShareInfo.getMsgId());
        nt0.i2 i2VarC = nt0.k2.d().c(strA, true);
        Long itemShowType = bizShareInfo.getItemShowType();
        i2VarC.i("_DATA_CENTER_ITEM_SHOW_TYPE", itemShowType != null ? Integer.valueOf((int) itemShowType.longValue()) : null);
        SendAppMsgEvent sendAppMsgEvent = new SendAppMsgEvent();
        jt jtVar = sendAppMsgEvent.f52091g;
        jtVar.f213309a = wXMediaMessage;
        jtVar.f213312d = str;
        jtVar.f213313e = 2;
        jtVar.f213325q = strA;
        if (x8.K0(bizShareInfo.getSrcUsername())) {
            jtVar.f213316h = null;
        } else {
            jtVar.f213314f = bizShareInfo.getSrcUsername();
            jtVar.f213315g = bizShareInfo.getDisplayUsername();
        }
        sendAppMsgEvent.e();
        if (!(!(str2 == null || str2.length() == 0))) {
            str2 = null;
        }
        if (str2 != null) {
            ((a15.a) ((vr.r1) bv4.n0.c(vr.r1.class))).getClass();
            HashMap mapA = com.tencent.mm.ui.k1.a(str2);
            if (!d3.E4(str) || mapA == null) {
                SendMsgEvent sendMsgEvent = new SendMsgEvent();
                mt mtVar = sendMsgEvent.f52094g;
                mtVar.f213611a = str;
                mtVar.f213612b = str2;
                mtVar.f213613c = nt0.b2.A(str);
                mtVar.f213614d = 0;
                sendMsgEvent.e();
                return;
            }
            if (dv0.v1.a(str)) {
                dv0.t1 t1VarB = dv0.u1.b(str, null, 2, null);
                t1VarB.e(str2);
                t1VarB.i(nt0.b2.A(str));
                t1VarB.f216435f = 1;
                t1VarB.f216437h = mapA;
                dv0.t1.d(t1VarB, null, 1, null);
                return;
            }
            dv0.t1 t1VarB2 = dv0.u1.b(str, null, 2, null);
            t1VarB2.h(str);
            t1VarB2.e(str2);
            t1VarB2.i(nt0.b2.A(str));
            t1VarB2.f216435f = 1;
            t1VarB2.f216437h = mapA;
            t1VarB2.f216438i = 5;
            t1VarB2.a().a();
        }
    }

    public final void c(String str, di5.l lVar) {
        String string = null;
        if (!(str != null)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterShareMsgHelper", "downloadImage img url is null", null);
            if (lVar != null) {
                lVar.invoke(null);
                return;
            }
            return;
        }
        if (!x8.K0(str)) {
            String str2 = f206207c;
            if (str2 == null) {
                kotlin.jvm.internal.o.o("imageCacheDir");
                throw null;
            }
            StringBuilder sb6 = new StringBuilder(str2);
            kotlin.jvm.internal.o.d(str);
            byte[] bytes = str.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            sb6.append(rj.k.g(bytes));
            string = sb6.toString();
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizFlutterShareMsgHelper", "downloadImage fullPath=%s", string);
        ((c30.i) ((d30.z) bv4.n0.c(d30.z.class))).da(str, new d2(string, lVar));
    }
}
