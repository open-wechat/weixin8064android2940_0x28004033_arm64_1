package cu1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public class e {

    /* renamed from: c */
    public static e f206115c;

    /* renamed from: a */
    public boolean f206116a = false;

    /* renamed from: b */
    public final Pattern f206117b = Pattern.compile("_\\d");

    public static e b() {
        if (f206115c == null) {
            synchronized (e.class) {
                f206115c = new e();
            }
        }
        return f206115c;
    }

    public void a(String str) {
        r6[] r6VarArrE;
        r6 r6Var = new r6(z7.a(str));
        if (!r6Var.m() || !r6Var.w() || (r6VarArrE = r6Var.E()) == null || r6VarArrE.length <= 0) {
            return;
        }
        for (r6 r6Var2 : r6VarArrE) {
            if (r6Var2.w()) {
                a(r6Var2.t());
            } else {
                r6Var2.getName();
                r6Var2.l();
            }
        }
    }

    public void c(String str) {
        r6[] r6VarArrE;
        r6 r6Var = new r6(z7.a(str));
        if (!r6Var.m() || !r6Var.w() || (r6VarArrE = r6Var.E()) == null || r6VarArrE.length <= 0) {
            return;
        }
        for (r6 r6Var2 : r6VarArrE) {
            if (!this.f206116a) {
                m2.j("MicroMsg.emoji.EmojiFileCleanTaskManager", "stop run", null);
                return;
            }
            if (r6Var2.w()) {
                c(r6Var2.t());
            } else {
                String name = r6Var2.getName();
                if (this.f206117b.matcher(name).find() || name.startsWith("temp")) {
                    r6Var2.l();
                }
            }
        }
    }
}
