package of5;

import java.util.Enumeration;
import java.util.zip.ZipEntry;

/* loaded from: classes11.dex */
public class e implements Enumeration {

    /* renamed from: a, reason: collision with root package name */
    public final Enumeration f319370a;

    public e(Enumeration enumeration, d dVar) {
        this.f319370a = enumeration;
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.f319370a.hasMoreElements();
    }

    @Override // java.util.Enumeration
    public Object nextElement() {
        String name;
        ZipEntry zipEntry = (ZipEntry) this.f319370a.nextElement();
        if (zipEntry == null || (name = zipEntry.getName()) == null || !(name.contains("../") || name.contains("..\\"))) {
            return zipEntry;
        }
        throw new SecurityException("\u975e\u6cd5entry\u8def\u5f84:" + zipEntry.getName());
    }
}
