package bd0;

import io.flutter.Log;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.StringCodec;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class n0 {

    /* renamed from: c, reason: collision with root package name */
    public static final l0 f14352c = new l0(null);

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f14353d = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final BasicMessageChannel f14354a;

    /* renamed from: b, reason: collision with root package name */
    public String f14355b;

    public n0(DartExecutor dartExecutor) {
        kotlin.jvm.internal.o.g(dartExecutor, "dartExecutor");
        this.f14355b = "";
        this.f14354a = new BasicMessageChannel(dartExecutor, "mmflutter/hybrid_nav_page_state", StringCodec.INSTANCE);
    }

    public final void a(String str) {
        Log.i("MicroMsg.HybridNavPageStateChannel", "onMessage " + str + ' ' + this.f14355b);
        this.f14354a.send(str);
    }
}
