package lg;

import android.graphics.Bitmap;
import com.github.henryye.nativeiv.bitmap.IBitmap;
import j7.t2;
import java.io.InputStream;

/* loaded from: classes8.dex */
public final class b implements v7.b {

    /* renamed from: a */
    public final /* synthetic */ t2 f298065a;

    /* renamed from: b */
    public final /* synthetic */ c f298066b;

    public b(t2 t2Var, c cVar) {
        this.f298065a = t2Var;
        this.f298066b = cVar;
    }

    @Override // v7.b
    public boolean a(InputStream inputStream, Bitmap.Config config, v7.c cVar) {
        return true;
    }

    @Override // v7.b
    public IBitmap b() {
        return new a(this.f298065a, this.f298066b);
    }

    @Override // v7.b
    public void destroy() {
    }
}
