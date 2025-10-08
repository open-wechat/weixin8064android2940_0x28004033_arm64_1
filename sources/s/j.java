package s;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.ArraySet;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import l.p;

/* loaded from: classes11.dex */
public final class j {

    /* renamed from: d */
    public final p f351247d;

    /* renamed from: a */
    public final List f351244a = new Vector();

    /* renamed from: b */
    public final Map f351245b = new ConcurrentHashMap();

    /* renamed from: c */
    public final Set f351246c = Collections.synchronizedSet(new ArraySet());

    /* renamed from: e */
    public final m.b f351248e = m.a.f301578a;

    /* renamed from: f */
    public final o.a f351249f = new o.a();

    public j(p pVar) {
        this.f351247d = pVar;
        h hVar = new h(this);
        synchronized (h.c.class) {
            if (h.c.f257184a != null) {
                h.a aVar = h.c.f257184a;
                synchronized (aVar) {
                    aVar.f257183b.add(hVar);
                }
            }
        }
    }

    public void a(String str) {
        if (hb5.j.f260490b.f260481o) {
            this.f351248e.getClass();
            if (TextUtils.isEmpty(str)) {
                m.a.f301578a.a();
                return;
            }
            String[] strArrSplit = str.split(",");
            if (strArrSplit.length <= 1) {
                m.a.f301578a.b(str);
                return;
            }
            for (String str2 : strArrSplit) {
                m.a.f301578a.b(str2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:264:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x01ae A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x015c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x013c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:360:? A[Catch: all -> 0x0175, SYNTHETIC, TryCatch #3 {, blocks: (B:220:0x00f9, B:246:0x0154, B:224:0x00ff, B:241:0x013c, B:245:0x0142, B:252:0x015c, B:257:0x0174, B:256:0x0162), top: B:329:0x00f9, inners: #0, #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(l.w r20, t.a r21) {
        /*
            Method dump skipped, instructions count: 691
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s.j.b(l.w, t.a):void");
    }

    public kb5.f c(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("hostname".concat(" can not be empty"));
        }
        m.b bVar = this.f351248e;
        bVar.getClass();
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("hostname".concat(" can not be empty"));
        }
        kb5.f fVar = (kb5.f) ((ConcurrentHashMap) bVar.f301579a).get(str);
        if (fVar == null) {
            return null;
        }
        mb5.a aVar = (mb5.a) fVar.f288287e;
        if (hb5.j.f260490b.f260481o || aVar.f303803p > SystemClock.elapsedRealtime()) {
            return fVar;
        }
        g.b.b("Cache of %s(%d) expired", str, Integer.valueOf(this.f351247d.a().f294781b));
        bVar.b(str);
        return null;
    }
}
