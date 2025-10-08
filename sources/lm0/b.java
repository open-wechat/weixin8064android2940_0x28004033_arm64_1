package lm0;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f298742a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f298743b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f298744c = new HashMap();

    public static final c b(boolean z16, long j16) {
        c cVar = new c(z16, j16);
        f298743b.put(Integer.valueOf(cVar.hashCode()), new WeakReference(cVar));
        return cVar;
    }

    public final a a(long j16) {
        a aVar = new a(j16);
        f298744c.put(Integer.valueOf(aVar.hashCode()), new WeakReference(aVar));
        return aVar;
    }

    public final synchronized void c() {
        StringBuilder sb6 = new StringBuilder("--------printAllocatedGLObjectInfo, current allocated tex size:");
        HashMap map = f298743b;
        sb6.append(map.size());
        sb6.append(", frameBuffer size:");
        sb6.append(f298744c.size());
        sb6.append(" calledStack:");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        m2.j("MicroMsg.GLObjectFactory", sb6.toString(), null);
        m2.j("MicroMsg.GLObjectFactory", "--------------------------------------------", null);
        for (Map.Entry entry : new HashMap(map).entrySet()) {
            Integer num = (Integer) entry.getKey();
            c cVar = (c) ((WeakReference) entry.getValue()).get();
            if (cVar == null) {
                m2.j("MicroMsg.GLObjectFactory", num + " tex recycled", null);
                f298743b.remove(num);
            } else if (cVar.f298745d) {
                f298743b.remove(num);
                StringBuilder sb7 = new StringBuilder();
                sb7.append(num);
                sb7.append(" tex released, texId:");
                sb7.append(cVar.f298746e);
                sb7.append(", external:");
                sb7.append(!cVar.f298747f);
                sb7.append(", allocatedTid:");
                sb7.append(cVar.f298750i);
                m2.j("MicroMsg.GLObjectFactory", sb7.toString(), null);
            } else {
                StringBuilder sb8 = new StringBuilder();
                sb8.append(num);
                sb8.append(" tex leak, texId:");
                sb8.append(cVar.f298746e);
                sb8.append(", external:");
                sb8.append(!cVar.f298747f);
                sb8.append(", allocatedTid:");
                sb8.append(cVar.f298750i);
                m2.j("MicroMsg.GLObjectFactory", sb8.toString(), null);
            }
        }
        for (Map.Entry entry2 : new HashMap(f298744c).entrySet()) {
            Integer num2 = (Integer) entry2.getKey();
            a aVar = (a) ((WeakReference) entry2.getValue()).get();
            if (aVar == null) {
                m2.j("MicroMsg.GLObjectFactory", num2 + " fbo recycled", null);
                f298744c.remove(num2);
            } else if (aVar.f298737d) {
                f298744c.remove(num2);
                m2.j("MicroMsg.GLObjectFactory", num2 + " fbo released, fbo:" + aVar.f298738e + ", allocatedTid:" + aVar.f298740g, null);
            } else {
                m2.j("MicroMsg.GLObjectFactory", num2 + " fbo leak, fbo:" + aVar.f298738e + ", allocatedTid:" + aVar.f298740g, null);
            }
        }
        m2.j("MicroMsg.GLObjectFactory", "--------finish printAllocatedGLObjectInfo--------", null);
    }
}
