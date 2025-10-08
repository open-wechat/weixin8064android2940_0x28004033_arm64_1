package hj0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.OutputStream;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f262043a = new c();

    public static boolean a(c cVar, Bitmap bm6, Bitmap.CompressFormat format, int i16, OutputStream stream, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            format = Bitmap.CompressFormat.JPEG;
        }
        if ((i17 & 4) != 0) {
            i16 = 80;
        }
        cVar.getClass();
        o.g(bm6, "bm");
        o.g(format, "format");
        o.g(stream, "stream");
        ah0.c cVar2 = new ah0.c("compress");
        boolean zCompress = bm6.compress(format, i16, stream);
        if (!zCompress) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.Loader.DiskFunction", "compress error %s", c4.b(true));
        }
        cVar2.a();
        return zCompress;
    }

    public final OutputStream b(String filePath) {
        o.g(filePath, "filePath");
        if (filePath.length() == 0) {
            return null;
        }
        try {
            r6 r6VarR = new r6(z7.a(filePath)).r();
            if (r6VarR != null) {
                r6VarR.H();
            }
            return w6.L(filePath, false);
        } catch (Exception e16) {
            m2.e("MicroMsg.Loader.DiskFunction", "obtainOutputStream:%s", e16);
            return null;
        }
    }
}
