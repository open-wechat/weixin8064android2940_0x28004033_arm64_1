package om5;

import java.io.File;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;

/* loaded from: classes11.dex */
public class h extends f {

    /* renamed from: f, reason: collision with root package name */
    public final File f321067f;

    public h() throws IOException {
        super(null);
        File fileCreateTempFile = File.createTempFile("commons-compress", "packtemp");
        this.f321067f = fileCreateTempFile;
        fileCreateTempFile.deleteOnExit();
        ((FilterOutputStream) this).out = Files.newOutputStream(fileCreateTempFile.toPath(), new OpenOption[0]);
    }

    @Override // om5.f
    public InputStream b() throws IOException {
        ((FilterOutputStream) this).out.close();
        return new g(this, Files.newInputStream(this.f321067f.toPath(), new OpenOption[0]));
    }
}
