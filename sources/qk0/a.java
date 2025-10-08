package qk0;

import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ok0.s;
import ph5.p0;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f337747a;

    /* renamed from: b, reason: collision with root package name */
    public final d f337748b;

    /* renamed from: c, reason: collision with root package name */
    public final List f337749c;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f337750d;

    /* renamed from: e, reason: collision with root package name */
    public final s f337751e;

    /* renamed from: f, reason: collision with root package name */
    public final double f337752f;

    public a(String bizName, d dVar, List mbJsApiList, HashSet hashSet, s sVar, double d16) {
        o.g(bizName, "bizName");
        o.g(mbJsApiList, "mbJsApiList");
        this.f337747a = bizName;
        this.f337748b = dVar;
        this.f337749c = mbJsApiList;
        this.f337750d = hashSet;
        this.f337751e = sVar;
        this.f337752f = d16;
    }

    public /* synthetic */ a(String str, d dVar, List list, HashSet hashSet, s sVar, double d16, int i16, i iVar) {
        this(str, (i16 & 2) != 0 ? null : dVar, (i16 & 4) != 0 ? p0.f327427d : list, (i16 & 8) != 0 ? null : hashSet, (i16 & 16) == 0 ? sVar : null, (i16 & 32) != 0 ? 0.0d : d16);
    }
}
