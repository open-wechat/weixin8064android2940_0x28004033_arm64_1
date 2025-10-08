package fk;

import android.os.Looper;
import android.util.SparseArray;
import com.eclipsesource.mmv8.V8Object;

/* loaded from: classes8.dex */
public class w2 extends r1 {

    /* renamed from: d */
    public volatile Looper f230162d;

    /* renamed from: b */
    public int f230160b = 0;

    /* renamed from: c */
    public final SparseArray f230161c = new SparseArray();

    /* renamed from: e */
    public boolean f230163e = false;

    public static int d(String str, int i16) {
        if (str == null) {
            return i16;
        }
        try {
            return str.length() <= 0 ? i16 : Integer.decode(str).intValue();
        } catch (NumberFormatException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.J2V8.V8DirectApiTimer", e16, "", new Object[0]);
            return i16;
        }
    }

    @Override // fk.r1
    public void a() {
        for (int i16 = 0; i16 < this.f230161c.size(); i16++) {
            ((u2) this.f230161c.valueAt(i16)).a();
        }
        this.f230161c.clear();
        Looper looper = this.f230162d;
        if (looper == null || Looper.getMainLooper() == looper) {
            return;
        }
        looper.quit();
        this.f230162d = null;
    }

    @Override // fk.r1
    public void c(q0 q0Var, V8Object v8Object) {
        if (!(q0Var.f230072b instanceof h)) {
            this.f230162d = Looper.getMainLooper();
        }
        if (!this.f230163e) {
            p pVar = q0Var.f230072b;
            if ((pVar instanceof e0) && ((e0) pVar).f229932q) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.J2V8.V8DirectApiTimer", "hy: node env do not need java imp timer", null);
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.J2V8.V8DirectApiTimer", "hy: not node. need to inject direct timer", null);
        v8Object.registerJavaMethod(new o2(this, q0Var), "setTimeout");
        v8Object.registerJavaMethod(new p2(this, q0Var), "setInterval");
        v8Object.registerJavaMethod(new q2(this), "clearTimeout");
        v8Object.registerJavaMethod(new r2(this), "clearInterval");
    }
}
