package iy0;

import com.tencent.stubs.logger.Log;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class d implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public File f275063d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f275064e;

    public d() throws IOException {
        new ArrayList();
        this.f275064e = true;
        File fileCreateTempFile = File.createTempFile("mm_patch", "tmp");
        this.f275063d = fileCreateTempFile;
        fileCreateTempFile.deleteOnExit();
    }

    public void a() {
        try {
            File file = this.f275063d;
            if (file != null) {
                file.delete();
            }
        } catch (Exception e16) {
            Log.i("HdiffApk-tempFile", "e = " + e16);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f275064e) {
            this.f275063d.delete();
        }
    }
}
