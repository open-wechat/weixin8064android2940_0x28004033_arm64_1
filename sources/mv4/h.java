package mv4;

import java.io.File;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes9.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final String f307348a;

    /* renamed from: b, reason: collision with root package name */
    public static String f307349b;

    static {
        String str = File.separator;
        f307348a = str;
        f307349b = "testfile" + ((Object) str) + "temp" + ((Object) str);
    }

    public static final File a() {
        StringBuilder sb6 = new StringBuilder();
        String str = f307349b;
        String separator = f307348a;
        o.f(separator, "separator");
        sb6.append(i0.m(str, separator, false, 2, null) ? f307349b : o.m(f307349b, separator));
        sb6.append("mm_compressor_");
        sb6.append(System.nanoTime());
        sb6.append(".file");
        File file = new File(sb6.toString());
        if (file.exists()) {
            file.delete();
        }
        if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
            String msg = o.m("createTmpFile but cant not mkdir :", file.getParentFile().getAbsolutePath());
            o.g(msg, "msg");
            d.f307344a.e("MicroMsg.TempFile", msg);
        }
        String msg2 = o.m("createTmpFile:", file.getAbsolutePath());
        o.g(msg2, "msg");
        d.f307344a.i("MicroMsg.TempFile", msg2);
        file.createNewFile();
        return file;
    }
}
