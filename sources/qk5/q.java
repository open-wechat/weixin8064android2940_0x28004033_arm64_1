package qk5;

import java.util.Arrays;
import java.util.Collection;

/* loaded from: classes14.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final sj5.g f337832a;

    /* renamed from: b, reason: collision with root package name */
    public final wk5.t f337833b;

    /* renamed from: c, reason: collision with root package name */
    public final Collection f337834c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f337835d;

    /* renamed from: e, reason: collision with root package name */
    public final i[] f337836e;

    public q(sj5.g gVar, wk5.t tVar, Collection collection, di5.l lVar, i... iVarArr) {
        this.f337832a = gVar;
        this.f337833b = tVar;
        this.f337834c = collection;
        this.f337835d = lVar;
        this.f337836e = iVarArr;
    }

    public /* synthetic */ q(sj5.g gVar, i[] iVarArr, di5.l lVar, int i16, kotlin.jvm.internal.i iVar) {
        this(gVar, iVarArr, (i16 & 4) != 0 ? n.f337825d : lVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q(sj5.g name, i[] checks, di5.l additionalChecks) {
        this(name, (wk5.t) null, (Collection) null, additionalChecks, (i[]) Arrays.copyOf(checks, checks.length));
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(checks, "checks");
        kotlin.jvm.internal.o.g(additionalChecks, "additionalChecks");
    }

    public /* synthetic */ q(Collection collection, i[] iVarArr, di5.l lVar, int i16, kotlin.jvm.internal.i iVar) {
        this(collection, iVarArr, (i16 & 4) != 0 ? p.f337830d : lVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q(Collection nameList, i[] checks, di5.l additionalChecks) {
        this((sj5.g) null, (wk5.t) null, nameList, additionalChecks, (i[]) Arrays.copyOf(checks, checks.length));
        kotlin.jvm.internal.o.g(nameList, "nameList");
        kotlin.jvm.internal.o.g(checks, "checks");
        kotlin.jvm.internal.o.g(additionalChecks, "additionalChecks");
    }
}
