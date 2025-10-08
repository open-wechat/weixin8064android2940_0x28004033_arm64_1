package ra;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.inject.Provider;

/* loaded from: classes11.dex */
public final class f implements Provider {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f343669c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f343670a = f343669c;

    /* renamed from: b, reason: collision with root package name */
    public volatile Provider f343671b;

    public f(final ComponentFactory componentFactory, final ComponentContainer componentContainer) {
        this.f343671b = new Provider(componentFactory, componentContainer) { // from class: ra.g

            /* renamed from: a, reason: collision with root package name */
            public final ComponentFactory f343672a;

            /* renamed from: b, reason: collision with root package name */
            public final ComponentContainer f343673b;

            {
                this.f343672a = componentFactory;
                this.f343673b = componentContainer;
            }

            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return this.f343672a.create(this.f343673b);
            }
        };
    }

    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        Object obj = this.f343670a;
        Object obj2 = f343669c;
        if (obj == obj2) {
            synchronized (this) {
                obj = this.f343670a;
                if (obj == obj2) {
                    obj = this.f343671b.get();
                    this.f343670a = obj;
                    this.f343671b = null;
                }
            }
        }
        return obj;
    }
}
