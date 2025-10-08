package xm5;

import java.io.Serializable;
import java.io.Writer;

/* loaded from: classes8.dex */
public class b extends Writer implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final StringBuilder f425445d;

    public b() {
        this.f425445d = new StringBuilder();
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c16) {
        this.f425445d.append(c16);
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    public String toString() {
        return this.f425445d.toString();
    }

    @Override // java.io.Writer
    public void write(String str) {
        if (str != null) {
            this.f425445d.append(str);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Appendable append(char c16) {
        this.f425445d.append(c16);
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i16, int i17) {
        if (cArr != null) {
            this.f425445d.append(cArr, i16, i17);
        }
    }

    public b(int i16) {
        this.f425445d = new StringBuilder(i16);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) {
        this.f425445d.append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Appendable append(CharSequence charSequence) {
        this.f425445d.append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i16, int i17) {
        this.f425445d.append(charSequence, i16, i17);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Appendable append(CharSequence charSequence, int i16, int i17) {
        this.f425445d.append(charSequence, i16, i17);
        return this;
    }
}
