package kl0;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Throwable f291298d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String[] f291299e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f291300f;

    public w(Throwable th6, String[] strArr, String str) {
        this.f291298d = th6;
        this.f291299e = strArr;
        this.f291300f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strE0;
        String[] strArr = new String[3];
        strArr[0] = "HiddenApiExempt";
        String string = Arrays.toString(this.f291299e);
        kotlin.jvm.internal.o.f(string, "toString(...)");
        strArr[1] = string;
        String str = this.f291300f;
        if (str != null) {
            List listB0 = wk5.n0.b0(str, new String[]{"\n"}, false, 0, 6, null);
            Iterator it = listB0.iterator();
            int i16 = -1;
            int i17 = 0;
            int i18 = -1;
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    int i19 = i17 + 1;
                    if (i17 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    String string2 = wk5.n0.q0((String) next).toString();
                    if (wk5.n0.A(string2, "libwechatnormsg.so", false, 2, null)) {
                        strE0 = "normsg";
                        break;
                    }
                    if (wk5.n0.A(string2, "com.tencent.matrix.hook.jnihook.JniHookJni", false, 2, null)) {
                        i16 = i17;
                    }
                    if (wk5.i0.m(string2, "libmatrix-jnihook.so", false, 2, null)) {
                        i18 = i17;
                    }
                    i17 = i19;
                } else {
                    if (i16 < i18) {
                        i16 = i18;
                    }
                    int i26 = i16 >= 0 ? i16 : 0;
                    int size = listB0.size() - 1;
                    if (i26 > size) {
                        i26 = size;
                    }
                    strE0 = ph5.n0.e0(ph5.n0.I0(listB0.subList(i26, listB0.size()), 50), ";", null, null, 0, null, null, 62, null);
                }
            }
        } else {
            strE0 = null;
        }
        strArr[2] = strE0;
        zn.a.a(1, "CompatProfiler", this.f291298d, null, strArr);
    }
}
