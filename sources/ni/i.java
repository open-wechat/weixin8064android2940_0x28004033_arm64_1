package ni;

import android.util.Printer;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class i implements Printer {

    /* renamed from: d */
    public final Printer f311523d;

    /* renamed from: e */
    public boolean f311524e = false;

    /* renamed from: f */
    public boolean f311525f = false;

    /* renamed from: g */
    public final /* synthetic */ k f311526g;

    public i(k kVar, Printer printer) {
        this.f311526g = kVar;
        this.f311523d = printer;
    }

    @Override // android.util.Printer
    public void println(String str) {
        Printer printer = this.f311523d;
        if (printer != null) {
            printer.println(str);
            if (this.f311523d == this) {
                throw new RuntimeException("Matrix.LooperMonitor origin == this");
            }
        }
        if (!this.f311524e) {
            boolean z16 = str.charAt(0) == '>' || str.charAt(0) == '<';
            this.f311525f = z16;
            this.f311524e = true;
            if (!z16) {
                vi.j.b("Matrix.LooperMonitor", "[println] Printer is inValid! x:%s", str);
            }
        }
        if (this.f311525f) {
            k kVar = this.f311526g;
            if (!(str.charAt(0) == '>')) {
                synchronized (kVar.f311536h) {
                    Iterator it = kVar.f311536h.iterator();
                    if (it.hasNext()) {
                        ((l) ((h) it.next())).getClass();
                        throw null;
                    }
                }
                synchronized (kVar.f311537i) {
                    for (g gVar : ((HashMap) kVar.f311537i).values()) {
                        if (gVar.f311522c.isValid() && gVar.f311520a) {
                            gVar.f311520a = false;
                            gVar.f311522c.b(str, gVar.f311521b, System.nanoTime());
                        }
                    }
                }
                return;
            }
            synchronized (kVar.f311536h) {
                Iterator it5 = kVar.f311536h.iterator();
                if (it5.hasNext()) {
                    ((l) ((h) it5.next())).getClass();
                    throw null;
                }
            }
            synchronized (kVar.f311537i) {
                for (g gVar2 : ((HashMap) kVar.f311537i).values()) {
                    if (gVar2.f311522c.isValid() && !gVar2.f311520a) {
                        gVar2.f311520a = true;
                        gVar2.f311521b = System.nanoTime();
                        gVar2.f311522c.c(str);
                    }
                }
            }
        }
    }
}
