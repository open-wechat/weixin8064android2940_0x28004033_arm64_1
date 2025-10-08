package pl5;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public final class j0 {

    /* renamed from: a */
    public String f328493a;

    /* renamed from: d */
    public String f328496d;

    /* renamed from: f */
    public final List f328498f;

    /* renamed from: g */
    public List f328499g;

    /* renamed from: h */
    public String f328500h;

    /* renamed from: b */
    public String f328494b = "";

    /* renamed from: c */
    public String f328495c = "";

    /* renamed from: e */
    public int f328497e = -1;

    public j0() {
        ArrayList arrayList = new ArrayList();
        this.f328498f = arrayList;
        arrayList.add("");
    }

    public k0 a() {
        if (this.f328493a == null) {
            throw new IllegalStateException("scheme == null");
        }
        if (this.f328496d != null) {
            return new k0(this);
        }
        throw new IllegalStateException("host == null");
    }

    /* JADX WARN: Removed duplicated region for block: B:265:0x0062  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public pl5.j0 b(pl5.k0 r34, java.lang.String r35) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1016
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pl5.j0.b(pl5.k0, java.lang.String):pl5.j0");
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        String str = this.f328493a;
        if (str != null) {
            sb6.append(str);
            sb6.append("://");
        } else {
            sb6.append("//");
        }
        if (!this.f328494b.isEmpty() || !this.f328495c.isEmpty()) {
            sb6.append(this.f328494b);
            if (!this.f328495c.isEmpty()) {
                sb6.append(':');
                sb6.append(this.f328495c);
            }
            sb6.append('@');
        }
        String str2 = this.f328496d;
        if (str2 != null) {
            if (str2.indexOf(58) != -1) {
                sb6.append('[');
                sb6.append(this.f328496d);
                sb6.append(']');
            } else {
                sb6.append(this.f328496d);
            }
        }
        int iC = this.f328497e;
        if (iC != -1 || this.f328493a != null) {
            if (iC == -1) {
                iC = k0.c(this.f328493a);
            }
            String str3 = this.f328493a;
            if (str3 == null || iC != k0.c(str3)) {
                sb6.append(':');
                sb6.append(iC);
            }
        }
        ArrayList arrayList = (ArrayList) this.f328498f;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            sb6.append('/');
            sb6.append((String) arrayList.get(i16));
        }
        if (this.f328499g != null) {
            sb6.append('?');
            k0.i(sb6, this.f328499g);
        }
        if (this.f328500h != null) {
            sb6.append('#');
            sb6.append(this.f328500h);
        }
        return sb6.toString();
    }
}
