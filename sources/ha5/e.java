package ha5;

/* loaded from: classes6.dex */
public class e implements f {
    public e(d dVar) {
    }

    @Override // ha5.f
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

    @Override // ha5.f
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

    @Override // ha5.f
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
