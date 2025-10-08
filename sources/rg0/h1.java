package rg0;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.File;

/* loaded from: classes6.dex */
public class h1 implements i1 {

    /* renamed from: b, reason: collision with root package name */
    public static final h1 f345503b = new h1();

    /* renamed from: a, reason: collision with root package name */
    public e1 f345504a;

    public final void a(File file) {
        File[] fileArrListFiles;
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            m2.e("MicroMsg.FindOutDataDisappeared", "List %s directory:", file.getAbsolutePath());
            for (File file2 : fileArrListFiles) {
                m2.e("MicroMsg.FindOutDataDisappeared", " -> %s | Size: %s | Modified: %s", file2.getAbsolutePath(), Long.valueOf(file2.length()), Long.valueOf(file2.lastModified()));
            }
        }
    }

    public final void b(int i16, int i17, int i18) {
        if ((i16 & i17) != 0) {
            ql3.f.INSTANCE.c(21019, Boolean.FALSE, Integer.valueOf(i18), 200, "");
        }
    }

    public final void c(String str, String str2) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.FindOutDataDisappeared", "identity is %s?", str);
        } else {
            try {
                File file = new File(a3.f181960a.getFilesDir(), "identity_records");
                file.mkdirs();
                File file2 = new File(file, str);
                if (!file2.exists()) {
                    file2.createNewFile();
                    m2.s("MicroMsg.FindOutDataDisappeared", "identity is %s?", str);
                }
            } catch (Throwable th6) {
                m2.n("MicroMsg.FindOutDataDisappeared", th6, "", new Object[0]);
            }
        }
        ((rd5.t0) rd5.t0.f344539d).j(new f1(this, str2), 5000L);
    }
}
