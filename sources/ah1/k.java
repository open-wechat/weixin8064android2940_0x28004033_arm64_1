package ah1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.OutputStream;

/* loaded from: classes14.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f3403d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f3404e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3405f;

    public k(v vVar, String str, long j16) {
        this.f3403d = vVar;
        this.f3404e = str;
        this.f3405f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kh1.g gVar;
        long j16 = this.f3405f;
        String str = this.f3404e;
        v vVar = this.f3403d;
        try {
            gVar = vVar.f3508c;
        } catch (Throwable th6) {
            m2.n(vVar.f3506a, th6, "", new Object[0]);
        }
        if (gVar == null) {
            kotlin.jvm.internal.o.o("mUDiskChannel");
            throw null;
        }
        OutputStream outputStreamG = gVar.g(str);
        if (outputStreamG != null) {
            vVar.f3511f.put(str, outputStreamG);
            com.tencent.wechat.aff.affroam.w0 w0Var = vVar.f3513h;
            if (w0Var != null) {
                w0Var.a0(j16, 0, str);
                return;
            }
            return;
        }
        com.tencent.wechat.aff.affroam.w0 w0Var2 = vVar.f3513h;
        if (w0Var2 != null) {
            w0Var2.a0(j16, -1, str);
        }
    }
}
