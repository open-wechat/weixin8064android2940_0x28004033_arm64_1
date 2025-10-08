package qb2;

import wq4.cu1;
import wq4.fu1;
import wq4.ms0;

/* loaded from: classes3.dex */
public final class j2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f334498d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f334499e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.q f334500f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ fu1 f334501g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f334502h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ms0 f334503i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ e4 f334504m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(int i16, int i17, di5.q qVar, fu1 fu1Var, String str, ms0 ms0Var, e4 e4Var) {
        super(0);
        this.f334498d = i16;
        this.f334499e = i17;
        this.f334500f = qVar;
        this.f334501g = fu1Var;
        this.f334502h = str;
        this.f334503i = ms0Var;
        this.f334504m = e4Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f334498d;
        fu1 fu1Var = this.f334501g;
        di5.q qVar = this.f334500f;
        if (i16 == 0 && this.f334499e == 0) {
            if (qVar != null) {
                qVar.invoke(Boolean.TRUE, "", fu1Var);
            }
        } else if (qVar != null) {
            Boolean bool = Boolean.FALSE;
            String str = this.f334502h;
            qVar.invoke(bool, str != null ? str : "", fu1Var);
        }
        ms0 ms0Var = this.f334503i;
        if (ms0Var.getInteger(0) == 106) {
            cu1 cu1Var = new cu1();
            com.tencent.mm.protobuf.g byteString = ms0Var.getByteString(1);
            cu1Var.parseFrom(byteString != null ? byteString.g() : null);
            ((xj2.j2) this.f334504m.l(xj2.j2.class)).f424154h.remove(Long.valueOf(cu1Var.getLong(0)));
        }
        return oh5.f0.f319900a;
    }
}
