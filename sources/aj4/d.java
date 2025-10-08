package aj4;

import com.tencent.mm.network.h2;
import com.tencent.mm.network.y2;
import java.io.IOException;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public abstract class d {
    public static final void a(String url, String savedPath, a listener) throws IOException {
        o.g(url, "url");
        o.g(savedPath, "savedPath");
        o.g(listener, "listener");
        y2.a(new h2(url, 0), null, new c(savedPath, listener));
    }
}
