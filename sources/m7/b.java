package m7;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import l7.r;

/* loaded from: classes11.dex */
public class b implements l7.a {

    /* renamed from: a, reason: collision with root package name */
    public final a f302908a;

    /* renamed from: b, reason: collision with root package name */
    public File f302909b;

    /* renamed from: c, reason: collision with root package name */
    public RandomAccessFile f302910c;

    public b(File file, a aVar) throws r {
        File file2;
        try {
            if (aVar == null) {
                throw new NullPointerException();
            }
            this.f302908a = aVar;
            f.a(file.getParentFile());
            boolean zExists = file.exists();
            if (zExists) {
                file2 = file;
            } else {
                file2 = new File(file.getParentFile(), file.getName() + ".download");
            }
            this.f302909b = file2;
            this.f302910c = new RandomAccessFile(this.f302909b, zExists ? "r" : "rw");
        } catch (IOException e16) {
            throw new r("Error using file " + file + " as disc cache", e16);
        }
    }

    public synchronized void a(byte[] bArr, int i16) {
        try {
            if (e()) {
                throw new r("Error append cache: cache file " + this.f302909b + " is completed!");
            }
            this.f302910c.seek(b());
            this.f302910c.write(bArr, 0, i16);
        } catch (IOException e16) {
            throw new r(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i16), this.f302910c, Integer.valueOf(bArr.length)), e16);
        }
    }

    public synchronized long b() {
        try {
        } catch (IOException e16) {
            throw new r("Error reading length of file " + this.f302909b, e16);
        }
        return (int) this.f302910c.length();
    }

    public synchronized void c() {
        try {
            this.f302910c.close();
            a aVar = this.f302908a;
            File file = this.f302909b;
            h hVar = (h) aVar;
            hVar.getClass();
            hVar.f302913a.submit(new g(hVar, file));
        } catch (IOException e16) {
            throw new r("Error closing file " + this.f302909b, e16);
        }
    }

    public synchronized void d() {
        if (e()) {
            return;
        }
        c();
        File file = new File(this.f302909b.getParentFile(), this.f302909b.getName().substring(0, this.f302909b.getName().length() - 9));
        if (!this.f302909b.renameTo(file)) {
            throw new r("Error renaming file " + this.f302909b + " to " + file + " for completion!");
        }
        this.f302909b = file;
        try {
            this.f302910c = new RandomAccessFile(this.f302909b, "r");
            a aVar = this.f302908a;
            File file2 = this.f302909b;
            h hVar = (h) aVar;
            hVar.getClass();
            hVar.f302913a.submit(new g(hVar, file2));
        } catch (IOException e16) {
            throw new r("Error opening " + this.f302909b + " as disc cache", e16);
        }
    }

    public synchronized boolean e() {
        return !this.f302909b.getName().endsWith(".download");
    }
}
