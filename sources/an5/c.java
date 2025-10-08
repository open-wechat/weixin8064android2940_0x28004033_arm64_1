package an5;

import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.StringTokenizer;
import ym5.m;

/* loaded from: classes8.dex */
public class c implements Serializable {

    /* renamed from: d */
    public final Throwable f4735d;

    /* JADX WARN: Multi-variable type inference failed */
    public c(b bVar) {
        this.f4735d = null;
        if (!(bVar instanceof Throwable)) {
            throw new IllegalArgumentException("The Nestable implementation passed to the NestableDelegate(Nestable) constructor must extend java.lang.Throwable");
        }
        this.f4735d = (Throwable) bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(PrintWriter printWriter) {
        Throwable thB;
        Throwable th6 = this.f4735d;
        if (a.f4733c != null) {
            if (th6 instanceof b) {
                ((d) ((b) th6)).a(printWriter);
                return;
            } else {
                th6.printStackTrace(printWriter);
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        Throwable th7 = th6;
        while (th7 != null) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter2 = new PrintWriter((Writer) stringWriter, true);
            if (th7 instanceof b) {
                ((d) ((b) th7)).a(printWriter2);
            } else {
                th7.printStackTrace(printWriter2);
            }
            String string = stringWriter.getBuffer().toString();
            Object obj = a.f4731a;
            StringTokenizer stringTokenizer = new StringTokenizer(string, m.f437890b);
            ArrayList arrayList2 = new ArrayList();
            while (stringTokenizer.hasMoreTokens()) {
                arrayList2.add(stringTokenizer.nextToken());
            }
            arrayList.add((String[]) arrayList2.toArray(new String[arrayList2.size()]));
            synchronized (a.f4731a) {
                thB = a.b(th7, a.f4732b);
            }
            th7 = thB;
        }
        int size = arrayList.size() - 1;
        while (size > 0) {
            String[] strArr = (String[]) arrayList.get(size);
            int i16 = size - 1;
            String[] strArr2 = (String[]) arrayList.get(i16);
            ArrayList arrayList3 = new ArrayList(Arrays.asList(strArr));
            ArrayList arrayList4 = new ArrayList(Arrays.asList(strArr2));
            Object obj2 = a.f4731a;
            int size2 = arrayList3.size() - 1;
            int size3 = arrayList4.size();
            while (true) {
                size3--;
                if (size2 < 0 || size3 < 0) {
                    break;
                }
                if (((String) arrayList3.get(size2)).equals((String) arrayList4.get(size3))) {
                    arrayList3.remove(size2);
                }
                size2--;
            }
            int length = strArr.length - arrayList3.size();
            if (length > 0) {
                StringBuffer stringBuffer = new StringBuffer("\t... ");
                stringBuffer.append(length);
                stringBuffer.append(" more");
                arrayList3.add(stringBuffer.toString());
                arrayList.set(size, arrayList3.toArray(new String[arrayList3.size()]));
            }
            size = i16;
        }
        synchronized (printWriter) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                for (String str : (String[]) it.next()) {
                    printWriter.println(str);
                }
                if (it.hasNext()) {
                    printWriter.print("Caused by: ");
                }
            }
        }
    }
}
