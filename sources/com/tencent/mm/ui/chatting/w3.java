package com.tencent.mm.ui.chatting;

import android.graphics.Bitmap;
import com.tencent.mm.ui.transmit.MsgRetransmitUI;
import java.io.ByteArrayOutputStream;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public abstract class w3 {
    public static rn0.q a(String str, rn0.q0 q0Var) {
        rn0.q qVar = new rn0.q();
        qVar.f347423f = q0Var.f347508d;
        qVar.f347427g = q0Var.f347515n;
        qVar.f347435i = 33;
        qVar.f347430g2 = q0Var.f347520r;
        qVar.f347426f2 = q0Var.f347521s;
        qVar.f347434h2 = q0Var.f347524v;
        qVar.f347494w2 = q0Var.f347523u;
        qVar.f347498x2 = q0Var.f347522t;
        qVar.f347442j2 = "";
        qVar.f347438i2 = 2;
        qVar.f347439j = q0Var.f347509e;
        qVar.f347502y2 = q0Var.f347526x;
        qVar.I1 = "wxapp_" + q0Var.f347524v + q0Var.f347521s;
        qVar.f347487v = q0Var.f347520r;
        qVar.f347491w = q0Var.f347528y;
        rn0.a aVar = new rn0.a();
        aVar.f347162b = false;
        aVar.f347163c = "";
        qVar.f(aVar);
        if (com.tencent.mm.sdk.platformtools.x8.K0(qVar.f347499y)) {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(str);
            if (q0VarQ0 != null) {
                qVar.f347499y = q0VarQ0.c();
            }
        }
        return qVar;
    }

    public static boolean b(com.tencent.mm.storage.i8 i8Var, int i16) {
        if (i8Var == null || !i8Var.w2()) {
            return false;
        }
        LinkedList linkedList = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(i8Var.getMsgId(), i8Var.j()).f347349i;
        if (!com.tencent.mm.sdk.platformtools.x8.L0(linkedList)) {
            if (i16 < 0 || i16 >= linkedList.size()) {
                i16 = 0;
            }
            if (vt0.m.a(((rn0.q0) linkedList.get(i16)).f347520r)) {
                return true;
            }
        }
        return false;
    }

    public static void c(String str, boolean z16, rn0.q qVar, String str2) {
        try {
            byte[] byteArray = new byte[0];
            Bitmap bitmapF = (com.tencent.mm.sdk.platformtools.x8.K0(str2) || !(str2.startsWith("http://") || str2.startsWith("https://"))) ? null : wt0.d0.f417016a.f(str2, null);
            if (bitmapF == null || bitmapF.isRecycled()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingEditModeSendToAppBrand", "thumb image is null", null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingEditModeSendToAppBrand", "thumb image is not null ", null);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapF.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                byteArray = byteArrayOutputStream.toByteArray();
            }
            byte[] bArr = byteArray;
            int i16 = com.tencent.mm.storage.d3.E4(str) ? 1 : 0;
            Object obj = com.tencent.mm.pluginsdk.model.app.t0.I(qVar, qVar.f347434h2, qVar.f347423f, str, null, bArr).second;
            if (obj != null) {
                MsgRetransmitUI.G6(str, (Long) obj);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14127, qVar.f347434h2, qVar.f347430g2, qVar.f347426f2, qVar.f347423f, qVar.f347427g, "", qVar.f347439j, 0, 1, 2, Integer.valueOf(i16), str, 1, qVar.f347446k2, "");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingEditModeSendToAppBrand", e16, "", new Object[0]);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingEditModeSendToAppBrand", "retransmit sigle app msg error : %s", e16.getLocalizedMessage());
        }
    }
}
