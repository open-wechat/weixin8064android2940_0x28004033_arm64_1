package ei;

import android.app.Application;
import java.io.File;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes10.dex */
public final class h extends q implements di5.a {

    /* renamed from: d */
    public static final h f221370d = new h();

    public h() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        pg.d dVarD = pg.d.d();
        o.f(dVarD, "Matrix.with()");
        Application application = dVarD.f326958b;
        o.f(application, "Matrix.with().application");
        File cacheDir = application.getCacheDir();
        o.f(cacheDir, "Matrix.with().application.cacheDir");
        sb6.append(cacheDir.getAbsolutePath());
        sb6.append("/hprofs");
        return new File(sb6.toString());
    }
}
