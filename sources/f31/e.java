package f31;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;

/* loaded from: classes6.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f225759a;

    static {
        e.class.getClassLoader();
        f225759a = false;
    }

    public static r6 a(String str, String str2) throws Throwable {
        BufferedInputStream bufferedInputStream;
        Throwable th6;
        BufferedOutputStream bufferedOutputStream;
        r6 r6VarJ = r6.j(a3.f181960a.getDir("magicbrush", 0));
        if (!r6VarJ.m() && !r6VarJ.H()) {
            throw new IllegalStateException();
        }
        r6 r6Var = new r6(r6VarJ, str);
        try {
            bufferedInputStream = new BufferedInputStream(w6.F(str2));
            try {
                bufferedOutputStream = new BufferedOutputStream(w6.I(r6Var));
            } catch (Throwable th7) {
                bufferedOutputStream = null;
                th6 = th7;
            }
        } catch (Throwable th8) {
            bufferedInputStream = null;
            th6 = th8;
            bufferedOutputStream = null;
        }
        try {
            wm5.d.b(bufferedInputStream, bufferedOutputStream);
            wm5.d.a(bufferedInputStream);
            wm5.d.a(bufferedOutputStream);
            return r6Var;
        } catch (Throwable th9) {
            th6 = th9;
            wm5.d.a(bufferedInputStream);
            wm5.d.a(bufferedOutputStream);
            throw th6;
        }
    }
}
