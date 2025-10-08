package rg0;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.File;
import java.nio.charset.StandardCharsets;

/* loaded from: classes6.dex */
public class f1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f345490d;

    /* renamed from: e */
    public final /* synthetic */ h1 f345491e;

    public f1(h1 h1Var, String str) {
        this.f345491e = h1Var;
        this.f345490d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f345490d;
        try {
            this.f345491e.getClass();
            File file = new File(a3.f181960a.getExternalFilesDir(null), "external_used_mark");
            if (!file.exists()) {
                file.createNewFile();
            }
            m2.j("MicroMsg.FindOutDataDisappeared", "Update private usage '%s'", str);
            w6.S(file.getAbsolutePath(), str.getBytes(StandardCharsets.UTF_8));
        } catch (Throwable th6) {
            m2.n("MicroMsg.FindOutDataDisappeared", th6, "", new Object[0]);
        }
    }
}
