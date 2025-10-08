package fd;

import com.tencent.mapsdk.internal.rv;
import java.io.InputStream;

/* loaded from: classes6.dex */
public abstract class x {
    public abstract void a();

    public w b(String str) {
        InputStream inputStreamA = ((b) this).f227816a.f227826b.z().a(str);
        if (inputStreamA == null) {
            return null;
        }
        return new w(this, mt4.g.c(str), rv.f32703b, inputStreamA);
    }
}
