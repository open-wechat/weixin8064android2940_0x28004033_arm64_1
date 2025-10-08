package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.autogen.events.ExDeviceSendDataToNetworkDeviceStateEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import dl.b7;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

/* loaded from: classes10.dex */
public abstract class p {
    /* JADX WARN: Removed duplicated region for block: B:153:0x00d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(java.lang.String r9, long r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.model.p.a(java.lang.String, long):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:325:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0207  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(wq4.s44 r35, dm.l r36, long r37, java.lang.String r39, java.lang.String r40) {
        /*
            Method dump skipped, instructions count: 1988
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.model.p.b(wq4.s44, dm.l, long, java.lang.String, java.lang.String):boolean");
    }

    public static String c(zv1.b bVar) {
        String strF;
        if (bVar == null) {
            return "";
        }
        if (!x8.K0(bVar.f248198y)) {
            strF = bVar.f248198y;
        } else if (x8.K0(bVar.B)) {
            long j16 = bVar.field_mac;
            strF = j16 != 0 ? ew1.i.f(j16) : !x8.K0(bVar.field_deviceID) ? bVar.field_deviceID : null;
        } else {
            strF = bVar.B;
        }
        return strF == null ? "" : strF;
    }

    public static String d(Element element, String str) {
        NodeList elementsByTagName = element.getElementsByTagName(str);
        return elementsByTagName.getLength() > 0 ? elementsByTagName.item(0).getTextContent() : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00a4 A[PHI: r10
  0x00a4: PHI (r10v6 ??) = (r10v7 ??), (r10v8 ??), (r10v8 ??), (r10v8 ??) binds: [B:151:0x00a2, B:122:0x005e, B:126:0x0065, B:123:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0098 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [com.tencent.mm.network.f2] */
    /* JADX WARN: Type inference failed for: r10v6, types: [com.tencent.mm.network.f2] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [com.tencent.mm.network.f2] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] e(java.lang.String r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 199
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.exdevice.model.p.e(java.lang.String):byte[]");
    }

    public static Boolean f(i8 i8Var) {
        return (i8Var == null || i8Var.getMsgId() == 0) ? Boolean.FALSE : Boolean.valueOf(i8Var.r2());
    }

    public static Boolean g(i8 i8Var) {
        rn0.q qVarU;
        if (i8Var == null || i8Var.getMsgId() == 0) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(i8Var.n2() && (qVarU = rn0.q.u(i8Var.j())) != null && qVarU.f347435i == 6);
    }

    public static Boolean h(i8 i8Var) {
        if (i8Var == null || i8Var.getMsgId() == 0) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(i8Var.getType() == 3);
    }

    public static Boolean i(i8 i8Var) {
        if (i8Var == null || i8Var.getMsgId() == 0) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(i8Var.getType() == 62);
    }

    public static Boolean j(i8 i8Var) {
        if (i8Var == null || i8Var.getMsgId() == 0) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(i8Var.getType() == 43);
    }

    public static void k(String str, int i16) {
        ExDeviceSendDataToNetworkDeviceStateEvent exDeviceSendDataToNetworkDeviceStateEvent = new ExDeviceSendDataToNetworkDeviceStateEvent();
        b7 b7Var = exDeviceSendDataToNetworkDeviceStateEvent.f51513g;
        b7Var.f212383c = str;
        if (i16 >= 100) {
            b7Var.f212381a = "send_data_sucess";
        } else {
            b7Var.f212381a = "send_data_sending";
        }
        b7Var.f212382b = i16;
        exDeviceSendDataToNetworkDeviceStateEvent.e();
    }

    public static void l(String str, String str2) {
        ExDeviceSendDataToNetworkDeviceStateEvent exDeviceSendDataToNetworkDeviceStateEvent = new ExDeviceSendDataToNetworkDeviceStateEvent();
        b7 b7Var = exDeviceSendDataToNetworkDeviceStateEvent.f51513g;
        b7Var.f212381a = str2;
        b7Var.f212383c = str;
        exDeviceSendDataToNetworkDeviceStateEvent.e();
    }

    public static void m(String str, String str2, byte[] bArr) {
        ExDeviceSendDataToNetworkDeviceStateEvent exDeviceSendDataToNetworkDeviceStateEvent = new ExDeviceSendDataToNetworkDeviceStateEvent();
        b7 b7Var = exDeviceSendDataToNetworkDeviceStateEvent.f51513g;
        b7Var.f212381a = str2;
        b7Var.f212383c = str;
        b7Var.f212384d = bArr;
        exDeviceSendDataToNetworkDeviceStateEvent.e();
    }
}
