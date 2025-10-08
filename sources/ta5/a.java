package ta5;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public class a implements Iterable {

    /* renamed from: d */
    public final ArrayList f362871d;

    public a() {
        this.f362871d = new ArrayList();
    }

    public final void d(Collection collection, boolean z16) {
        ArrayList arrayList = this.f362871d;
        arrayList.ensureCapacity(arrayList.size() + collection.size());
        if (z16) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                g(e.j(it.next()));
            }
        } else {
            Iterator it5 = collection.iterator();
            while (it5.hasNext()) {
                g(it5.next());
            }
        }
    }

    public Object e(int i16) {
        if (i16 >= 0) {
            ArrayList arrayList = this.f362871d;
            if (i16 < arrayList.size()) {
                return arrayList.get(i16);
            }
        }
        return null;
    }

    public a g(Object obj) {
        e.i(obj);
        this.f362871d.add(obj);
        return this;
    }

    public Writer h(Writer writer, int i16, int i17) throws IOException {
        ArrayList arrayList = this.f362871d;
        try {
            int size = arrayList.size();
            writer.write(91);
            if (size == 1) {
                try {
                    e.l(writer, arrayList.get(0), i16, i17);
                } catch (Exception e16) {
                    throw new b("Unable to write JSONArray value at index: 0", e16);
                }
            } else if (size != 0) {
                int i18 = i17 + i16;
                int i19 = 0;
                boolean z16 = false;
                while (i19 < size) {
                    if (z16) {
                        writer.write(44);
                    }
                    if (i16 > 0) {
                        writer.write(10);
                    }
                    Pattern pattern = e.f362872b;
                    for (int i26 = 0; i26 < i18; i26++) {
                        writer.write(32);
                    }
                    try {
                        e.l(writer, arrayList.get(i19), i16, i18);
                        i19++;
                        z16 = true;
                    } catch (Exception e17) {
                        throw new b("Unable to write JSONArray value at index: " + i19, e17);
                    }
                }
                if (i16 > 0) {
                    writer.write(10);
                }
                Pattern pattern2 = e.f362872b;
                for (int i27 = 0; i27 < i17; i27++) {
                    writer.write(32);
                }
            }
            writer.write(93);
            return writer;
        } catch (IOException e18) {
            throw new b(e18);
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f362871d.iterator();
    }

    public String toString() {
        String string;
        try {
            StringWriter stringWriter = new StringWriter();
            synchronized (stringWriter.getBuffer()) {
                h(stringWriter, 0, 0);
                string = stringWriter.toString();
            }
            return string;
        } catch (Exception unused) {
            return null;
        }
    }

    public a(Collection collection) {
        if (collection == null) {
            this.f362871d = new ArrayList();
        } else {
            this.f362871d = new ArrayList(collection.size());
            d(collection, true);
        }
    }

    public a(Object obj) {
        this();
        if (obj.getClass().isArray()) {
            boolean zIsArray = obj.getClass().isArray();
            ArrayList arrayList = this.f362871d;
            if (zIsArray) {
                int length = Array.getLength(obj);
                arrayList.ensureCapacity(arrayList.size() + length);
                for (int i16 = 0; i16 < length; i16++) {
                    g(e.j(Array.get(obj, i16)));
                }
                return;
            }
            if (obj instanceof a) {
                arrayList.addAll(((a) obj).f362871d);
                return;
            }
            if (obj instanceof Collection) {
                d((Collection) obj, true);
                return;
            } else {
                if (obj instanceof Iterable) {
                    Iterator it = ((Iterable) obj).iterator();
                    while (it.hasNext()) {
                        g(e.j(it.next()));
                    }
                    return;
                }
                throw new b("JSONArray initial value should be a string or collection or array.");
            }
        }
        throw new b("JSONArray initial value should be a string or collection or array.");
    }
}
