package tq4;

import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.protocal.MMProtocalJni;
import io.flutter.embedding.android.KeyboardMap;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import wq4.a66;
import wq4.ju3;

/* loaded from: classes8.dex */
public abstract class ci {
    public static Map a(byte[] bArr) {
        if (com.tencent.mm.sdk.platformtools.x8.M0(bArr)) {
            return null;
        }
        try {
            a66 a66Var = (a66) new a66().parseFrom(bArr);
            if (a66Var == null) {
                return null;
            }
            LinkedList linkedList = a66Var.f394497e;
            if (linkedList.size() != a66Var.f394496d) {
                return null;
            }
            HashMap map = new HashMap();
            for (int i16 = 0; i16 < a66Var.f394496d; i16++) {
                map.put(Integer.valueOf(((ju3) linkedList.get(i16)).f402691d), Long.valueOf(((ju3) linkedList.get(i16)).f402692e & KeyboardMap.kValueMask));
            }
            if (map.size() != a66Var.f394496d) {
                return null;
            }
            return map;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean b(byte[] bArr, byte[] bArr2) {
        Map mapA = a(bArr);
        if (mapA == null) {
            return true;
        }
        Map mapA2 = a(bArr2);
        if (mapA2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SyncKeyUtil", "dkpush svr sync key failed", null);
            return false;
        }
        HashMap map = (HashMap) mapA2;
        for (Integer num : map.keySet()) {
            Long l16 = (Long) ((HashMap) mapA).get(num);
            Long l17 = (Long) map.get(num);
            if (l16 == null || l17.longValue() > l16.longValue()) {
                return true;
            }
        }
        return false;
    }

    public static byte[] c(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length <= 0) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SyncKeyUtil", "newKey is null", null);
            return null;
        }
        PByteArray pByteArray = new PByteArray();
        try {
            if (MMProtocalJni.mergeSyncKey(bArr, bArr2, pByteArray)) {
                return pByteArray.value;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SyncKeyUtil", "merge key failed", null);
            return null;
        } catch (IncompatibleClassChangeError e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Crash", e16, "NoSuchMethod MMProtocalJni.mergeSyncKey", new Object[0]);
            throw ((IncompatibleClassChangeError) new IncompatibleClassChangeError("NoSuchMethod MMProtocalJni.mergeSyncKey").initCause(e16));
        }
    }

    public static String d(byte[] bArr) {
        Map mapA;
        if (!com.tencent.mm.sdk.platformtools.x8.M0(bArr) && (mapA = a(bArr)) != null) {
            HashMap map = (HashMap) mapA;
            if (map.size() >= 1) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(" MsgKey:" + map.get(2));
                stringBuffer.append(" profile:" + map.get(1));
                stringBuffer.append(" contact:" + map.get(3));
                stringBuffer.append(" chatroom:" + map.get(11));
                stringBuffer.append(" Bottle:" + map.get(7));
                stringBuffer.append(" QContact:" + map.get(5));
                return stringBuffer.toString();
            }
        }
        return "";
    }
}
