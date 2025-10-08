package pe3;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.vfs.r6;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final long f326757a = TimeUnit.DAYS.toMillis(7);

    /* renamed from: b, reason: collision with root package name */
    public static final r6 f326758b;

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f326759c;

    static {
        String strO;
        r6 r6VarJ = r6.j(a3.f181960a.getExternalCacheDir());
        f326758b = r6VarJ;
        String[] strArr = new String[2];
        strArr[0] = (r6VarJ == null || (strO = r6VarJ.o()) == null) ? null : strO.concat("/hprofs/");
        strArr[1] = (r6VarJ != null ? r6VarJ.o() : null) + "/matrix_resource";
        f326759c = strArr;
    }
}
