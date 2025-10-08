package gp3;

import oh5.f0;

/* loaded from: classes9.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f255146d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Integer f255147e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.i f255148f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(j jVar, Integer num, com.tencent.mm.protobuf.i iVar) {
        super(1);
        this.f255146d = jVar;
        this.f255147e = num;
        this.f255148f = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String value = (String) obj;
        kotlin.jvm.internal.o.g(value, "value");
        int iIntValue = this.f255147e.intValue();
        int i16 = this.f255148f.f181697a.f181702d;
        j jVar = this.f255146d;
        jVar.addElement(iIntValue, jVar.d(value, i16));
        return f0.f319900a;
    }
}
