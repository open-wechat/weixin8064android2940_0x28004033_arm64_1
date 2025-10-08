package ar2;

import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import io.flutter.plugin.common.MethodChannel;
import java.io.BufferedInputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import kotlin.jvm.internal.h0;

/* loaded from: classes6.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h0 f8800d;

    /* renamed from: e */
    public final /* synthetic */ h0 f8801e;

    /* renamed from: f */
    public final /* synthetic */ MethodChannel f8802f;

    /* renamed from: g */
    public final /* synthetic */ h0 f8803g;

    /* renamed from: h */
    public final /* synthetic */ e f8804h;

    public b(h0 h0Var, h0 h0Var2, MethodChannel methodChannel, h0 h0Var3, e eVar) {
        this.f8800d = h0Var;
        this.f8801e = h0Var2;
        this.f8802f = methodChannel;
        this.f8803g = h0Var3;
        this.f8804h = eVar;
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0095: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:79:0x0095 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        BufferedInputStream bufferedInputStream;
        OutputStream outputStreamL;
        OutputStream outputStream;
        int contentLength;
        int i16;
        Handler handler = new Handler(Looper.getMainLooper());
        OutputStream outputStream2 = null;
        try {
            try {
                URL url = new URL((String) this.f8800d.f292782d);
                URLConnection uRLConnectionOpenConnection = url.openConnection();
                uRLConnectionOpenConnection.connect();
                contentLength = uRLConnectionOpenConnection.getContentLength();
                bufferedInputStream = new BufferedInputStream(url.openStream(), 8192);
                try {
                    outputStreamL = w6.L((String) this.f8801e.f292782d, false);
                } catch (Exception e16) {
                    e = e16;
                    outputStreamL = null;
                } catch (Throwable th6) {
                    th = th6;
                    if (outputStream2 != null) {
                        outputStream2.close();
                    }
                    if (bufferedInputStream != null) {
                        bufferedInputStream.close();
                    }
                    throw th;
                }
            } catch (Exception e17) {
                e = e17;
                outputStreamL = null;
                bufferedInputStream = null;
            } catch (Throwable th7) {
                th = th7;
                bufferedInputStream = null;
            }
            try {
                byte[] bArr = new byte[1024];
                int i17 = 0;
                do {
                    i16 = bufferedInputStream.read(bArr);
                    if (i16 != -1) {
                        outputStreamL.write(bArr, 0, i16);
                        i17 += i16;
                        Map map = e.f8808e;
                        int i18 = i17 / contentLength;
                    }
                } while (i16 != -1);
                outputStreamL.flush();
                outputStreamL.close();
                bufferedInputStream.close();
                handler.post(new a(this.f8800d, this.f8801e, this.f8802f, this.f8803g, this.f8804h));
                outputStreamL.close();
            } catch (Exception e18) {
                e = e18;
                Map map2 = e.f8808e;
                m2.e("PlatformPagView", e.toString(), null);
                if (outputStreamL != null) {
                    outputStreamL.close();
                }
                if (bufferedInputStream == null) {
                    return;
                }
                bufferedInputStream.close();
            }
            bufferedInputStream.close();
        } catch (Throwable th8) {
            th = th8;
            outputStream2 = outputStream;
        }
    }
}
