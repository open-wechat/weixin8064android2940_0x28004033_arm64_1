package j61;

import com.tencent.mm.plugin.appbrand.k6;

/* loaded from: classes.dex */
public final class w implements r11.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f277597d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f277598e;

    public w(k6 k6Var, di5.a aVar) {
        this.f277597d = k6Var;
        this.f277598e = aVar;
    }

    @Override // r11.f
    public void a(String appId, r11.b state) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(state, "state");
        if (r11.b.BACKGROUND == state) {
            this.f277597d.M.c(this);
            this.f277598e.invoke();
        }
    }
}
