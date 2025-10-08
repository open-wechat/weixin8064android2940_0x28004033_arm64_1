package lp;

import java.io.Writer;

/* loaded from: classes9.dex */
public class v extends Writer {

    /* renamed from: d, reason: collision with root package name */
    public final StringBuilder f299009d = new StringBuilder();

    public final void a() {
        StringBuilder sb6 = this.f299009d;
        if (sb6.length() > 0) {
            String string = sb6.toString();
            Object[] objArr = new Object[0];
            if (kp.h.f293372a != null) {
                String str = String.format(string, objArr);
                if (str == null) {
                    str = "";
                }
                kp.h.f293372a.v("GLSurfaceView", str);
            }
            sb6.delete(0, sb6.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i16, int i17) {
        for (int i18 = 0; i18 < i17; i18++) {
            char c16 = cArr[i16 + i18];
            if (c16 == '\n') {
                a();
            } else {
                this.f299009d.append(c16);
            }
        }
    }
}
