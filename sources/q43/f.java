package q43;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.w6;
import java.util.Map;
import kotlin.jvm.internal.o;
import ph5.q0;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a */
    public final Map f333063a;

    /* renamed from: b */
    public final String f333064b;

    /* renamed from: c */
    public final String f333065c;

    /* renamed from: d */
    public String f333066d;

    /* renamed from: e */
    public l f333067e;

    /* renamed from: f */
    public g f333068f;

    public f(Map pathMap, String mediaId, String previewPath, String detectPath, l detectType, g loadStrategy, int i16, kotlin.jvm.internal.i iVar) {
        pathMap = (i16 & 1) != 0 ? q0.f327432d : pathMap;
        previewPath = (i16 & 4) != 0 ? "" : previewPath;
        detectPath = (i16 & 8) != 0 ? "" : detectPath;
        detectType = (i16 & 16) != 0 ? l.f333082d : detectType;
        loadStrategy = (i16 & 32) != 0 ? new a() : loadStrategy;
        o.g(pathMap, "pathMap");
        o.g(mediaId, "mediaId");
        o.g(previewPath, "previewPath");
        o.g(detectPath, "detectPath");
        o.g(detectType, "detectType");
        o.g(loadStrategy, "loadStrategy");
        this.f333063a = pathMap;
        this.f333064b = mediaId;
        this.f333065c = previewPath;
        this.f333066d = detectPath;
        this.f333067e = detectType;
        this.f333068f = loadStrategy;
    }

    public final f a(l type) {
        o.g(type, "type");
        f fVar = new f(this.f333063a, this.f333064b, this.f333065c, this.f333066d, null, this.f333068f, 16, null);
        String str = (String) fVar.f333063a.get(type);
        if (str == null) {
            str = "";
        }
        fVar.f333066d = str;
        fVar.f333067e = type;
        return fVar;
    }

    public final f b(l... args) {
        o.g(args, "args");
        for (l lVar : args) {
            String str = (String) this.f333063a.get(lVar);
            if (!x8.K0(str) && w6.k(str)) {
                return a(lVar);
            }
        }
        return a(l.f333082d);
    }

    public final String c() {
        if (this.f333067e == l.f333082d) {
            String str = z.f182616a;
        }
        return this.f333066d;
    }
}
