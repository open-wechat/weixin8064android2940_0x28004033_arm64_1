package u75;

import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;

/* loaded from: classes10.dex */
public final class j5 implements com.tencent.mm.plugin.voipmp.platform.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ActivityPluginBinding f371023a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o6 f371024b;

    public j5(ActivityPluginBinding activityPluginBinding, o6 o6Var) {
        this.f371023a = activityPluginBinding;
        this.f371024b = o6Var;
    }

    @Override // com.tencent.mm.plugin.voipmp.platform.d
    public final void complete(boolean z16) {
        if (!z16) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new i5(this.f371023a, this.f371024b, null), 3, null);
        }
        j85.h.f278564a.c();
    }
}
