package qe0;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class z {

    /* renamed from: i, reason: collision with root package name */
    public int f335996i;

    /* renamed from: j, reason: collision with root package name */
    public int f335997j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f335998k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f335999l;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f335988a = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f335989b = new LinkedList();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f335990c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f335991d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f335992e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f335993f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f335994g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f335995h = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public int f336000m = (int) a3.f181964e.getDimension(R.dimen.afi);

    public final String a(h brushType, gf0.d doodleItem) {
        kotlin.jvm.internal.o.g(brushType, "brushType");
        kotlin.jvm.internal.o.g(doodleItem, "doodleItem");
        String str = "BRUSH_" + System.currentTimeMillis();
        m2.j("MicroMsg.ImproveEditPhotoDataModel", "addBrushData >> type: " + brushType + ", editId: " + str, null);
        LinkedList linkedList = this.f335988a;
        l lVar = l.f335902d;
        linkedList.add(new k(lVar, str));
        this.f335991d.put(str, new c(lVar, brushType, doodleItem, null, 8, null));
        return str;
    }

    public final String b(z0 mosaicType, gf0.k mosaicItem) {
        kotlin.jvm.internal.o.g(mosaicType, "mosaicType");
        kotlin.jvm.internal.o.g(mosaicItem, "mosaicItem");
        String str = "MOSAIC_" + System.currentTimeMillis();
        m2.j("MicroMsg.ImproveEditPhotoDataModel", "addMosaicData >> type: " + mosaicType + ", mosaicItem: " + mosaicItem, null);
        LinkedList linkedList = this.f335988a;
        l lVar = l.f335903e;
        linkedList.add(new k(lVar, str));
        this.f335992e.put(str, new w0(lVar, mosaicType, mosaicItem, null, 8, null));
        return str;
    }

    public final c c(String editId) {
        kotlin.jvm.internal.o.g(editId, "editId");
        return (c) this.f335991d.get(editId);
    }

    public final d d() {
        LinkedList linkedList = this.f335995h;
        if (linkedList.isEmpty()) {
            return null;
        }
        return (d) this.f335990c.get(linkedList.getLast());
    }

    public final m e(String editId) {
        kotlin.jvm.internal.o.g(editId, "editId");
        return (m) this.f335994g.get(editId);
    }

    public final w0 f(String editId) {
        kotlin.jvm.internal.o.g(editId, "editId");
        return (w0) this.f335992e.get(editId);
    }

    public final a1 g(String editId) {
        kotlin.jvm.internal.o.g(editId, "editId");
        return (a1) this.f335993f.get(editId);
    }

    public final n h(String editId) {
        kotlin.jvm.internal.o.g(editId, "editId");
        if (wk5.n0.y(editId, "EMOJI", false)) {
            return e(editId);
        }
        if (wk5.n0.y(editId, "TEXT", false)) {
            return g(editId);
        }
        return null;
    }

    public final String i(p handleType, gf0.p textItem, String str) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(handleType, "handleType");
        kotlin.jvm.internal.o.g(textItem, "textItem");
        String str2 = ((k) this.f335988a.getLast()).f335897b;
        a1 a1Var = (a1) this.f335993f.get(str2);
        m2.j("MicroMsg.ImproveEditPhotoDataModel", "updateLastTextData " + handleType + ' ' + str2, null);
        if (a1Var != null) {
            m2.j("MicroMsg.ImproveEditPhotoDataModel", "updateLastTextData " + str2, null);
            a1Var.f335832c = handleType;
            a1Var.f335837h = textItem;
            textItem.f237931x = str2;
            a1Var.f335838i = str;
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.ImproveEditPhotoDataModel", "when artist ready to update but state data is error " + str2, null);
        }
        return str2;
    }
}
