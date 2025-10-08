package vi;

import android.util.Log;

/* loaded from: classes6.dex */
public class h implements i {
    @Override // vi.i
    public void d(String str, String str2, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return;
        }
        String.format(str2, objArr);
    }

    @Override // vi.i
    public void e(String str, String str2, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return;
        }
        String.format(str2, objArr);
    }

    @Override // vi.i
    public void i(String str, String str2, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return;
        }
        String.format(str2, objArr);
    }

    @Override // vi.i
    public void printErrStackTrace(String str, Throwable th6, String str2, Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            String.format(str2, objArr);
        }
        Log.getStackTraceString(th6);
    }

    @Override // vi.i
    public void v(String str, String str2, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return;
        }
        String.format(str2, objArr);
    }

    @Override // vi.i
    public void w(String str, String str2, Object... objArr) {
        if (objArr == null || objArr.length == 0) {
            return;
        }
        String.format(str2, objArr);
    }
}
