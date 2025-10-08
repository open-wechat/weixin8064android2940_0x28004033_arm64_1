package ah1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f3411d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f3412e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3413f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ byte[] f3414g;

    public l(v vVar, String str, long j16, byte[] bArr) {
        this.f3411d = vVar;
        this.f3412e = str;
        this.f3413f = j16;
        this.f3414g = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        v vVar = this.f3411d;
        ConcurrentHashMap concurrentHashMap = vVar.f3511f;
        String str = this.f3412e;
        OutputStream outputStream = (OutputStream) concurrentHashMap.remove(str);
        long j16 = this.f3413f;
        if (outputStream != null) {
            byte[] bArr = this.f3414g;
            try {
                m2.j(vVar.f3506a, "fileStreamWriteEndAsync before write, taskId=" + j16 + " context=" + str, null);
                if (!(bArr.length == 0)) {
                    outputStream.write(bArr);
                }
                com.tencent.wechat.aff.affroam.w0 w0Var = vVar.f3513h;
                if (w0Var != null) {
                    w0Var.I(j16, 0);
                }
                ai5.b.a(outputStream, null);
                return;
            } catch (Throwable th6) {
                try {
                    m2.n(vVar.f3506a, th6, "fail to write buf. context = " + str + ", taskId=" + j16 + ", buf.size=" + bArr.length + ", tr=" + th6, new Object[0]);
                    ai5.b.a(outputStream, null);
                } catch (Throwable th7) {
                    try {
                        throw th7;
                    } catch (Throwable th8) {
                        ai5.b.a(outputStream, th7);
                        throw th8;
                    }
                }
            }
        }
        com.tencent.wechat.aff.affroam.w0 w0Var2 = vVar.f3513h;
        if (w0Var2 != null) {
            w0Var2.I(j16, -1);
        }
    }
}
