package t21;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public String f360303a;

    /* renamed from: b, reason: collision with root package name */
    public String f360304b;

    /* renamed from: c, reason: collision with root package name */
    public int f360305c;

    /* renamed from: d, reason: collision with root package name */
    public int f360306d;

    /* renamed from: e, reason: collision with root package name */
    public int f360307e;

    /* renamed from: f, reason: collision with root package name */
    public String f360308f;

    /* renamed from: g, reason: collision with root package name */
    public String f360309g;

    /* renamed from: h, reason: collision with root package name */
    public String f360310h;

    /* renamed from: i, reason: collision with root package name */
    public String f360311i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f360312j = new ArrayList();

    public c() {
        new ArrayList();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f360304b.equals(cVar.f360304b) && this.f360305c == cVar.f360305c && this.f360311i.equals(cVar.f360311i);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        ArrayList arrayList = this.f360312j;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            l lVar = (l) it.next();
            sb6.append("[");
            sb6.append(lVar.toString());
            sb6.append("]\n");
        }
        return "host=" + this.f360304b + "\nport=" + this.f360305c + "\nmajor=" + this.f360306d + "\nminor=" + this.f360307e + "\ndeviceType=" + this.f360308f + "\nfriendlyName=" + this.f360309g + "\nmanufacturer=" + this.f360310h + "\nmodeName=null\nserviceCount=" + arrayList.size() + "\nserviceList=\n" + sb6.toString();
    }
}
