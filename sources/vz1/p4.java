package vz1;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class p4 {

    /* renamed from: a, reason: collision with root package name */
    public static String f387423a = "";

    /* renamed from: b, reason: collision with root package name */
    public static Set f387424b;

    static {
        if (ol4.p.f320585a) {
            return;
        }
        synchronized (ol4.p.class) {
            if (!ol4.p.f320585a) {
                ol4.p.a();
                ol4.p.f320585a = true;
            }
        }
    }

    public static String a(boolean z16) {
        if (z16) {
            return rg0.j1.u().e();
        }
        if (x8.K0(f387423a)) {
            f387423a = vj0.b.h();
        }
        return f387423a;
    }

    public static String b() {
        StringBuilder sb6 = new StringBuilder();
        r6 r6Var = new r6(a(false), "wenote/html/upload");
        if (!r6Var.m()) {
            r6Var.H();
        }
        sb6.append(r6Var.o());
        sb6.append("/wenoteupload.htm");
        return sb6.toString();
    }

    public static String c() {
        r6 r6Var = new r6(a(true), "wenote/image/localpath");
        if (!r6Var.m()) {
            r6Var.H();
        }
        return r6Var.o();
    }
}
