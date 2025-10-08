package nb4;

import android.media.MediaFormat;
import android.os.SystemClock;
import com.tencent.mm.plugin.vlog.model.p0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.ConcurrentHashMap;
import oh5.f0;

/* loaded from: classes13.dex */
public final class u extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f309737d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f309738e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ km0.a f309739f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(x xVar, long j16, km0.a aVar) {
        super(2);
        this.f309737d = xVar;
        this.f309738e = j16;
        this.f309739f = aVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MediaFormat mediaFormat = (MediaFormat) obj;
        om0.v checker = (om0.v) obj2;
        kotlin.jvm.internal.o.g(checker, "checker");
        if (mediaFormat != null) {
            boolean z16 = mediaFormat.containsKey("crop-left") || mediaFormat.containsKey("crop-top") || mediaFormat.containsKey("crop-right") || mediaFormat.containsKey("crop-bottom");
            x xVar = this.f309737d;
            if (z16) {
                xVar.f309655h = mediaFormat.containsKey("crop-left") ? mediaFormat.getInteger("crop-left") : 0;
                xVar.f309656i = mediaFormat.containsKey("crop-top") ? mediaFormat.getInteger("crop-top") : 0;
                xVar.f309657j = mediaFormat.containsKey("crop-right") ? mediaFormat.getInteger("crop-right") : 0;
                xVar.f309658k = mediaFormat.containsKey("crop-bottom") ? mediaFormat.getInteger("crop-bottom") : 0;
                if (mediaFormat.containsKey("width") & mediaFormat.containsKey("height")) {
                    xVar.f309653f = mediaFormat.getInteger("width");
                    xVar.f309654g = mediaFormat.getInteger("height");
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(xVar.hashCode());
                sb6.append(' ');
                p0 p0Var = xVar.f309651d;
                sb6.append(p0Var.f165638c);
                sb6.append(" finish check crop rect:[");
                sb6.append(xVar.f309655h);
                sb6.append(", ");
                sb6.append(xVar.f309656i);
                sb6.append(", ");
                sb6.append(xVar.f309657j);
                sb6.append(", ");
                sb6.append(xVar.f309658k);
                sb6.append("], width:");
                sb6.append(xVar.f309653f);
                sb6.append(", height:");
                sb6.append(xVar.f309654g);
                m2.j("MicroMsg.VLogVideoPlayer", sb6.toString(), null);
                k kVar = k.f309695a;
                int i16 = xVar.f309653f;
                int i17 = xVar.f309654g;
                int i18 = xVar.f309655h;
                int i19 = xVar.f309656i;
                int i26 = xVar.f309657j;
                int i27 = xVar.f309658k;
                String path = p0Var.f165638c;
                kotlin.jvm.internal.o.g(path, "path");
                if (path.length() > 0) {
                    ConcurrentHashMap concurrentHashMap = k.f309696b;
                    a aVar = (a) concurrentHashMap.get(path);
                    if (aVar != null) {
                        m2.j("MicroMsg.VLogMaterialsInfoCache", "updateCache, path:" + path + ", width:" + i16 + ", height:height, rotate:-1, cropLeft:" + i18 + ", cropTop:" + i19 + ", cropRight:" + i26 + ", cropBottom:" + i27, null);
                        if (i16 > 0) {
                            aVar.f309641a = i16;
                        }
                        if (i17 > 0) {
                            aVar.f309642b = i17;
                        }
                        if (i18 >= 0) {
                            aVar.f309644d = i18;
                        }
                        if (i19 >= 0) {
                            aVar.f309645e = i19;
                        }
                        if (i26 >= 0) {
                            aVar.f309646f = i26;
                        }
                        if (i27 >= 0) {
                            aVar.f309647g = i27;
                        }
                        concurrentHashMap.put(path, aVar);
                    }
                }
            }
            StringBuilder sb7 = new StringBuilder();
            sb7.append(xVar.hashCode());
            sb7.append(' ');
            sb7.append(xVar.f309651d.f165638c);
            sb7.append(" finish check crop rect, notify all, cost:");
            boolean z17 = x8.f182599a;
            sb7.append(SystemClock.elapsedRealtime() - this.f309738e);
            sb7.append("ms");
            m2.j("MicroMsg.VLogVideoPlayer", sb7.toString(), null);
            this.f309739f.d();
        }
        return f0.f319900a;
    }
}
