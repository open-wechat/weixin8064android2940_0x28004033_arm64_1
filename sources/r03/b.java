package r03;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class b extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String cmd, JSONObject jsonObject) {
        super(cmd, jsonObject);
        kotlin.jvm.internal.o.g(cmd, "cmd");
        kotlin.jvm.internal.o.g(jsonObject, "jsonObject");
    }

    @Override // r03.a
    public void a(CountDownLatch latch) {
        kotlin.jvm.internal.o.g(latch, "latch");
        m2.j(this.f341288b, "begin " + this.f341287a, null);
        latch.countDown();
    }
}
