package com.google.firebase.components;

import com.google.firebase.components.ComponentContainer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import ra.c;

/* loaded from: classes11.dex */
public final class Component<T> {

    /* renamed from: a, reason: collision with root package name */
    public final Set f26272a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f26273b;

    /* renamed from: c, reason: collision with root package name */
    public final int f26274c;

    /* renamed from: d, reason: collision with root package name */
    public final ComponentFactory f26275d;

    public static class Builder<T> {

        /* renamed from: a, reason: collision with root package name */
        public final Set f26276a;

        /* renamed from: b, reason: collision with root package name */
        public final Set f26277b;

        /* renamed from: c, reason: collision with root package name */
        public int f26278c;

        /* renamed from: d, reason: collision with root package name */
        public ComponentFactory f26279d;

        public Builder(Class cls, Class[] clsArr, c cVar) {
            HashSet hashSet = new HashSet();
            this.f26276a = hashSet;
            this.f26277b = new HashSet();
            this.f26278c = 0;
            if (cls == null) {
                throw new NullPointerException("Null interface");
            }
            hashSet.add(cls);
            for (Class cls2 : clsArr) {
                if (cls2 == null) {
                    throw new NullPointerException("Null interface");
                }
            }
            Collections.addAll(this.f26276a, clsArr);
        }

        public Builder<T> add(Dependency dependency) {
            if (dependency == null) {
                throw new NullPointerException("Null dependency");
            }
            if (!(!((HashSet) this.f26276a).contains(dependency.f26280a))) {
                throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
            }
            ((HashSet) this.f26277b).add(dependency);
            return this;
        }

        public Builder<T> alwaysEager() {
            if (!(this.f26278c == 0)) {
                throw new IllegalStateException("Instantiation type has already been set.");
            }
            this.f26278c = 1;
            return this;
        }

        public Component<T> build() {
            if (this.f26279d != null) {
                return new Component<>(new HashSet(this.f26276a), new HashSet(this.f26277b), this.f26278c, this.f26279d, null);
            }
            throw new IllegalStateException("Missing required property: factory.");
        }

        public Builder<T> factory(ComponentFactory<T> componentFactory) {
            if (componentFactory == null) {
                throw new NullPointerException("Null factory");
            }
            this.f26279d = componentFactory;
            return this;
        }
    }

    public Component(Set set, Set set2, int i16, ComponentFactory componentFactory, c cVar) {
        this.f26272a = Collections.unmodifiableSet(set);
        this.f26273b = Collections.unmodifiableSet(set2);
        this.f26274c = i16;
        this.f26275d = componentFactory;
    }

    public static <T> Builder<T> builder(Class<T> cls) {
        return new Builder<>(cls, new Class[0], null);
    }

    public static <T> Component<T> of(Class<T> cls, final T t16) {
        return builder(cls).factory(new ComponentFactory(t16) { // from class: ra.b

            /* renamed from: a, reason: collision with root package name */
            public final Object f343663a;

            {
                this.f343663a = t16;
            }

            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return this.f343663a;
            }
        }).build();
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.f26272a.toArray()) + ">{" + this.f26274c + ", deps=" + Arrays.toString(this.f26273b.toArray()) + "}";
    }
}
