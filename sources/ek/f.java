package ek;

/* loaded from: classes8.dex */
public class f implements g {
    public f(e eVar) {
    }

    @Override // ek.g
    public void e(String str, String str2, Object... objArr) {
        if (objArr != null) {
            try {
                if (objArr.length > 0) {
                    String.format(str2, objArr);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // ek.g
    public void i(String str, String str2, Object... objArr) {
        if (objArr != null) {
            try {
                if (objArr.length > 0) {
                    String.format(str2, objArr);
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // ek.g
    public void printStackTrace(String str, Throwable th6, String str2, Object... objArr) {
        if (th6 == null || objArr == null) {
            return;
        }
        try {
            if (objArr.length > 0) {
                String.format(str2, objArr);
            }
        } catch (Exception unused) {
        }
    }
}
