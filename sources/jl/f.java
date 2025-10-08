package jl;

import android.content.Context;
import com.tencent.mm.plugin.messenger.foundation.u1;
import java.util.HashMap;
import oh5.n;
import r53.i3;
import rg0.j1;
import s53.z;
import ug0.o;

/* loaded from: classes7.dex */
public final class f extends ug0.g {

    /* renamed from: i */
    public static final a f280836i = new a(null);

    /* renamed from: f */
    public final oh5.g f280837f;

    /* renamed from: g */
    public final oh5.g f280838g;

    /* renamed from: h */
    public final z f280839h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
        this.f280837f = oh5.h.a(b.f280830d);
        this.f280838g = oh5.h.a(e.f280835d);
        this.f280839h = new c(this);
    }

    @Override // ug0.g
    public void D3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        ((u1) ((i3) j1.s(i3.class))).Ka().s0(this.f280839h, null);
    }

    @Override // ug0.g
    public void G3() {
        ((u1) ((i3) j1.s(i3.class))).Ka().cb(this.f280839h);
    }

    public final HashMap I3() {
        return (HashMap) ((n) this.f280837f).getValue();
    }
}
