package q43;

import com.tencent.mm.graphics.MMBitmapFactory$Options;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public interface i {
    void a(f fVar, h hVar);

    default void b(f param, MMBitmapFactory$Options options) {
        o.g(param, "param");
        o.g(options, "options");
    }
}
