package wp4;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.io.File;
import java.util.Map;
import kotlin.jvm.internal.o;
import rd5.t0;
import rg0.j1;

/* loaded from: classes8.dex */
public abstract class b {

    /* renamed from: a */
    public static final boolean[] f394258a = new boolean[21];

    public static boolean a(String path) {
        o.g(path, "path");
        return ((Boolean) wn.a.a(path, false).f319915d).booleanValue();
    }

    public static boolean b() throws Throwable {
        j1.i();
        if (!j1.u().l()) {
            return true;
        }
        ((t0) t0.f344539d).g(new b$$a());
        String path = vj0.b.D();
        o.g(path, "path");
        oh5.o oVarA = wn.a.a(path, false);
        if (((Boolean) oVarA.f319915d).booleanValue()) {
            return true;
        }
        Map mapB = wn.a.b(a3.f181960a, "File_WriteSdTest", new File(vj0.b.D()), (Throwable) oVarA.f319917f);
        zn.a.a(CodecError.CONFIG_SURFACE_NULL, "SdcardCompat", (Throwable) oVarA.f319917f, mapB, "WriteSdTest", (String) oVarA.f319916e);
        if (!wn.a.f393991b) {
            oh5.o oVarA2 = wn.a.a(vj0.b.D(), true);
            if (((Boolean) oVarA2.f319915d).booleanValue()) {
                return true;
            }
            zn.a.a(CodecError.CONFIG_SURFACE_NULL, "SdcardCompat", (Throwable) oVarA2.f319917f, mapB, "WriteSdTestSimpleMode", (String) oVarA2.f319916e);
        }
        return !wn.a.f393992c;
    }
}
