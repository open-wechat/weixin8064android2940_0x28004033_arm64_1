package hw2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class v implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f265440a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dw2.v f265441b;

    public v(String str, dw2.v vVar) {
        this.f265440a = str;
        this.f265441b = vVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66521b;
        dw2.v vVar = this.f265441b;
        if (i16 == 0 && fVar.f66520a == 0) {
            ew2.e eVar = (ew2.e) fVar.f66523d;
            vVar.a(eVar.f224374e, kotlin.jvm.internal.o.b(this.f265440a, eVar.f224373d.f224360d) ? ((ew2.e) fVar.f66523d).f224373d.f224361e : false);
        } else {
            m2.e("GameLife.ContactService", "isBlackListAssociateWithWAGame errCode:%d,errType:%d", Integer.valueOf(i16), Integer.valueOf(fVar.f66520a));
            vVar.a(false, false);
        }
        return oh5.f0.f319900a;
    }
}
