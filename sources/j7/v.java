package j7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    public final g f277994a;

    /* renamed from: b, reason: collision with root package name */
    public final String f277995b;

    /* renamed from: c, reason: collision with root package name */
    public List f277996c = null;

    /* renamed from: d, reason: collision with root package name */
    public List f277997d = null;

    public v(g gVar, String str) {
        this.f277994a = null;
        this.f277995b = null;
        this.f277994a = gVar == null ? g.DESCENDANT : gVar;
        this.f277995b = str;
    }

    public void a(String str, d dVar, String str2) {
        if (this.f277996c == null) {
            this.f277996c = new ArrayList();
        }
        this.f277996c.add(new c(str, dVar, str2));
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        g gVar = g.CHILD;
        g gVar2 = this.f277994a;
        if (gVar2 == gVar) {
            sb6.append("> ");
        } else if (gVar2 == g.FOLLOWS) {
            sb6.append("+ ");
        }
        String str = this.f277995b;
        if (str == null) {
            str = "*";
        }
        sb6.append(str);
        List list = this.f277996c;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                c cVar = (c) it.next();
                sb6.append('[');
                sb6.append(cVar.f277745a);
                int iOrdinal = cVar.f277746b.ordinal();
                String str2 = cVar.f277747c;
                if (iOrdinal == 1) {
                    sb6.append('=');
                    sb6.append(str2);
                } else if (iOrdinal == 2) {
                    sb6.append("~=");
                    sb6.append(str2);
                } else if (iOrdinal == 3) {
                    sb6.append("|=");
                    sb6.append(str2);
                }
                sb6.append(']');
            }
        }
        List list2 = this.f277997d;
        if (list2 != null) {
            Iterator it5 = ((ArrayList) list2).iterator();
            while (it5.hasNext()) {
                i iVar = (i) it5.next();
                sb6.append(':');
                sb6.append(iVar);
            }
        }
        return sb6.toString();
    }
}
