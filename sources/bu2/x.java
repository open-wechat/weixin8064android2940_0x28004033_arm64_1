package bu2;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f18086a = new LinkedHashMap();

    static {
        b(0, lu2.w.class);
        b(10000, lu2.s.class);
        b(10001, lu2.c.class);
        b(10002, lu2.v.class);
        b(CodecError.CONFIG_SURFACE_NULL, lu2.r.class);
        b(CodecError.CONFIG_SURFACE_NOT_VALID, lu2.o.class);
        b(10005, lu2.e.class);
        b(10006, lu2.m.class);
        b(CdnLogic.kMediaTypeFavoriteBigFile, lu2.p.class);
        b(10008, lu2.i.class);
        b(10009, lu2.l.class);
        b(10010, lu2.h.class);
    }

    public static int a(int i16, int i17) {
        if (i16 == 1) {
            return 10000;
        }
        if (i16 == 3) {
            return 10009;
        }
        if (i16 == 47) {
            return 10005;
        }
        if (i16 != 32) {
            return 0;
        }
        switch (i17) {
            case 1:
                return 10001;
            case 2:
                return 10002;
            case 3:
                return CodecError.CONFIG_SURFACE_NULL;
            case 4:
                return CodecError.CONFIG_SURFACE_NOT_VALID;
            case 5:
                return 10006;
            case 6:
                return CdnLogic.kMediaTypeFavoriteBigFile;
            case 7:
                return 10008;
            case 8:
                return 10010;
            default:
                return 0;
        }
    }

    public static void b(int i16, Class cls) {
        Integer numValueOf = Integer.valueOf(i16);
        Map map = f18086a;
        if (map.containsKey(numValueOf)) {
            return;
        }
        map.put(Integer.valueOf(i16), cls);
    }
}
