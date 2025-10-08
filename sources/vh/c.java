package vh;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final e f381611a;

    /* renamed from: b, reason: collision with root package name */
    public final List f381612b;

    /* renamed from: c, reason: collision with root package name */
    public final List f381613c;

    /* renamed from: d, reason: collision with root package name */
    public long f381614d;

    /* renamed from: e, reason: collision with root package name */
    public int f381615e;

    public c(e eVar) {
        ArrayList arrayList = new ArrayList();
        this.f381612b = arrayList;
        this.f381613c = new ArrayList();
        this.f381615e = 1;
        this.f381611a = eVar;
        arrayList.add(Integer.valueOf(eVar.f381623b));
        a(eVar.f381627f);
        b bVar = eVar.f381627f;
        if (bVar != null) {
            this.f381614d += bVar.b();
        }
    }

    public void a(b bVar) {
        if (bVar == null) {
            return;
        }
        d dVar = d.TEXTURE;
        List list = this.f381613c;
        d dVar2 = bVar.f381608j;
        if (dVar2 == dVar) {
            for (a aVar : bVar.f381610l) {
                if (aVar != null) {
                    list.add(aVar.toString());
                }
            }
            return;
        }
        if (dVar2 == d.BUFFER) {
            list.add("MemoryInfo{target=" + bVar.f381599a + ", id=" + bVar.f381603e + ", eglContextNativeHandle='" + bVar.f381604f + "', usage=" + bVar.f381605g + ", size=" + bVar.b() + '}');
            return;
        }
        if (dVar2 == d.RENDER_BUFFERS) {
            list.add("MemoryInfo{target=" + bVar.f381599a + ", id=" + bVar.f381603e + ", eglContextNativeHandle='" + bVar.f381604f + "', internalFormat=" + bVar.f381600b + ", width=" + bVar.f381601c + ", height=" + bVar.f381602d + ", size=" + bVar.b() + '}');
        }
    }
}
