package j7;

import java.util.Iterator;

/* loaded from: classes14.dex */
public class o implements i {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f277891a;

    /* renamed from: b, reason: collision with root package name */
    public final String f277892b;

    public o(boolean z16, String str) {
        this.f277891a = z16;
        this.f277892b = str;
    }

    @Override // j7.i
    public boolean a(s sVar, y1 y1Var) {
        int i16;
        boolean z16 = this.f277891a;
        String strO = this.f277892b;
        if (z16 && strO == null) {
            strO = y1Var.o();
        }
        w1 w1Var = y1Var.f277729b;
        if (w1Var != null) {
            Iterator it = w1Var.f().iterator();
            i16 = 0;
            while (it.hasNext()) {
                y1 y1Var2 = (y1) ((a2) it.next());
                if (strO == null || y1Var2.o().equals(strO)) {
                    i16++;
                }
            }
        } else {
            i16 = 1;
        }
        return i16 == 1;
    }

    public String toString() {
        return this.f277891a ? String.format("only-of-type <%s>", this.f277892b) : String.format("only-child", new Object[0]);
    }
}
