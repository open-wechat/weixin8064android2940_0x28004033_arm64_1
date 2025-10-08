package dz0;

import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.EventChannel;
import java.util.HashSet;

/* loaded from: classes9.dex */
public final class l9 implements FlutterPlugin {

    /* renamed from: d, reason: collision with root package name */
    public EventChannel f217265d;

    /* renamed from: e, reason: collision with root package name */
    public final k9 f217266e = new k9();

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        EventChannel eventChannel = new EventChannel(binding.getBinaryMessenger(), "com.tencent.mm.account/avatar_changed");
        eventChannel.setStreamHandler(this.f217266e);
        this.f217265d = eventChannel;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        k9 k9Var = this.f217266e;
        if (k9Var.f217254d != null) {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            ((HashSet) com.tencent.mm.modelavatar.b1.aa().f66425i).remove(k9Var);
            k9Var.f217254d = null;
        }
        EventChannel eventChannel = this.f217265d;
        if (eventChannel != null) {
            eventChannel.setStreamHandler(null);
        }
    }
}
