package gt2;

/* loaded from: classes10.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public int f255788a;

    /* renamed from: b, reason: collision with root package name */
    public g0[] f255789b = new g0[16];

    public String a(String str) {
        int i16;
        if (str == null || str.isEmpty()) {
            return "";
        }
        int iHashCode = str.hashCode();
        int i17 = iHashCode ^ (iHashCode >>> 16);
        g0 g0Var = this.f255789b[(r1.length - 1) & i17];
        while (true) {
            if (g0Var == null) {
                g0Var = null;
                break;
            }
            if (g0Var.f255784a == i17 && g0Var.f255785b.equals(str)) {
                break;
            }
            g0Var = g0Var.f255786c;
        }
        if (g0Var != null) {
            return g0Var.f255785b;
        }
        g0[] g0VarArr = this.f255789b;
        int length = g0VarArr.length;
        if (this.f255788a >= (length >> 2) * 3) {
            int i18 = length << 1;
            int i19 = i18 - 1;
            g0[] g0VarArr2 = new g0[i18];
            for (g0 g0Var2 : g0VarArr) {
                while (g0Var2 != null) {
                    g0 g0Var3 = g0Var2.f255786c;
                    int i26 = g0Var2.f255784a & i19;
                    g0Var2.f255786c = g0VarArr2[i26];
                    g0VarArr2[i26] = g0Var2;
                    g0Var2 = g0Var3;
                }
            }
            this.f255789b = g0VarArr2;
            i16 = i17 & i19;
        } else {
            i16 = i17 & (length - 1);
        }
        g0[] g0VarArr3 = this.f255789b;
        g0VarArr3[i16] = new g0(i17, str, g0VarArr3[i16]);
        this.f255788a++;
        return str;
    }
}
