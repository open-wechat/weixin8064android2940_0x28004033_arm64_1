package ah1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f3367d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f3368e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3369f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f3370g;

    public h(v vVar, String str, long j16, long j17) {
        this.f3367d = vVar;
        this.f3368e = str;
        this.f3369f = j16;
        this.f3370g = j17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        v vVar = this.f3367d;
        ConcurrentHashMap concurrentHashMap = vVar.f3512g;
        String str = this.f3368e;
        InputStream inputStream = (InputStream) concurrentHashMap.get(str);
        long j16 = this.f3369f;
        if (inputStream != null) {
            long j17 = this.f3370g;
            int i17 = (int) j17;
            byte[] bArr = new byte[i17];
            try {
                if (inputStream.read(bArr) != i17) {
                    InputStream inputStream2 = (InputStream) vVar.f3512g.remove(str);
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    i16 = 1;
                } else {
                    i16 = 0;
                }
                com.tencent.wechat.aff.affroam.w0 w0Var = vVar.f3513h;
                if (w0Var != null) {
                    w0Var.H(j16, i16, bArr);
                    return;
                }
                return;
            } catch (Throwable th6) {
                m2.n(vVar.f3506a, th6, "fail to read, taskId=" + j16 + ", readSize=" + j17 + ", e=" + th6, new Object[0]);
            }
        }
        com.tencent.wechat.aff.affroam.w0 w0Var2 = vVar.f3513h;
        if (w0Var2 != null) {
            w0Var2.H(j16, -1, new byte[0]);
        }
    }
}
