package ah1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes14.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f3419d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f3420e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f3421f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ byte[] f3422g;

    public m(v vVar, long j16, String str, byte[] bArr) {
        this.f3419d = vVar;
        this.f3420e = j16;
        this.f3421f = str;
        this.f3422g = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        v vVar = this.f3419d;
        String str = vVar.f3506a;
        Object[] objArr = new Object[3];
        long j16 = this.f3420e;
        objArr[0] = Long.valueOf(j16);
        String str2 = this.f3421f;
        objArr[1] = str2;
        byte[] bArr = this.f3422g;
        objArr[2] = bArr != null ? Integer.valueOf(bArr.length) : null;
        m2.j(str, "fileStreamWriteOnceAsync, before open, taskId = %s, remotePath = %s, buf.size = %s", objArr);
        kh1.g gVar = vVar.f3508c;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("mUDiskChannel");
            throw null;
        }
        OutputStream outputStreamG = gVar.g(str2);
        if (outputStreamG != null) {
            try {
                outputStreamG.write(bArr);
                com.tencent.wechat.aff.affroam.w0 w0Var = vVar.f3513h;
                if (w0Var != null) {
                    w0Var.n(j16, 0);
                }
                ai5.b.a(outputStreamG, null);
                return;
            } catch (Throwable th6) {
                try {
                    m2.n(vVar.f3506a, th6, "", new Object[0]);
                    ai5.b.a(outputStreamG, null);
                } catch (Throwable th7) {
                    try {
                        throw th7;
                    } catch (Throwable th8) {
                        ai5.b.a(outputStreamG, th7);
                        throw th8;
                    }
                }
            }
        }
        com.tencent.wechat.aff.affroam.w0 w0Var2 = vVar.f3513h;
        if (w0Var2 != null) {
            w0Var2.n(j16, -1);
        }
    }
}
