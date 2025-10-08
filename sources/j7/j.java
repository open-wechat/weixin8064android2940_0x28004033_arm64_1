package j7;

import java.util.Iterator;

/* loaded from: classes14.dex */
public class j implements i {

    /* renamed from: a, reason: collision with root package name */
    public final int f277827a;

    /* renamed from: b, reason: collision with root package name */
    public final int f277828b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f277829c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f277830d;

    /* renamed from: e, reason: collision with root package name */
    public final String f277831e;

    public j(int i16, int i17, boolean z16, boolean z17, String str) {
        this.f277827a = i16;
        this.f277828b = i17;
        this.f277829c = z16;
        this.f277830d = z17;
        this.f277831e = str;
    }

    @Override // j7.i
    public boolean a(s sVar, y1 y1Var) {
        int i16;
        int i17;
        boolean z16 = this.f277830d;
        String strO = this.f277831e;
        if (z16 && strO == null) {
            strO = y1Var.o();
        }
        w1 w1Var = y1Var.f277729b;
        if (w1Var != null) {
            Iterator it = w1Var.f().iterator();
            i16 = 0;
            i17 = 0;
            while (it.hasNext()) {
                y1 y1Var2 = (y1) ((a2) it.next());
                if (y1Var2 == y1Var) {
                    i16 = i17;
                }
                if (strO == null || y1Var2.o().equals(strO)) {
                    i17++;
                }
            }
        } else {
            i16 = 0;
            i17 = 1;
        }
        int i18 = this.f277829c ? i16 + 1 : i17 - i16;
        int i19 = this.f277827a;
        int i26 = this.f277828b;
        if (i19 == 0) {
            return i18 == i26;
        }
        if ((i18 - i26) % i19 == 0) {
            return Integer.signum(i18 - i26) == 0 || Integer.signum(i18 - i26) == Integer.signum(i19);
        }
        return false;
    }

    public String toString() {
        String str = this.f277829c ? "" : "last-";
        boolean z16 = this.f277830d;
        int i16 = this.f277828b;
        int i17 = this.f277827a;
        return z16 ? String.format("nth-%schild(%dn%+d of type <%s>)", str, Integer.valueOf(i17), Integer.valueOf(i16), this.f277831e) : String.format("nth-%schild(%dn%+d)", str, Integer.valueOf(i17), Integer.valueOf(i16));
    }
}
