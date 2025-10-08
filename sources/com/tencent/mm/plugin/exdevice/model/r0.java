package com.tencent.mm.plugin.exdevice.model;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Collections;
import wq4.s44;
import wq4.t44;

/* loaded from: classes10.dex */
public class r0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z0 f93507d;

    public r0(z0 z0Var) {
        this.f93507d = z0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        int i16;
        String strSubstring;
        String strQ;
        com.tencent.mm.vfs.x1 x1VarM;
        z0 z0Var = this.f93507d;
        try {
            String str = vj0.b.l() + String.format("%s%d.%s", "image", Integer.valueOf(z0Var.I.hashCode()), "jpg");
            byte[] bArrE = p.e(z0Var.I);
            String strSubstring2 = null;
            if (bArrE == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "get image error !", null);
                p.l(z0Var.L, "send_data_failed");
                return;
            }
            int length = bArrE.length;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(length));
            arrayList.add(0);
            arrayList.add(bArrE);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/exdevice/model/ExdeviceSendDataToNetworkDevice$1", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
            ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/plugin/exdevice/model/ExdeviceSendDataToNetworkDevice$1", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            z0Var.f(bitmapDecodeByteArray, str);
            z0Var.f93582n = str;
            if (str == null && !w6.k(str)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "mSnsImagePath is null or file not exist!", null);
                p.l(z0Var.L, "send_data_failed");
                return;
            }
            t44 t44Var = new t44();
            String str2 = z0Var.f93582n;
            if (str2 == null || str2.length() <= 0) {
                i16 = -1;
                strSubstring = null;
                strQ = null;
            } else {
                z7 z7VarA = z7.a(str2);
                String str3 = z7VarA.f199965f;
                if (str3 != null) {
                    String strK = e8.k(str3, false, false);
                    if (!str3.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                strSubstring = z7VarA.f199965f;
                int iLastIndexOf = strSubstring.lastIndexOf("/");
                if (iLastIndexOf >= 0) {
                    strSubstring = strSubstring.substring(iLastIndexOf + 1);
                }
                com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                long j16 = 0;
                if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
                    j16 = x1VarM.f199919c;
                }
                i16 = (int) j16;
                strSubstring2 = strSubstring.substring(strSubstring.lastIndexOf(".") + 1, strSubstring.length());
                strQ = w6.q(str2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "downloadImageRunnable filePath %s", str2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "downloadImageRunnable fileSize %s", Integer.valueOf(i16));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "downloadImageRunnable fileMd5 %s", strQ);
            }
            t44Var.f410466d = strSubstring2;
            t44Var.f410467e = strSubstring;
            t44Var.f410468f = i16;
            t44Var.f410469g = strQ;
            s44 s44Var = z0Var.f93574J;
            s44Var.f409591g = t44Var;
            s44Var.f409588d = 3;
            rg0.j1.n().f345592b.g(new g2(s44Var, z0Var.K, z0Var.L, z0Var.M));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", e16, "", new Object[0]);
        }
    }
}
