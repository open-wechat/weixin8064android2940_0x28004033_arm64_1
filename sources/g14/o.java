package g14;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import i14.c0;
import i14.d0;
import java.lang.ref.WeakReference;

/* loaded from: classes15.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f235134a;

    /* renamed from: b, reason: collision with root package name */
    public final d0 f235135b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f235136c;

    /* renamed from: d, reason: collision with root package name */
    public Handler f235137d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f235138e = false;

    /* renamed from: f, reason: collision with root package name */
    public pd5.e f235139f = null;

    /* renamed from: g, reason: collision with root package name */
    public pd5.e f235140g = null;

    /* renamed from: h, reason: collision with root package name */
    public int f235141h = -1;

    /* renamed from: i, reason: collision with root package name */
    public n f235142i = null;

    public o(WeakReference weakReference, c0 c0Var, d0 d0Var, Handler handler) {
        this.f235134a = null;
        this.f235135b = null;
        this.f235136c = null;
        this.f235134a = c0Var;
        this.f235135b = d0Var;
        this.f235136c = weakReference;
        this.f235137d = handler;
    }

    public void a() {
        if (this.f235137d == null) {
            m2.e("MicroMsg.SoterMpBaseController", "hy: handler not bind", null);
        } else {
            b();
            this.f235137d.obtainMessage(1, this.f235135b).sendToTarget();
        }
    }

    public void b() {
        Handler handler = this.f235137d;
        if (handler != null) {
            handler.obtainMessage(5).sendToTarget();
        } else {
            m2.e("MicroMsg.SoterMpBaseController", "hy: handler not bind", null);
        }
    }

    public void c() {
        if (this.f235137d == null) {
            m2.e("MicroMsg.SoterMpBaseController", "hy: handler not bind", null);
            return;
        }
        b();
        boolean z16 = this.f235138e;
        d0 d0Var = this.f235135b;
        d0Var.f266248f = z16;
        this.f235137d.obtainMessage(2, d0Var).sendToTarget();
    }

    public abstract void d(Bundle bundle);

    public abstract void e(Bundle bundle);

    public abstract void f(int i16, String[] strArr, int[] iArr);

    public void g(String[] strArr, int i16) {
        Handler handler = this.f235137d;
        if (handler == null) {
            m2.e("MicroMsg.SoterMpBaseController", "hy: handler not bind", null);
            return;
        }
        Message messageObtainMessage = handler.obtainMessage(3);
        Bundle bundle = new Bundle();
        bundle.putStringArray("permissions", strArr);
        bundle.putInt("request_code", i16);
        messageObtainMessage.setData(bundle);
        messageObtainMessage.sendToTarget();
    }
}
