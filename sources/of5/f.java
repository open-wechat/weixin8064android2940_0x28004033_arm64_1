package of5;

import java.util.Enumeration;
import java.util.zip.ZipFile;

/* loaded from: classes11.dex */
public class f extends ZipFile {
    @Override // java.util.zip.ZipFile
    public Enumeration entries() {
        return new e(super.entries(), null);
    }
}
