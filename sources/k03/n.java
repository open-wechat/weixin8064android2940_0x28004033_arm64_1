package k03;

import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import kotlin.jvm.internal.c0;

/* loaded from: classes11.dex */
public final class n implements com.tencent.mm.plugin.lite.api.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f285418a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f285419b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f285420c;

    public n(c0 c0Var, MethodChannel.Result result, p pVar) {
        this.f285418a = c0Var;
        this.f285419b = result;
        this.f285420c = pVar;
    }

    @Override // com.tencent.mm.plugin.lite.api.g
    public void a(Map map) {
        c0 c0Var = this.f285418a;
        if (c0Var.f292771d) {
            return;
        }
        this.f285419b.success(map);
        c0Var.f292771d = true;
    }

    @Override // com.tencent.mm.plugin.lite.api.g
    public void b(Map map) {
        c0 c0Var = this.f285418a;
        if (c0Var.f292771d) {
            return;
        }
        this.f285419b.success(map);
        c0Var.f292771d = true;
    }

    @Override // com.tencent.mm.plugin.lite.api.g
    public void c(Map map) {
        c0 c0Var = this.f285418a;
        if (c0Var.f292771d) {
            return;
        }
        this.f285419b.success(map);
        c0Var.f292771d = true;
    }

    @Override // com.tencent.mm.plugin.lite.api.g
    public void d(Map map) {
        c0 c0Var = this.f285418a;
        if (c0Var.f292771d) {
            return;
        }
        this.f285419b.success(map);
        c0Var.f292771d = true;
    }

    @Override // com.tencent.mm.plugin.lite.api.g
    public void e(Map map) {
        MethodChannel methodChannel;
        if (map != null && map.containsKey("timeout") && (methodChannel = this.f285420c.f285428m) != null) {
            methodChannel.invokeMethod("recordTimeoutEvent", map);
        }
        c0 c0Var = this.f285418a;
        if (c0Var.f292771d) {
            return;
        }
        this.f285419b.success(map);
        c0Var.f292771d = true;
    }

    @Override // com.tencent.mm.plugin.lite.api.g
    public void f(Map map) {
    }
}
