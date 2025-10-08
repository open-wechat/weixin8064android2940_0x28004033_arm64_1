package mt4;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;

/* loaded from: classes6.dex */
public abstract class a {
    public static Activity a(Context context) {
        Context baseContext;
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper) || (baseContext = ((ContextWrapper) context).getBaseContext()) == context) {
            return null;
        }
        return a(baseContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0062 A[Catch: all -> 0x0067, TRY_LEAVE, TryCatch #0 {all -> 0x0067, blocks: (B:11:0x0021, B:13:0x0033, B:15:0x0037, B:17:0x003f, B:20:0x0046, B:22:0x004a, B:25:0x0053, B:27:0x0057, B:31:0x0062), top: B:37:0x0021 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(android.content.Context r8) {
        /*
            if (r8 != 0) goto L3
            return
        L3:
            java.lang.String r0 = "input_method"
            java.lang.Object r0 = r8.getSystemService(r0)
            android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
            if (r0 != 0) goto Le
            return
        Le:
            java.lang.String r1 = "mNextServedView"
            java.lang.String r2 = "mLastSrvView"
            java.lang.String r3 = "mCurRootView"
            java.lang.String r4 = "mServedView"
            java.lang.String[] r1 = new java.lang.String[]{r3, r4, r1, r2}
            r2 = 0
            r3 = r2
        L1c:
            r4 = 4
            if (r3 >= r4) goto L7a
            r4 = r1[r3]
            java.lang.Class r5 = r0.getClass()     // Catch: java.lang.Throwable -> L67
            java.lang.reflect.Field r4 = r5.getDeclaredField(r4)     // Catch: java.lang.Throwable -> L67
            r5 = 1
            r4.setAccessible(r5)     // Catch: java.lang.Throwable -> L67
            java.lang.Object r6 = r4.get(r0)     // Catch: java.lang.Throwable -> L67
            if (r6 == 0) goto L77
            boolean r7 = r6 instanceof android.view.View     // Catch: java.lang.Throwable -> L67
            if (r7 == 0) goto L77
            android.view.View r6 = (android.view.View) r6     // Catch: java.lang.Throwable -> L67
            android.content.Context r7 = r6.getContext()     // Catch: java.lang.Throwable -> L67
            if (r7 == r8) goto L62
            android.content.Context r6 = r6.getContext()     // Catch: java.lang.Throwable -> L67
            if (r8 != r6) goto L46
            goto L60
        L46:
            boolean r7 = r6 instanceof android.content.ContextWrapper     // Catch: java.lang.Throwable -> L67
            if (r7 == 0) goto L5f
            android.content.ContextWrapper r6 = (android.content.ContextWrapper) r6     // Catch: java.lang.Throwable -> L67
            android.content.Context r6 = r6.getBaseContext()     // Catch: java.lang.Throwable -> L67
        L50:
            if (r8 != r6) goto L53
            goto L60
        L53:
            boolean r7 = r6 instanceof android.content.ContextWrapper     // Catch: java.lang.Throwable -> L67
            if (r7 == 0) goto L5f
            android.content.ContextWrapper r6 = (android.content.ContextWrapper) r6     // Catch: java.lang.Throwable -> L67
            android.content.Context r6 = r6.getBaseContext()     // Catch: java.lang.Throwable -> L67
            if (r6 != 0) goto L50
        L5f:
            r5 = r2
        L60:
            if (r5 == 0) goto L77
        L62:
            r5 = 0
            r4.set(r0, r5)     // Catch: java.lang.Throwable -> L67
            goto L77
        L67:
            r4 = move-exception
            java.lang.String r4 = r4.getMessage()
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r5 = "Luggage.AndroidContextUtil"
            java.lang.String r6 = "fixInputMethodManagerLeak %s"
            com.tencent.mm.sdk.platformtools.m2.s(r5, r6, r4)
        L77:
            int r3 = r3 + 1
            goto L1c
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: mt4.a.b(android.content.Context):void");
    }
}
