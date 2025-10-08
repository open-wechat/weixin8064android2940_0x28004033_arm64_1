package j9;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final File f278575a;

    /* renamed from: b, reason: collision with root package name */
    public final File f278576b;

    public c(File file) {
        this.f278575a = file;
        this.f278576b = new File(file.getPath() + ".bak");
    }

    public InputStream a() {
        File file = this.f278576b;
        boolean zExists = file.exists();
        File file2 = this.f278575a;
        if (zExists) {
            file2.delete();
            file.renameTo(file2);
        }
        return new FileInputStream(file2);
    }

    public OutputStream b() throws IOException {
        File file = this.f278575a;
        if (file.exists()) {
            File file2 = this.f278576b;
            if (file2.exists()) {
                file.delete();
            } else if (!file.renameTo(file2)) {
                Objects.toString(file);
                Objects.toString(file2);
            }
        }
        try {
            return new b(file);
        } catch (FileNotFoundException unused) {
            if (!file.getParentFile().mkdirs()) {
                throw new IOException("Couldn't create directory " + file);
            }
            try {
                return new b(file);
            } catch (FileNotFoundException unused2) {
                throw new IOException("Couldn't create " + file);
            }
        }
    }
}
