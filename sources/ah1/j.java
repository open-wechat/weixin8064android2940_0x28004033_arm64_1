package ah1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.OutputStream;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f3395d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f3396e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3397f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ byte[] f3398g;

    public j(v vVar, String str, long j16, byte[] bArr) {
        this.f3395d = vVar;
        this.f3396e = str;
        this.f3397f = j16;
        this.f3398g = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v vVar = this.f3395d;
        ConcurrentHashMap concurrentHashMap = vVar.f3511f;
        String str = this.f3396e;
        OutputStream outputStream = (OutputStream) concurrentHashMap.get(str);
        long j16 = this.f3397f;
        if (outputStream != null) {
            byte[] bArr = this.f3398g;
            try {
                m2.j(vVar.f3506a, "Enter fileStreamWriteAsync, before write, taskId: " + j16 + ", context: " + str, null);
                outputStream.write(bArr);
                com.tencent.wechat.aff.affroam.w0 w0Var = vVar.f3513h;
                if (w0Var != null) {
                    w0Var.w(j16, 0);
                    return;
                }
                return;
            } catch (Throwable th6) {
                m2.n(vVar.f3506a, th6, "fail to write buf. context = " + str + ", taskId: " + j16 + ", buf.size=" + bArr.length + ", e=" + th6, new Object[0]);
            }
        }
        com.tencent.wechat.aff.affroam.w0 w0Var2 = vVar.f3513h;
        if (w0Var2 != null) {
            w0Var2.w(j16, -1);
        }
    }
}
