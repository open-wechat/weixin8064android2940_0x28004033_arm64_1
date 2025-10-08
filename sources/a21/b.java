package a21;

import android.graphics.Paint;
import zc1.z;

/* loaded from: classes8.dex */
public class b extends a {

    /* renamed from: b, reason: collision with root package name */
    public static final b f794b = new b();

    @Override // a21.a
    public b21.b b() {
        b21.b bVar = new b21.b();
        bVar.setStyle(Paint.Style.FILL);
        bVar.setAntiAlias(true);
        bVar.setStrokeWidth(z.c(1));
        return bVar;
    }

    public void c(b21.b bVar) {
        bVar.reset();
        bVar.reset();
        bVar.c();
        bVar.setStyle(Paint.Style.FILL);
        bVar.setAntiAlias(true);
        bVar.setStrokeWidth(z.c(1));
        this.f793a.b(bVar);
    }
}
