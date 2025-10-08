package a21;

import android.graphics.Paint;
import zc1.z;

/* loaded from: classes8.dex */
public class c extends a {

    /* renamed from: b, reason: collision with root package name */
    public static final c f795b = new c();

    @Override // a21.a
    public b21.b b() {
        b21.b bVar = new b21.b();
        bVar.setStyle(Paint.Style.STROKE);
        bVar.setAntiAlias(true);
        bVar.setStrokeWidth(z.c(1));
        return bVar;
    }

    public void c(b21.b bVar) {
        bVar.reset();
        bVar.reset();
        bVar.c();
        bVar.setStyle(Paint.Style.STROKE);
        bVar.setAntiAlias(true);
        bVar.setStrokeWidth(z.c(1));
        this.f793a.b(bVar);
    }
}
