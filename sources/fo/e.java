package fo;

import android.media.MediaRecorder;
import android.os.ParcelFileDescriptor;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;

/* loaded from: classes10.dex */
public class e extends MediaRecorder {

    /* renamed from: a */
    public r6 f232253a;

    /* renamed from: b */
    public FileDescriptor f232254b;

    @Override // android.media.MediaRecorder
    public void prepare() throws IllegalStateException, IOException {
        FileDescriptor fileDescriptor = this.f232254b;
        if (fileDescriptor != null) {
            super.setOutputFile(fileDescriptor);
            super.prepare();
            return;
        }
        r6 r6Var = this.f232253a;
        if (r6Var == null) {
            throw new IOException("No valid output file");
        }
        ParcelFileDescriptor parcelFileDescriptorA = w6.A(r6Var.f199852d, r6Var.J(), "rw");
        try {
            super.setOutputFile(parcelFileDescriptorA.getFileDescriptor());
            super.prepare();
            parcelFileDescriptorA.close();
        } catch (Throwable th6) {
            if (parcelFileDescriptorA != null) {
                try {
                    parcelFileDescriptorA.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    @Override // android.media.MediaRecorder
    public void setOutputFile(String str) {
        this.f232253a = str == null ? null : new r6(z7.a(str));
        this.f232254b = null;
    }

    @Override // android.media.MediaRecorder
    public void setOutputFile(File file) {
        setOutputFile(file.getPath());
    }

    @Override // android.media.MediaRecorder
    public void setOutputFile(FileDescriptor fileDescriptor) {
        this.f232253a = null;
        this.f232254b = fileDescriptor;
    }
}
