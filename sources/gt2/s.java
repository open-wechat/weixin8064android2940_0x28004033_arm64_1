package gt2;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Comparator;
import rd5.t0;

/* loaded from: classes10.dex */
public final class s {

    /* renamed from: a */
    public final e0 f255812a;

    /* renamed from: b */
    public final k f255813b;

    /* renamed from: c */
    public final b f255814c;

    /* renamed from: d */
    public final String f255815d;

    /* renamed from: e */
    public boolean f255816e;

    /* renamed from: f */
    public final oh5.g f255817f;

    public s(e0 e0Var, k kVar, b bVar, int i16, kotlin.jvm.internal.i iVar) {
        e0 queryConfig;
        if ((i16 & 1) != 0) {
            oh5.g gVar = e0.f255763m;
            Comparator comparator = (Comparator) ((oh5.n) e0.f255763m).getValue();
            String str = (String) ((oh5.n) e0.f255764n).getValue();
            kotlin.jvm.internal.o.f(str, "access$getDEFAULT_ALL_MEDIA_FOLDER_NAME(...)");
            String str2 = (String) ((oh5.n) e0.f255765o).getValue();
            kotlin.jvm.internal.o.f(str2, "access$getDEFAULT_ALL_IMAGE_FOLDER_NAME(...)");
            String str3 = (String) ((oh5.n) e0.f255766p).getValue();
            kotlin.jvm.internal.o.f(str3, "access$getDEFAULT_ALL_VIDEO_FOLDER_NAME(...)");
            String str4 = (String) ((oh5.n) e0.f255767q).getValue();
            kotlin.jvm.internal.o.f(str4, "access$getDEFAULT_FAVORITE_FOLDER_NAME(...)");
            queryConfig = new e0(3, 2, true, false, false, 10240L, comparator, str, str2, str3, str4, (w) ((oh5.n) e0.f255768r).getValue(), new c0(), false, false, true, null);
        } else {
            queryConfig = e0Var;
        }
        k queryConst = (i16 & 2) != 0 ? new k() : kVar;
        b mediaFilter = (i16 & 4) != 0 ? new a(queryConfig.f255769a) : bVar;
        kotlin.jvm.internal.o.g(queryConfig, "queryConfig");
        kotlin.jvm.internal.o.g(queryConst, "queryConst");
        kotlin.jvm.internal.o.g(mediaFilter, "mediaFilter");
        this.f255812a = queryConfig;
        this.f255813b = queryConst;
        this.f255814c = mediaFilter;
        String str5 = "MicroMsg.MediaLoaderRequest[" + hashCode() + ']';
        this.f255815d = str5;
        this.f255817f = oh5.h.a(r.f255811d);
        m2.j(str5, "init: ", null);
    }

    public final void a(n nVar) {
        if (nVar == null) {
            m2.j(this.f255815d, "started: failed", null);
            return;
        }
        if (this.f255816e) {
            m2.j(this.f255815d, "started: skip", null);
            return;
        }
        this.f255816e = true;
        m2.j(this.f255815d, "start: controller[" + nVar.hashCode() + "] ", null);
        e eVar = (e) ((oh5.n) this.f255817f).getValue();
        eVar.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        nVar.f255810f = eVar;
        d dVar = new d(nVar, eVar, jUptimeMillis, this);
        m2.j(eVar.f255753a, "\u3010start\u3011ready, controller[" + nVar.hashCode() + "] isCancelled=" + nVar.f255809e + ", runnable=" + dVar, null);
        ((t0) t0.f344539d).g(dVar);
    }
}
