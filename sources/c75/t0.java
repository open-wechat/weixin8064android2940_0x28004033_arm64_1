package c75;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;

/* loaded from: classes.dex */
public final class t0 {

    /* renamed from: a */
    public final Context f20437a;

    /* renamed from: b */
    public final Resources f20438b;

    /* renamed from: c */
    public q f20439c;

    /* renamed from: d */
    public int f20440d;

    /* renamed from: e */
    public int f20441e;

    /* renamed from: f */
    public int f20442f;

    /* renamed from: g */
    public final int[] f20443g;

    /* renamed from: h */
    public int f20444h;

    public t0(Context mContext) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        this.f20437a = mContext;
        Resources resources = mContext.getResources();
        kotlin.jvm.internal.o.f(resources, "getResources(...)");
        this.f20438b = resources;
        this.f20439c = q.f20423d;
        this.f20443g = new int[]{-1};
        this.f20441e = 0;
        this.f20442f = 0;
        this.f20440d = 0;
        this.f20444h = -1;
    }

    public final u0 a() {
        Paint paint = new Paint();
        paint.setColor(this.f20444h);
        return new u0(this.f20439c, this.f20443g, paint, this.f20440d, this.f20441e, this.f20442f);
    }

    public final t0 b(int i16) {
        Object obj = u3.j.f369215a;
        this.f20444h = u3.f.a(this.f20437a, i16);
        return this;
    }

    public final t0 c(int i16) {
        Object obj = u3.j.f369215a;
        this.f20443g[0] = u3.f.a(this.f20437a, i16);
        return this;
    }
}
