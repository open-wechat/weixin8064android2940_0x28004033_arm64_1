package tn;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import ph5.z;

/* loaded from: classes8.dex */
public final class n {

    /* renamed from: a */
    public static final n f365950a = new n();

    /* renamed from: b */
    public static final oh5.g f365951b;

    /* renamed from: c */
    public static final oh5.g f365952c;

    /* renamed from: d */
    public static Throwable f365953d;

    /* renamed from: e */
    public static di5.l f365954e;

    /* renamed from: f */
    public static Dialog f365955f;

    /* renamed from: g */
    public static final oh5.g f365956g;

    /* renamed from: h */
    public static final oh5.g f365957h;

    static {
        oh5.i iVar = oh5.i.f319903d;
        f365951b = oh5.h.b(iVar, g.f365940d);
        f365952c = oh5.h.b(iVar, h.f365941d);
        f365956g = oh5.h.a(b.f365933d);
        f365957h = oh5.h.a(m.f365949d);
    }

    public final void a(Context context, Class caller) {
        StackTraceElement stackTraceElement;
        StackTraceElement[] stackTrace;
        StackTraceElement[] stackTrace2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(caller, "caller");
        m2.s("MicroMsg.CameraCompat", "checkShowFailAlert: " + caller + ", mLastErr=" + f365953d + ", mErrAlertShow=" + f365954e + ", mErrAlertHold=" + f365955f + ", caller=" + caller.getName(), null);
        Throwable th6 = f365953d;
        boolean z16 = false;
        if (th6 == null || (stackTrace2 = th6.getStackTrace()) == null) {
            stackTraceElement = null;
        } else {
            int length = stackTrace2.length;
            for (int i16 = 0; i16 < length; i16++) {
                stackTraceElement = stackTrace2[i16];
                if (kotlin.jvm.internal.o.b(stackTraceElement.getClassName(), caller.getName())) {
                    break;
                }
            }
            stackTraceElement = null;
        }
        if (stackTraceElement != null) {
            r4 r4VarG = r4.G();
            if (!r4VarG.contains("last-open-camera-err-alert")) {
                r4VarG.putLong("last-open-camera-err-alert", System.currentTimeMillis());
            }
            if (!c()) {
                m2.s("MicroMsg.CameraCompat", "notShow: disabled", null);
                return;
            }
            m2.s("MicroMsg.CameraCompat", "postShow", null);
            Dialog dialog = f365955f;
            if (dialog != null && dialog.isShowing()) {
                z16 = true;
            }
            if (!z16) {
                d().removeCallbacksAndMessages(null);
                d().postDelayed(new c(context, null), 1000L);
            }
        } else {
            StringBuilder sb6 = new StringBuilder("notShow: mLastErr=\n");
            Throwable th7 = f365953d;
            sb6.append((th7 == null || (stackTrace = th7.getStackTrace()) == null) ? null : z.Y(stackTrace, "\n", null, null, 0, null, d.f365936d, 30, null));
            m2.s("MicroMsg.CameraCompat", sb6.toString(), null);
        }
        f365953d = null;
    }

    public final void b() {
        m2.j("MicroMsg.CameraCompat", "dismiss: mErrAlertHold=" + f365955f, null);
        d().removeCallbacksAndMessages(null);
        Dialog dialog = f365955f;
        if (dialog != null) {
            dialog.dismiss();
        }
        ((Handler) f365952c.getValue()).removeCallbacksAndMessages(null);
        f365953d = null;
    }

    public final boolean c() {
        return ((Boolean) ((oh5.n) f365956g).getValue()).booleanValue();
    }

    public final Handler d() {
        return (Handler) f365951b.getValue();
    }

    public final void e(Throwable err) {
        kotlin.jvm.internal.o.g(err, "err");
        m2.s("MicroMsg.CameraCompat", "markOpenCameraFail", null);
        f365953d = err;
    }

    public final void f(Context context) {
        b();
        r4 r4VarG = r4.G();
        long j16 = r4VarG.getLong("last-open-camera-err-alert", 0L);
        if (j16 > 0) {
            d().postDelayed(new i(System.currentTimeMillis() - j16), 1000L);
        }
        r4VarG.remove("last-open-camera-err-alert");
    }

    public final void g(int i16, boolean z16, di5.a cancelToken, di5.p retryBlock) {
        kotlin.jvm.internal.o.g(cancelToken, "cancelToken");
        kotlin.jvm.internal.o.g(retryBlock, "retryBlock");
        h(new a(i16, new j(z16, cancelToken)), retryBlock);
    }

    public final void h(a aVar, di5.p pVar) {
        oh5.g gVar = f365952c;
        ((Handler) gVar.getValue()).removeCallbacksAndMessages(null);
        if (((Boolean) ((oh5.n) f365957h).getValue()).booleanValue()) {
            aVar.f365929c++;
            int i16 = aVar.f365930d;
            int iB = i16 <= 0 ? aVar.f365927a : fi5.d.b(i16 * aVar.f365932f);
            aVar.f365930d = iB;
            int i17 = aVar.f365931e + iB;
            aVar.f365931e = i17;
            if (!(i17 <= 30)) {
                m2.s("MicroMsg.CameraCompat", "postRetryOpenCamera NO: count=" + aVar.f365929c, null);
                return;
            }
            m2.s("MicroMsg.CameraCompat", "postRetryOpenCamera YES: count=" + aVar.f365929c + ", curr=" + aVar.f365930d + ", sum=" + aVar.f365931e, null);
            ((Handler) gVar.getValue()).postDelayed(new l(aVar, pVar), ((long) aVar.f365930d) * 1000);
        }
    }
}
