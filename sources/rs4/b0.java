package rs4;

import android.content.Context;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import qp4.o1;
import wq4.yf5;

/* loaded from: classes9.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yf5 f349245d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f349246e;

    public b0(g0 g0Var, yf5 yf5Var) {
        this.f349246e = g0Var;
        this.f349245d = yf5Var;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        char c16;
        int i16;
        yj.b bVarB;
        yj.a aVar;
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.obj = this.f349245d;
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        Context context = a3.f181960a;
        g0 g0Var = this.f349246e;
        String strD = g0Var.d();
        String strB = g0Var.b();
        String str = g0Var.f349274m;
        String strB2 = o1.b(context);
        if (strB2 == null || strD == null || strB == null) {
            c16 = '\uffff';
        } else {
            try {
                File file = new File(strB2);
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
                File file2 = new File(strB);
                File file3 = new File(strD);
                if (file.exists() && file3.exists()) {
                    if (a3.f181960a.getApplicationInfo().targetSdkVersion > 29 || (bVarB = yj.b.b(strB2)) == null || (aVar = bVarB.f437124a) == null) {
                        i16 = 0;
                    } else {
                        i16 = aVar.f437123a + 8;
                        m2.j("MicroMsg.UpdateUtil", "MicroMsg.MergePatchApk:extLen = %d", Integer.valueOf(i16));
                    }
                    if ((i16 != 0 ? yj.g.b(randomAccessFile, file2, file3, i16) : ne5.a.a(randomAccessFile, file2, file3, 0)) != 1) {
                        m2.s("MicroMsg.UpdateUtil", "MicroMsg.MergePatchApk:merge failed in patchLessMemory()", null);
                        randomAccessFile.close();
                    } else {
                        randomAccessFile.close();
                        c16 = !str.equalsIgnoreCase(yj.k.b(strB)) ? '\ufffe' : (char) 0;
                    }
                } else {
                    m2.s("MicroMsg.UpdateUtil", "MicroMsg.MergePatchApk: file not found in merge(): oldFile.exists()=" + file.exists() + ", newFile.exists()=" + file2.exists() + ", patch.exists()=" + file3.exists(), null);
                    randomAccessFile.close();
                }
            } catch (Exception unused) {
                m2.s("MicroMsg.UpdateUtil", "MicroMsg.MergePatchApk:Exception in merge()", null);
            }
            c16 = '\uffff';
        }
        m2.j("MicroMsg.NetSceneGetUpdatePackFromCDN", "gen new apk finish, time cost = " + (System.currentTimeMillis() - lValueOf.longValue()), null);
        if (c16 == 0) {
            messageObtain.arg1 = 0;
            g0Var.f349276o.sendMessage(messageObtain);
            return;
        }
        m2.e("MicroMsg.NetSceneGetUpdatePackFromCDN", "updateByPatch error in genNewAPKInNewThread()", null);
        w6.h(g0Var.b());
        if (c16 == '\uffff') {
            messageObtain.arg1 = 3;
            g0Var.f349276o.sendMessage(messageObtain);
        } else if (c16 == '\ufffe') {
            messageObtain.arg1 = 4;
            g0Var.f349276o.sendMessage(messageObtain);
        }
    }
}
