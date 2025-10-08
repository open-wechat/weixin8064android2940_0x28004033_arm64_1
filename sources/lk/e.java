package lk;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class e {

    /* renamed from: d, reason: collision with root package name */
    public static e f298503d;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f298504a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public String f298505b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f298506c;

    public static e c() {
        if (f298503d == null) {
            synchronized (e.class) {
                if (f298503d == null) {
                    f298503d = new e();
                }
            }
        }
        return f298503d;
    }

    public synchronized boolean a(String str) {
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioCachePathMgr", "delete path:%s", str);
        String strA = uk.d.a("" + str.hashCode());
        if (!this.f298504a.contains(strA)) {
            this.f298504a.remove(strA);
        }
        return true;
    }

    public final r6 b() {
        r6 r6Var = new r6(this.f298506c);
        if (!r6Var.m()) {
            try {
                r6Var.k();
            } catch (IOException e16) {
                int i16 = uk.b.f373543a;
                m2.n("MicroMsg.Mix.AudioCachePathMgr", e16, "getCacheFile", new Object[0]);
            }
        }
        return r6Var;
    }

    public synchronized boolean d(String str) {
        return this.f298504a.contains(uk.d.a("" + str.hashCode()));
    }
}
