package rg;

import java.util.List;

/* loaded from: classes11.dex */
public final class q2 {

    /* renamed from: a, reason: collision with root package name */
    public final String f345374a;

    /* renamed from: b, reason: collision with root package name */
    public final List f345375b;

    /* renamed from: c, reason: collision with root package name */
    public final List f345376c;

    /* renamed from: d, reason: collision with root package name */
    public final List f345377d;

    public q2(String name, List groupByNativeCreateMsg, List groupByJavaCreateMsg, List groupByThreadName) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(groupByNativeCreateMsg, "groupByNativeCreateMsg");
        kotlin.jvm.internal.o.g(groupByJavaCreateMsg, "groupByJavaCreateMsg");
        kotlin.jvm.internal.o.g(groupByThreadName, "groupByThreadName");
        this.f345374a = name;
        this.f345375b = groupByNativeCreateMsg;
        this.f345376c = groupByJavaCreateMsg;
        this.f345377d = groupByThreadName;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ q2(String str, List list, List list2, List list3, int i16, kotlin.jvm.internal.i iVar) {
        int i17 = i16 & 2;
        ph5.p0 p0Var = ph5.p0.f327427d;
        this(str, i17 != 0 ? p0Var : list, (i16 & 4) != 0 ? p0Var : list2, (i16 & 8) != 0 ? p0Var : list3);
    }
}
