package so3;

import oh5.f0;

/* loaded from: classes4.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qo3.q f357753d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.f f357754e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(qo3.q qVar, com.tencent.mm.protobuf.f fVar) {
        super(0);
        this.f357753d = qVar;
        this.f357754e = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        qo3.q qVar = this.f357753d;
        if (qVar != null) {
            qVar.a(0, false, null, this.f357754e);
        }
        return f0.f319900a;
    }
}
