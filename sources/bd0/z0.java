package bd0;

import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.StringCodec;

/* loaded from: classes12.dex */
public final class z0 {

    /* renamed from: f, reason: collision with root package name */
    public static final y0 f14452f = new y0(null);

    /* renamed from: a, reason: collision with root package name */
    public final String f14453a;

    /* renamed from: b, reason: collision with root package name */
    public final FlutterEngine f14454b;

    /* renamed from: c, reason: collision with root package name */
    public long f14455c;

    /* renamed from: d, reason: collision with root package name */
    public long f14456d;

    /* renamed from: e, reason: collision with root package name */
    public String f14457e;

    public z0(String engineKey, FlutterEngine engine) {
        kotlin.jvm.internal.o.g(engineKey, "engineKey");
        kotlin.jvm.internal.o.g(engine, "engine");
        this.f14453a = engineKey;
        this.f14454b = engine;
        DartExecutor dartExecutor = engine.getDartExecutor();
        kotlin.jvm.internal.o.f(dartExecutor, "getDartExecutor(...)");
        new BasicMessageChannel(dartExecutor, "mmflutter/app_foreground_state", StringCodec.INSTANCE);
    }
}
