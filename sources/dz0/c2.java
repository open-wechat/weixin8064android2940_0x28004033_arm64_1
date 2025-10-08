package dz0;

/* loaded from: classes.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final c2 f217097d = new c2();

    public c2() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        StringBuilder sb6 = new StringBuilder("tryDoCgiGetDiagnosis errType=");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66520a) : null);
        sb6.append(", errCode:");
        sb6.append(fVar != null ? Integer.valueOf(fVar.f66521b) : null);
        sb6.append(", errMsg:");
        sb6.append(fVar != null ? fVar.f66522c : null);
        com.tencent.mm.sdk.platformtools.m2.e("FinderCommonService", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
