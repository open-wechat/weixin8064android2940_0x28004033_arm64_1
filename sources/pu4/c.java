package pu4;

import android.util.Base64;
import com.tencent.mm.network.f2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.InputStream;
import wq4.cw3;

/* loaded from: classes10.dex */
public final class c extends jj0.g {
    @Override // jj0.g
    public void b(sj0.a url, oj0.h fileNameCreator, jj0.b callback) throws Throwable {
        InputStream inputStream;
        f2 f2VarD;
        int iB;
        String strA;
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(fileNameCreator, "fileNameCreator");
        kotlin.jvm.internal.o.g(callback, "callback");
        cw3 cw3Var = ((a) url.f356742a).f330795d.f397705e;
        InputStream inputStream2 = null;
        inputStream2 = null;
        String str = cw3Var != null ? cw3Var.f396834d : null;
        String str2 = cw3Var != null ? cw3Var.f396835e : null;
        if (x8.K0(str)) {
            callback.a();
            return;
        }
        try {
            try {
                f2VarD = com.tencent.mm.network.n.d(str, new com.tencent.mm.network.m(str));
                iB = f2VarD.b();
                inputStream = f2VarD.getInputStream();
                try {
                    strA = f2VarD.a();
                    m2.j("MicroMsg.LensIconDownloader", "http response: " + iB + ", " + strA, null);
                } catch (Exception e16) {
                    e = e16;
                    inputStream2 = inputStream;
                    m2.n("MicroMsg.LensIconDownloader", e, "", new Object[0]);
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    callback.a();
                } catch (Throwable th6) {
                    th = th6;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                inputStream = inputStream2;
            }
        } catch (Exception e17) {
            e = e17;
        }
        if (iB != 200) {
            f2VarD.disconnect();
            callback.a();
            if (inputStream != null) {
                inputStream.close();
                return;
            }
            return;
        }
        byte[] bArrC = inputStream != null ? ai5.a.c(inputStream) : null;
        f2VarD.disconnect();
        if (bArrC == null) {
            callback.a();
            if (inputStream != null) {
                inputStream.close();
                return;
            }
            return;
        }
        byte[] bArrA = rj.b.a(bArrC, Base64.encodeToString(x8.h(str2), 0));
        callback.b(new rj0.d(bArrA, strA, new rj0.c(bArrA)));
        if (inputStream != null) {
            inputStream.close();
        }
        callback.a();
    }
}
