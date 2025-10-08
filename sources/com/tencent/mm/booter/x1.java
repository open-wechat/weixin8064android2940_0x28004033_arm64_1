package com.tencent.mm.booter;

import com.tencent.mm.autogen.events.OpenIMSyncEvent;
import com.tencent.mm.autogen.events.SnsSyncEvent;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes11.dex */
public abstract class x1 {
    public static String a(int i16) {
        String str = rg0.b0.i(i16) + "pushSyncResp";
        w6.v(str);
        return str;
    }

    public static void b(int i16, int i17) throws Throwable {
        String strA = a(i17);
        int iD = d(strA, i17);
        w6.h(strA + "/syncResp.bin" + i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifySyncMgr", "consumeData delIndex:%d, total index:%d", Integer.valueOf(i16), Integer.valueOf(iD));
        if (i16 == iD) {
            w6.h(strA + "/syncResp.ini");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifySyncMgr", "consumeData: has consme all respdata", null);
        }
    }

    public static void c(long j16, int i16, a2 a2Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifySyncMgr", "dealWithSelector, selector = " + j16, null);
        if ((256 & j16) != 0) {
            SnsSyncEvent snsSyncEvent = new SnsSyncEvent();
            snsSyncEvent.f52182g.f214506a = 4;
            snsSyncEvent.e();
        }
        if ((2097152 & j16) != 0) {
            new OpenIMSyncEvent().e();
        }
        if ((j16 & (-16777217) & (-33) & (-257) & (-2097153) & 2) != 0) {
            new dv0.i0().doScene(com.tencent.mm.network.u2.c(), new z1(a2Var));
        }
    }

    public static int d(String str, int i16) throws Throwable {
        byte[] bArrO = w6.O(str + "/syncResp.ini", 0, -1);
        if (x8.M0(bArrO)) {
            return 0;
        }
        try {
            return Integer.parseInt(new String(bArrO));
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public static String e(byte[] bArr) {
        if (x8.M0(bArr)) {
            return "buf is nullOrNil";
        }
        if (bArr.length == 1) {
            return "buf.len is 1: " + Integer.toHexString(bArr[0]);
        }
        return "buf last two[len:" + bArr.length + "]: %s, %s" + Integer.toHexString(bArr[bArr.length - 2] & 255) + ", " + Integer.toHexString(bArr[bArr.length - 1] & 255);
    }

    public static byte[] f(PInt pInt, int i16) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifySyncMgr", "readFile", null);
        String strA = a(i16);
        int iD = d(strA, i16);
        for (int i17 = 1; i17 <= iD; i17++) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifySyncMgr", "readFile: " + i17, null);
            String str = strA + "/syncResp.bin" + i17;
            if (w6.k(str)) {
                byte[] bArrO = w6.O(str, 0, -1);
                if (x8.M0(bArrO)) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NotifySyncMgr", "readFile getdata null, read again", null);
                    bArrO = w6.O(str, 0, -1);
                }
                String strG = rj.k.g((vn.w0.g(true) + i16).getBytes());
                byte[] bArrB = rj.p.b(bArrO, strG.getBytes());
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifySyncMgr", "readFile, index:[%d of %d], dump data:%s -> %s, key:%s", Integer.valueOf(i17), Integer.valueOf(iD), e(bArrO), e(bArrB), e(strG.getBytes()));
                if (!x8.M0(bArrB)) {
                    pInt.value = i17;
                    return bArrB;
                }
            }
        }
        return null;
    }

    public static boolean g(byte[] bArr, int i16) throws NoSuchAlgorithmException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifySyncMgr", "writeFile", null);
        String strA = a(i16);
        int iD = d(strA, i16) + 1;
        String str = strA + "/syncResp.bin" + iD;
        String strG = rj.k.g((vn.w0.g(true) + i16).getBytes());
        byte[] bArrC = rj.p.c(bArr, strG.getBytes());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifySyncMgr", "writeFile %d, len:%d, resultLen:%d, file:%s, dump %s -> %s, key:%s", Integer.valueOf(iD), Integer.valueOf(bArr.length), Integer.valueOf(bArrC.length), str, e(bArr), e(bArrC), e(strG.getBytes()));
        if (x8.M0(bArrC)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NotifySyncMgr", "encry failed", null);
            return false;
        }
        int iT = w6.T(str, bArrC, 0, bArrC.length);
        boolean zK = w6.k(str);
        if (iT != 0 || !zK) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NotifySyncMgr", "writeFile failed:!!!!!, writeResult:%d, writedFileExit:%b", Integer.valueOf(iT), Boolean.valueOf(zK));
            return false;
        }
        byte[] bytes = (iD + "").getBytes();
        w6.T(strA + "/syncResp.ini", bytes, 0, bytes.length);
        return true;
    }
}
