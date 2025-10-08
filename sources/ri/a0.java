package ri;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final Pattern f345994a = Pattern.compile("^\"(.*?)\" .*? tid=(\\d+) \\w+$");

    /* renamed from: b, reason: collision with root package name */
    public final Pattern f345995b = Pattern.compile("^  - .*?\\(a (.*?)\\) held by thread (\\d+)$");

    /* renamed from: c, reason: collision with root package name */
    public final StringBuilder f345996c = new StringBuilder();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f345997d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f345998e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f345999f = "";

    /* renamed from: g, reason: collision with root package name */
    public boolean f346000g = false;

    /* renamed from: h, reason: collision with root package name */
    public z f346001h = new z();

    public a0(v vVar) {
    }

    public final z a(z zVar) {
        z zVarA;
        LinkedList linkedList = this.f345998e;
        linkedList.addLast(zVar);
        zVar.f346102e = 1;
        z zVar2 = (z) this.f345997d.get(Integer.valueOf(zVar.f346101d));
        if (zVar2 != null) {
            int i16 = zVar2.f346102e;
            if (i16 == 1) {
                return zVar2;
            }
            if (i16 == 0 && (zVarA = a(zVar2)) != null) {
                return zVarA;
            }
        }
        zVar.f346102e = 2;
        linkedList.removeLast();
        return null;
    }

    public Map.Entry b() {
        LinkedList linkedList = this.f345998e;
        if (linkedList.size() == 0) {
            return new y(null, null);
        }
        int[] iArr = new int[linkedList.size()];
        String[] strArr = new String[linkedList.size()];
        Iterator it = linkedList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            z zVar = (z) it.next();
            iArr[i16] = zVar.f346098a;
            strArr[i16] = zVar.f346100c;
            i16++;
        }
        return new y(iArr, strArr);
    }

    public boolean c() {
        z zVarA;
        d("");
        LinkedList linkedList = this.f345998e;
        linkedList.clear();
        Iterator it = this.f345997d.entrySet().iterator();
        while (it.hasNext()) {
            z zVar = (z) ((Map.Entry) it.next()).getValue();
            if (zVar.f346102e == 0 && (zVarA = a(zVar)) != null) {
                while (linkedList.size() > 0 && linkedList.getFirst() != zVarA) {
                    linkedList.removeFirst();
                }
                return true;
            }
        }
        return false;
    }

    public void d(String str) {
        boolean zIsEmpty = str.isEmpty();
        StringBuilder sb6 = this.f345996c;
        if (zIsEmpty) {
            this.f346000g = false;
            if (sb6.length() <= 0 || this.f346001h.f346101d < 0) {
                return;
            }
            String string = sb6.toString();
            z zVar = this.f346001h;
            int i16 = zVar.f346098a;
            if (i16 == 1) {
                this.f345999f = string;
            }
            zVar.f346099b = string;
            this.f345997d.put(Integer.valueOf(i16), this.f346001h);
            this.f346001h = new z();
            return;
        }
        if (this.f346000g) {
            Matcher matcher = this.f345995b.matcher(str);
            if (matcher.find()) {
                try {
                    this.f346001h.f346100c = matcher.group(1);
                    z zVar2 = this.f346001h;
                    String strGroup = matcher.group(2);
                    Objects.requireNonNull(strGroup);
                    zVar2.f346101d = Integer.parseInt(strGroup);
                } catch (Exception e16) {
                    vi.j.b("SignalAnrTracer", e16.toString(), new Object[0]);
                }
            }
            sb6.append(str);
            sb6.append('\n');
            return;
        }
        Matcher matcher2 = this.f345994a.matcher(str);
        if (matcher2.find()) {
            this.f346000g = true;
            sb6.setLength(0);
            sb6.append(str);
            sb6.append('\n');
            try {
                z zVar3 = this.f346001h;
                String strGroup2 = matcher2.group(2);
                Objects.requireNonNull(strGroup2);
                zVar3.f346098a = Integer.parseInt(strGroup2);
            } catch (Exception e17) {
                vi.j.b("SignalAnrTracer", e17.toString(), new Object[0]);
            }
        }
    }
}
