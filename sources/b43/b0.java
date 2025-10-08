package b43;

import com.tencent.mm.sdk.platformtools.b2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.s6;
import java.io.FileNotFoundException;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public static final b0 f11859a = new b0();

    public final String a(String unzippath) {
        kotlin.jvm.internal.o.g(unzippath, "unzippath");
        try {
            HashMap map = (HashMap) b2.a(s6.b(new r6(unzippath.concat("/mbpkg_meta.txt")), null, 1, null));
            String str = (String) map.get("wxapkgName");
            m2.j("MBMagicPkgHelper", "readPkgPathFromUnZipPath metaMap:" + map, null);
            return unzippath + '/' + str;
        } catch (FileNotFoundException unused) {
            return "";
        }
    }
}
