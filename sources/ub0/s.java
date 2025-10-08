package ub0;

import androidx.lifecycle.c1;
import androidx.lifecycle.j1;
import com.tencent.mm.sdk.event.IListener;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class s extends ug0.g {

    /* renamed from: f, reason: collision with root package name */
    public IListener f371796f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f371797g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(ug0.o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
        this.f371797g = new HashMap();
    }

    public static final s I3(ug0.o hostService) {
        kotlin.jvm.internal.o.g(hostService, "hostService");
        if (!ug0.g.class.isAssignableFrom(s.class)) {
            throw new IllegalArgumentException(hostService.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        c1 c1VarA = new j1(hostService.getViewModel(), new ug0.e(hostService)).a(s.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (s) ((ug0.g) c1VarA);
    }

    @Override // ug0.g
    public void G3() {
        IListener iListener = this.f371796f;
        if (iListener != null) {
            iListener.dead();
        }
        this.f371796f = null;
    }
}
