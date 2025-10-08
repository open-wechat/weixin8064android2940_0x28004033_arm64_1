package u6;

import kotlin.jvm.internal.o;
import pl5.a1;

/* loaded from: classes14.dex */
public final class b extends RuntimeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a1 response) {
        super("HTTP " + response.f328432f + ": " + ((Object) response.f328433g));
        o.g(response, "response");
    }
}
