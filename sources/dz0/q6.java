package dz0;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class q6 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f217338a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f217339b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f217340c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f217341d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f217342e;

    public q6(kotlin.jvm.internal.c0 c0Var, Object obj, long j16, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.c0 c0Var2) {
        this.f217338a = c0Var;
        this.f217339b = obj;
        this.f217340c = j16;
        this.f217341d = h0Var;
        this.f217342e = c0Var2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        if ((i16 == 0 && fVar.f66521b == 0) || j42.o.b(i16, fVar.f66521b)) {
            FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            if (finderObject != null) {
                kotlin.jvm.internal.h0 h0Var = this.f217341d;
                cl2.k.f24702a.n(FinderItem.Companion.a(finderObject, 1), cl2.j.f24700l);
                h0Var.f292782d = finderObject;
            }
        } else {
            int i17 = fVar.f66521b;
            if (i17 == -4011 || i17 == -4033 || i17 == -4036) {
                this.f217338a.f292771d = true;
            }
        }
        Object obj2 = this.f217339b;
        kotlin.jvm.internal.c0 c0Var = this.f217342e;
        synchronized (obj2) {
            c0Var.f292771d = true;
            obj2.notify();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "tryGetFinderObject " + this.f217340c + ", finish", null);
        return oh5.f0.f319900a;
    }
}
