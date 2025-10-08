package vo;

import android.content.Context;
import android.text.TextPaint;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public class d {

    /* renamed from: j */
    public static i f385226j;

    /* renamed from: k */
    public static uo.d f385227k;

    /* renamed from: l */
    public static final TextPaint f385228l = new TextPaint();

    /* renamed from: m */
    public static final Map f385229m = new HashMap();

    /* renamed from: a */
    public final xo.g f385230a;

    /* renamed from: c */
    public final g f385232c;

    /* renamed from: d */
    public final f f385233d;

    /* renamed from: e */
    public final e f385234e;

    /* renamed from: f */
    public List f385235f;

    /* renamed from: h */
    public final a f385237h;

    /* renamed from: i */
    public final String f385238i;

    /* renamed from: b */
    public final SparseArray f385231b = new SparseArray();

    /* renamed from: g */
    public final wo.g f385236g = new wo.g();

    public d(c cVar, b bVar) {
        this.f385238i = "";
        cVar.getClass();
        g gVar = cVar.f385220a;
        this.f385232c = gVar;
        this.f385233d = cVar.f385221b;
        this.f385234e = cVar.f385223d;
        this.f385237h = cVar.f385225f;
        this.f385238i = cVar.f385224e;
        this.f385230a = new xo.g();
        ArrayList arrayList = new ArrayList();
        this.f385235f = arrayList;
        arrayList.addAll(cVar.f385222c);
        if (gVar == null) {
            throw new IllegalArgumentException("Danmaku module need an IDanmakuPlayTimeSupplier or is live setter for computing timeline");
        }
    }

    public static Context a() {
        Context context = to.c.f366055a;
        if (context != null) {
            return context;
        }
        throw new RuntimeException("Danmaku not init, please call DanmakuConfig.init()");
    }

    public static i d() {
        if (f385226j == null) {
            synchronized (d.class) {
                i iVar = f385226j;
            }
        }
        if (f385226j == null) {
            f385226j = new i();
        }
        return f385226j;
    }

    public wo.a b(uo.a aVar) {
        wo.a aVar2;
        Iterator it = ((ArrayList) this.f385235f).iterator();
        while (true) {
            if (!it.hasNext()) {
                aVar2 = null;
                break;
            }
            aVar2 = (wo.a) it.next();
            if (aVar2.a(aVar)) {
                break;
            }
        }
        return aVar2 == null ? this.f385236g : aVar2;
    }

    public h c(int i16) {
        h hVar = (h) this.f385231b.get(i16);
        if (hVar == null) {
            synchronized (d.class) {
                hVar = (h) this.f385231b.get(i16);
            }
        }
        if (hVar != null) {
            return hVar;
        }
        if (f385227k == null) {
            synchronized (d.class) {
                if (f385227k == null) {
                    f385227k = new uo.d();
                }
            }
        }
        return f385227k;
    }
}
