package th1;

import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ v f364534d;

    /* renamed from: e */
    public final /* synthetic */ z f364535e;

    /* renamed from: f */
    public final /* synthetic */ int f364536f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar, z zVar, int i16) {
        super(0);
        this.f364534d = vVar;
        this.f364535e = zVar;
        this.f364536f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        v vVar = this.f364534d;
        yg1.h hVar = vVar.f364544n;
        if (hVar == null) {
            kotlin.jvm.internal.o.o("getContactHelper");
            throw null;
        }
        z zVar = this.f364535e;
        if (!hVar.c(zVar.f364565a)) {
            WeakReference weakReference = new WeakReference(vVar);
            yg1.h hVar2 = vVar.f364544n;
            if (hVar2 == null) {
                kotlin.jvm.internal.o.o("getContactHelper");
                throw null;
            }
            hVar2.b(zVar.f364565a, new s(weakReference, zVar, this.f364536f));
        }
        return oh5.f0.f319900a;
    }
}
