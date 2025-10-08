package kk5;

import java.util.Collection;
import java.util.List;

/* loaded from: classes14.dex */
public abstract class l extends r {

    /* renamed from: b, reason: collision with root package name */
    public final jk5.x f291179b;

    public l(jk5.c0 storageManager) {
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        jk5.u uVar = (jk5.u) storageManager;
        this.f291179b = new jk5.f(uVar, uVar, new i(this), j.f291168d, new k(this));
    }

    public abstract Collection c();

    public abstract o0 d();

    public abstract ti5.c2 e();

    @Override // kk5.c2
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public List a() {
        return ((h) ((jk5.p) this.f291179b).invoke()).f291159b;
    }

    public List g(List supertypes) {
        kotlin.jvm.internal.o.g(supertypes, "supertypes");
        return supertypes;
    }
}
