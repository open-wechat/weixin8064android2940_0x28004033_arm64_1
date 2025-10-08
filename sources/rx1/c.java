package rx1;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public final class c implements f {

    /* renamed from: a */
    public final e f350591a;

    /* renamed from: b */
    public final long f350592b;

    /* renamed from: d */
    public WeakReference f350594d = null;

    /* renamed from: c */
    public long f350593c = 0;

    /* renamed from: e */
    public final Handler f350595e = new b(this, Looper.getMainLooper());

    public c(e eVar, long j16) {
        this.f350591a = eVar;
        this.f350592b = j16;
    }

    @Override // rx1.f
    public void a(View view, int i16) {
        WeakReference weakReference = this.f350594d;
        if (weakReference != null) {
            if ((weakReference != null ? (View) weakReference.get() : null) != null) {
                return;
            }
        }
        this.f350594d = new WeakReference(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0020  */
    @Override // rx1.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(android.view.View r7, int r8, int r9) {
        /*
            r6 = this;
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r6.f350593c
            long r2 = r0 - r2
            long r4 = r6.f350592b
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L38
            r6.f350593c = r0
            java.lang.ref.WeakReference r0 = r6.f350594d
            if (r0 == 0) goto L20
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            goto L1e
        L1d:
            r0 = 0
        L1e:
            if (r0 != 0) goto L27
        L20:
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r7)
            r6.f350594d = r0
        L27:
            android.os.Message r7 = android.os.Message.obtain()
            r0 = 100
            r7.what = r0
            r7.arg1 = r8
            r7.arg2 = r9
            android.os.Handler r8 = r6.f350595e
            r8.sendMessage(r7)
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rx1.c.b(android.view.View, int, int):void");
    }
}
