package rq2;

import com.tencent.mm.plugin.FlutterScreenshotCallbackPlugin;
import dz0.ba;
import dz0.ea;
import dz0.h9;
import dz0.ia;
import dz0.ja;
import dz0.ka;
import dz0.la;
import io.flutter.embedding.engine.plugins.PluginRegistry;
import io.flutter.plugins.connectivity.patched.PatchedConnectivityPlugin;
import io.flutter.plugins.flutter.keyboard.patched.PatchedFlutterKeyboardVisibilityPlugin;
import io.flutter.plugins.pathprovider.PathProviderPlugin;

/* loaded from: classes12.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public static final p f348601a = new p();

    public final void a(PluginRegistry plugins) {
        kotlin.jvm.internal.o.g(plugins, "plugins");
        plugins.add(new PathProviderPlugin());
        plugins.add(new PatchedConnectivityPlugin());
        plugins.add(new PatchedFlutterKeyboardVisibilityPlugin());
        plugins.add(new ba());
        plugins.add(new cd0.c());
        plugins.add(new zq2.a());
        plugins.add(new h9());
        plugins.add(new ia());
        plugins.add(new bh5.a());
        plugins.add(new ah5.a());
        plugins.add(new la());
        plugins.add(new ka());
        plugins.add(new ea());
        plugins.add(new FlutterScreenshotCallbackPlugin());
        plugins.add(new re0.a());
        plugins.add(new ja());
        plugins.add(new nd0.k());
        plugins.add(new dd0.d());
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
    }
}
