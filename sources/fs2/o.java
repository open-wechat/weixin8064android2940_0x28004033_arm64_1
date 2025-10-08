package fs2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public final List f233093a = new ArrayList();

    public String a() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f233093a).iterator();
        while (it.hasNext()) {
            n nVar = (n) it.next();
            if (!arrayList.contains(nVar.f233091b)) {
                arrayList.add(nVar.f233091b);
            }
        }
        StringBuilder sb6 = new StringBuilder();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            String str = (String) arrayList.get(i16);
            sb6.append("\"");
            sb6.append(str);
            char cCharAt = str.charAt(str.length() - 1);
            if (es2.s.b(cCharAt) || es2.s.f223700i.a(cCharAt)) {
                sb6.append("\"*");
            } else {
                sb6.append("\"");
            }
            if (i16 != arrayList.size() - 1) {
                sb6.append(" OR ");
            }
        }
        return sb6.toString();
    }
}
