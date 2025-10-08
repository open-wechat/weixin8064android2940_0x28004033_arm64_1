package cz1;

import android.graphics.Rect;
import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes9.dex */
public class h {
    public i a(String str, boolean z16) {
        if (!w6.k(str)) {
            m2.s("MicroMsg.ExtQbarYuvRetrieverFactory", "hy: handle not exist", null);
            return null;
        }
        byte[] bArrO = w6.O(str, 0, -1);
        if (bArrO == null || bArrO.length <= 14) {
            m2.s("MicroMsg.ExtQbarYuvRetrieverFactory", "hy: invalid yuv handle file!!", null);
            return null;
        }
        String strG = z16 ? rj.k.g(bArrO) : null;
        byte[] bArr = new byte[4];
        System.arraycopy(bArrO, 0, bArr, 0, 4);
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArrO, 4, bArr2, 0, 4);
        byte[] bArr3 = new byte[4];
        System.arraycopy(bArrO, 8, bArr3, 0, 4);
        byte[] bArr4 = new byte[4];
        System.arraycopy(bArrO, 12, bArr4, 0, 4);
        byte[] bArr5 = new byte[4];
        System.arraycopy(bArrO, 16, bArr5, 0, 4);
        byte[] bArr6 = new byte[4];
        System.arraycopy(bArrO, 20, bArr6, 0, 4);
        byte[] bArr7 = new byte[4];
        System.arraycopy(bArrO, 24, bArr7, 0, 4);
        int length = bArrO.length - 28;
        SparseArray sparseArray = j.f207011a;
        byte[] bArr8 = (byte[]) sparseArray.get(length);
        if (bArr8 == null) {
            bArr8 = new byte[length];
            sparseArray.put(length, bArr8);
        }
        System.arraycopy(bArrO, 28, bArr8, 0, length);
        int iA = j.a(bArr);
        int iA2 = j.a(bArr2);
        int iA3 = j.a(bArr3);
        int iA4 = j.a(bArr4);
        i iVar = new i(bArr8, iA, iA2, j.a(bArr7), new Rect(iA3, iA4, j.a(bArr5) + iA3, j.a(bArr6) + iA4), strG);
        m2.j("MicroMsg.ExtQbarYuvRetrieverFactory", "hy: retrieved result: %s", iVar);
        return iVar;
    }
}
