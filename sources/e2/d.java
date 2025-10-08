package e2;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f217778a;

    /* renamed from: b, reason: collision with root package name */
    public final float f217779b;

    /* renamed from: c, reason: collision with root package name */
    public final float f217780c;

    /* renamed from: d, reason: collision with root package name */
    public final float f217781d;

    /* renamed from: e, reason: collision with root package name */
    public final float f217782e;

    /* renamed from: f, reason: collision with root package name */
    public final long f217783f;

    /* renamed from: g, reason: collision with root package name */
    public final int f217784g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f217785h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f217786i;

    /* renamed from: j, reason: collision with root package name */
    public final c f217787j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f217788k;

    public d(String str, float f16, float f17, float f18, float f19, long j16, int i16, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        long j17;
        String str2 = (i17 & 1) != 0 ? "" : str;
        if ((i17 & 32) != 0) {
            int i18 = a2.y.f778k;
            j17 = a2.y.f777j;
        } else {
            j17 = j16;
        }
        int i19 = (i17 & 64) != 0 ? 5 : i16;
        boolean z17 = (i17 & 128) != 0 ? false : z16;
        this.f217778a = str2;
        this.f217779b = f16;
        this.f217780c = f17;
        this.f217781d = f18;
        this.f217782e = f19;
        this.f217783f = j17;
        this.f217784g = i19;
        this.f217785h = z17;
        ArrayList arrayList = new ArrayList();
        this.f217786i = arrayList;
        c cVar = new c(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, null, 1023, null);
        this.f217787j = cVar;
        arrayList.add(cVar);
    }

    public final d a(String name, float f16, float f17, float f18, float f19, float f26, float f27, float f28, List clipPathData) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(clipPathData, "clipPathData");
        c();
        this.f217786i.add(new c(name, f16, f17, f18, f19, f26, f27, f28, clipPathData, null, 512, null));
        return this;
    }

    public final d b() {
        c();
        ArrayList arrayList = this.f217786i;
        c cVar = (c) arrayList.remove(arrayList.size() - 1);
        ((c) arrayList.get(arrayList.size() - 1)).f217771j.add(new o1(cVar.f217762a, cVar.f217763b, cVar.f217764c, cVar.f217765d, cVar.f217766e, cVar.f217767f, cVar.f217768g, cVar.f217769h, cVar.f217770i, cVar.f217771j));
        return this;
    }

    public final void c() {
        if (!(!this.f217788k)) {
            throw new IllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector".toString());
        }
    }
}
