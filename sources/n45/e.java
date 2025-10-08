package n45;

import androidx.lifecycle.b0;
import androidx.lifecycle.f;
import androidx.lifecycle.m;
import androidx.lifecycle.o;
import androidx.lifecycle.y;
import n45.e;
import oh5.g;
import oh5.h;
import oh5.n;

/* loaded from: classes12.dex */
public final class e implements y {

    /* renamed from: d, reason: collision with root package name */
    public final o f308736d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f308737e;

    /* renamed from: f, reason: collision with root package name */
    public final b0 f308738f;

    /* renamed from: g, reason: collision with root package name */
    public final g f308739g;

    public e(o fragmentLifeCycle) {
        kotlin.jvm.internal.o.g(fragmentLifeCycle, "fragmentLifeCycle");
        this.f308736d = fragmentLifeCycle;
        this.f308737e = true;
        this.f308738f = new b0(this);
        this.f308739g = h.a(new b(this));
        fragmentLifeCycle.a(new f() { // from class: com.tencent.mm.ui.vas.fragment.VASFragmentLifeCycle$lifecycleObserver$1
            @Override // androidx.lifecycle.f, androidx.lifecycle.h
            public void onCreate(y owner) {
                kotlin.jvm.internal.o.g(owner, "owner");
                this.f197759d.f308738f.f(m.ON_CREATE);
            }

            @Override // androidx.lifecycle.f, androidx.lifecycle.h
            public void onDestroy(y owner) {
                kotlin.jvm.internal.o.g(owner, "owner");
                e eVar = this.f197759d;
                eVar.f308738f.f(m.ON_DESTROY);
                eVar.f308736d.c(this);
            }

            @Override // androidx.lifecycle.f, androidx.lifecycle.h
            public void onPause(y owner) {
                kotlin.jvm.internal.o.g(owner, "owner");
                this.f197759d.f308738f.f(m.ON_PAUSE);
            }

            @Override // androidx.lifecycle.f, androidx.lifecycle.h
            public void onResume(y owner) {
                kotlin.jvm.internal.o.g(owner, "owner");
                this.f197759d.f308738f.f(m.ON_RESUME);
            }

            @Override // androidx.lifecycle.f, androidx.lifecycle.h
            public void onStart(y owner) {
                kotlin.jvm.internal.o.g(owner, "owner");
                e eVar = this.f197759d;
                eVar.f308738f.f(m.ON_START);
                if (eVar.f308737e) {
                    ((n) eVar.f308739g).getValue();
                }
            }

            @Override // androidx.lifecycle.f, androidx.lifecycle.h
            public void onStop(y owner) {
                kotlin.jvm.internal.o.g(owner, "owner");
                this.f197759d.f308738f.f(m.ON_STOP);
            }
        });
    }

    @Override // androidx.lifecycle.y
    public o getLifecycle() {
        return this.f308738f;
    }
}
