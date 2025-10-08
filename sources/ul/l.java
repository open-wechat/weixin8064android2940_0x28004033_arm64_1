package ul;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.d0;

/* loaded from: classes6.dex */
public final class l implements m {

    /* renamed from: d, reason: collision with root package name */
    public int f373961d;

    /* renamed from: e, reason: collision with root package name */
    public float f373962e;

    /* renamed from: f, reason: collision with root package name */
    public final List f373963f;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f373964g;

    public l() {
        yd0.c cVar = yd0.c.f434831a;
        List list = yd0.c.f434832b;
        ArrayList arrayList = new ArrayList(d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new gf0.g(((yd0.a) it.next()).f434826a));
        }
        this.f373963f = arrayList;
    }

    @Override // ul.m
    public void F(boolean z16) {
        this.f373961d = 0;
        this.f373962e = 0.0f;
    }

    @Override // ul.m
    public void I(boolean z16) {
    }

    @Override // ul.m
    public int T(boolean z16) {
        return 0;
    }

    @Override // ul.m
    public void V(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        Bitmap bitmap = this.f373964g;
        if (bitmap != null) {
            ((gf0.g) ((ArrayList) this.f373963f).get(this.f373961d)).a(canvas, bitmap, this.f373962e);
        }
    }

    @Override // ul.m
    public /* bridge */ /* synthetic */ void add(Object obj) {
    }

    @Override // ul.m
    public void clear() {
    }

    public Object clone() {
        return new Object();
    }

    @Override // ul.m
    public void n(Canvas canvas, boolean z16) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        Bitmap bitmap = this.f373964g;
        if (bitmap != null) {
            ((gf0.g) ((ArrayList) this.f373963f).get(this.f373961d)).a(canvas, bitmap, this.f373962e);
        }
    }

    @Override // ul.m
    public void onCreate() {
    }

    @Override // ul.m
    public void onDestroy() {
    }

    @Override // ul.m
    public Object pop() {
        return new gf0.g(1);
    }

    @Override // ul.m
    public void z0() {
    }
}
