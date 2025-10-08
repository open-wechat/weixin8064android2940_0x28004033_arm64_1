package an5;

import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;

/* loaded from: classes8.dex */
public class d extends RuntimeException implements b {

    /* renamed from: d, reason: collision with root package name */
    public final c f4736d;

    /* renamed from: e, reason: collision with root package name */
    public final Throwable f4737e;

    public d(Throwable th6) {
        this.f4736d = new c(this);
        this.f4737e = null;
        this.f4737e = th6;
    }

    public final void a(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f4737e;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        if (super.getMessage() != null) {
            return super.getMessage();
        }
        Throwable th6 = this.f4737e;
        if (th6 != null) {
            return th6.toString();
        }
        return null;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        c cVar = this.f4736d;
        cVar.getClass();
        synchronized (printStream) {
            PrintWriter printWriter = new PrintWriter((OutputStream) printStream, false);
            cVar.a(printWriter);
            printWriter.flush();
        }
    }

    public d(String str, Throwable th6) {
        super(str);
        this.f4736d = new c(this);
        this.f4737e = null;
        this.f4737e = th6;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        this.f4736d.a(printWriter);
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        PrintStream printStream = System.err;
        c cVar = this.f4736d;
        cVar.getClass();
        synchronized (printStream) {
            PrintWriter printWriter = new PrintWriter((OutputStream) printStream, false);
            cVar.a(printWriter);
            printWriter.flush();
        }
    }
}
