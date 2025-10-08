package u75;

import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;

/* loaded from: classes10.dex */
public final class k5 implements com.tencent.mm.plugin.voipmp.platform.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f371034a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityPluginBinding f371035b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o6 f371036c;

    public k5(boolean z16, ActivityPluginBinding activityPluginBinding, o6 o6Var) {
        this.f371034a = z16;
        this.f371035b = activityPluginBinding;
        this.f371036c = o6Var;
    }

    @Override // com.tencent.mm.plugin.voipmp.platform.d
    public final void complete(boolean z16) {
        o6 o6Var = this.f371036c;
        ActivityPluginBinding activityPluginBinding = this.f371035b;
        if (!z16) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new f5(activityPluginBinding, o6Var, null), 3, null);
            j85.h.f278564a.c();
        } else if (this.f371034a) {
            com.tencent.mm.plugin.voipmp.platform.e.f167270b.a(de4.x.VoIPMPSystemAuthRequestTypeCamera, new j5(activityPluginBinding, o6Var));
        } else {
            j85.h.f278564a.c();
        }
    }
}
