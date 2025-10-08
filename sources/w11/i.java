package w11;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import java.util.Stack;
import nt0.h2;
import zc1.z;

/* loaded from: classes8.dex */
public class i implements a {

    /* renamed from: a */
    public b21.b f388312a;

    /* renamed from: b */
    public b21.b f388313b;

    /* renamed from: c */
    public final Stack f388314c;

    /* renamed from: d */
    public final Stack f388315d;

    /* renamed from: e */
    public final Paint f388316e;

    /* renamed from: f */
    public k f388317f;

    /* renamed from: g */
    public final a f388318g;

    /* renamed from: h */
    public com.tencent.mm.plugin.appbrand.jsapi.l f388319h;

    /* renamed from: i */
    public boolean f388320i;

    public i(a aVar) {
        Paint paint = new Paint();
        this.f388316e = paint;
        new h2(null);
        this.f388320i = true;
        this.f388318g = aVar;
        this.f388312a = a21.c.f795b.a();
        this.f388313b = this.f388320i ? a21.b.f794b.a() : new b21.b();
        this.f388312a.setStyle(Paint.Style.STROKE);
        this.f388313b.setStyle(Paint.Style.FILL);
        this.f388312a.setAntiAlias(true);
        this.f388313b.setAntiAlias(true);
        this.f388312a.setStrokeWidth(z.c(1));
        this.f388313b.setStrokeWidth(z.c(1));
        this.f388314c = new Stack();
        this.f388315d = new Stack();
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public void a() {
        this.f388314c.clear();
        this.f388315d.clear();
        this.f388312a.reset();
        this.f388313b.reset();
        this.f388312a.setStyle(Paint.Style.STROKE);
        this.f388313b.setStyle(Paint.Style.FILL);
        this.f388312a.setAntiAlias(true);
        this.f388313b.setAntiAlias(true);
        this.f388312a.setStrokeWidth(z.c(1));
        this.f388313b.setStrokeWidth(z.c(1));
    }

    @Override // w11.a
    public void invalidate() {
        this.f388318g.invalidate();
    }
}
