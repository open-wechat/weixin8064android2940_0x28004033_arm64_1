package ur0;

import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public abstract class b {
    public static final void a(f proto, String json) {
        o.g(proto, "proto");
        o.g(json, "json");
        if (x8.K0(json)) {
            return;
        }
        proto.fromJson(json);
    }
}
