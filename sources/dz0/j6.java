package dz0;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class j6 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f217229a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f217230b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f217231c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f217232d;

    public j6(Object obj, long j16, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.c0 c0Var) {
        this.f217229a = obj;
        this.f217230b = j16;
        this.f217231c = h0Var;
        this.f217232d = c0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        FinderObject finderObject;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        if (((i16 == 0 && fVar.f66521b == 0) || j42.o.b(i16, fVar.f66521b)) && (finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2)) != null) {
            kotlin.jvm.internal.h0 h0Var = this.f217231c;
            FinderItem finderItemA = FinderItem.Companion.a(finderObject, 1);
            cl2.k.f24702a.n(finderItemA, cl2.j.f24700l);
            h0Var.f292782d = finderItemA;
        }
        Object obj2 = this.f217229a;
        kotlin.jvm.internal.c0 c0Var = this.f217232d;
        synchronized (obj2) {
            c0Var.f292771d = true;
            obj2.notify();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "requestFinderObject " + this.f217230b + ", finish", null);
        return oh5.f0.f319900a;
    }
}
