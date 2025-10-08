package sn5;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes11.dex */
public final class e extends RuntimeException {

    /* renamed from: d, reason: collision with root package name */
    public final List f357631d;

    /* renamed from: e, reason: collision with root package name */
    public final String f357632e;

    /* renamed from: f, reason: collision with root package name */
    public Throwable f357633f;

    public e(Collection collection) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                Throwable th6 = (Throwable) it.next();
                if (th6 instanceof e) {
                    linkedHashSet.addAll(((e) th6).f357631d);
                } else if (th6 != null) {
                    linkedHashSet.add(th6);
                } else {
                    linkedHashSet.add(new NullPointerException());
                }
            }
        } else {
            linkedHashSet.add(new NullPointerException());
        }
        arrayList.addAll(linkedHashSet);
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        this.f357631d = listUnmodifiableList;
        this.f357632e = listUnmodifiableList.size() + " exceptions occurred. ";
    }

    public final void a(StringBuilder sb6, Throwable th6, String str) {
        sb6.append(str);
        sb6.append(th6);
        sb6.append('\n');
        for (StackTraceElement stackTraceElement : th6.getStackTrace()) {
            sb6.append("\t\tat ");
            sb6.append(stackTraceElement);
            sb6.append('\n');
        }
        if (th6.getCause() != null) {
            sb6.append("\tCaused by: ");
            a(sb6, th6.getCause(), "");
        }
    }

    public final void b(b bVar) {
        StringBuilder sb6 = new StringBuilder(128);
        sb6.append(this);
        sb6.append('\n');
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            sb6.append("\tat ");
            sb6.append(stackTraceElement);
            sb6.append('\n');
        }
        int i16 = 1;
        for (Throwable th6 : this.f357631d) {
            sb6.append("  ComposedException ");
            sb6.append(i16);
            sb6.append(" :\n");
            a(sb6, th6, "\t");
            i16++;
        }
        synchronized (bVar.a()) {
            bVar.b(sb6.toString());
        }
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        if (this.f357633f == null) {
            a aVar = new a();
            HashSet hashSet = new HashSet();
            a aVar2 = aVar;
            for (Throwable runtimeException : this.f357631d) {
                if (!hashSet.contains(runtimeException)) {
                    hashSet.add(runtimeException);
                    ArrayList arrayList = new ArrayList();
                    Throwable cause = runtimeException.getCause();
                    if (cause != null && cause != runtimeException) {
                        while (true) {
                            arrayList.add(cause);
                            Throwable cause2 = cause.getCause();
                            if (cause2 == null || cause2 == cause) {
                                break;
                            }
                            cause = cause.getCause();
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Throwable th6 = (Throwable) it.next();
                        if (hashSet.contains(th6)) {
                            runtimeException = new RuntimeException("Duplicate found in causal chain so cropping to prevent loop ...");
                        } else {
                            hashSet.add(th6);
                        }
                    }
                    try {
                        aVar2.initCause(runtimeException);
                    } catch (Throwable unused) {
                    }
                    Throwable cause3 = aVar2.getCause();
                    if (cause3 != null && cause3 != aVar2) {
                        while (true) {
                            Throwable cause4 = cause3.getCause();
                            if (cause4 == null || cause4 == cause3) {
                                break;
                            }
                            cause3 = cause3.getCause();
                        }
                        aVar2 = cause3;
                    }
                }
            }
            this.f357633f = aVar;
        }
        return this.f357633f;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f357632e;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        b(new c(printStream));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        b(new d(printWriter));
    }
}
