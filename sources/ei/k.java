package ei;

import android.os.Process;
import java.io.File;
import java.io.FileNotFoundException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;
import oh5.n;
import ph5.v;
import ph5.z;

/* loaded from: classes11.dex */
public final class k {

    /* renamed from: e, reason: collision with root package name */
    public static final k f221376e = new k();

    /* renamed from: a, reason: collision with root package name */
    public static final long f221372a = TimeUnit.DAYS.toMillis(7);

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f221373b = oh5.h.a(h.f221370d);

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f221374c = oh5.h.a(g.f221369d);

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f221375d = oh5.h.a(j.f221371d);

    public static final String c(String name) {
        o.g(name, "name");
        vi.j.c("Matrix.HprofFileManager", "file name = ".concat(name), new Object[0]);
        Matcher matcher = Pattern.compile(".*-(MATRIX_REFKEY.*).hprof").matcher(name);
        if (!matcher.find()) {
            return null;
        }
        String strGroup = matcher.group(1);
        vi.j.c("Matrix.HprofFileManager", "key = " + strGroup, new Object[0]);
        return strGroup;
    }

    public final String a(String str, String str2) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append('-');
        sb6.append((String) ((n) f221375d).getValue());
        sb6.append('-');
        sb6.append(Process.myPid());
        sb6.append('-');
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) ((n) f221374c).getValue();
        Calendar calendar = Calendar.getInstance();
        o.f(calendar, "Calendar.getInstance()");
        sb6.append(simpleDateFormat.format(calendar.getTime()));
        sb6.append('-');
        sb6.append(str2);
        sb6.append(".hprof");
        return sb6.toString();
    }

    public final File b() {
        return (File) ((n) f221373b).getValue();
    }

    public final void d(File file, boolean z16) throws FileNotFoundException {
        File[] fileArrListFiles;
        File[] fileArrListFiles2;
        if (!file.exists() && (!file.mkdirs() || !file.canWrite())) {
            String str = "fialed to create new hprof file since path: " + file.getAbsolutePath() + " is not writable";
            vi.j.b("Matrix.HprofFileManager", str, new Object[0]);
            throw new FileNotFoundException(str);
        }
        if (file.isDirectory()) {
            if (file.isDirectory() && (fileArrListFiles2 = file.listFiles()) != null) {
                if (fileArrListFiles2.length > 1) {
                    v.z(fileArrListFiles2, new i());
                }
                for (File it : fileArrListFiles2) {
                    StringBuilder sb6 = new StringBuilder("==> list sorted: ");
                    o.f(it, "it");
                    sb6.append(it.getAbsolutePath());
                    sb6.append(", last mod = ");
                    sb6.append(it.lastModified());
                    vi.j.a("Matrix.HprofFileManager", sb6.toString(), new Object[0]);
                }
                if (fileArrListFiles2.length >= 10) {
                    Iterator it5 = z.n0(fileArrListFiles2, (fileArrListFiles2.length - 10) + 1).iterator();
                    while (it5.hasNext()) {
                        ((File) it5.next()).delete();
                    }
                }
            }
            if (file.getFreeSpace() < 12884901888L && (fileArrListFiles = file.listFiles()) != null) {
                for (File file2 : fileArrListFiles) {
                    file2.delete();
                }
            }
            if (file.getFreeSpace() >= (z16 ? 1073741824L : 12884901888L)) {
                return;
            }
            throw new FileNotFoundException("free space(" + file.getFreeSpace() + ") less than 12884901888, skip dump hprof");
        }
    }

    public final File e(String prefix, String key, boolean z16) throws FileNotFoundException {
        o.g(prefix, "prefix");
        o.g(key, "key");
        d(b(), z16);
        return new File(b(), a(prefix, key));
    }

    public final File f(String prefix, boolean z16) {
        o.g(prefix, "prefix");
        d(b(), z16);
        return new File(b(), a(prefix, ""));
    }
}
