package v61;

import oh5.f0;
import ph5.c1;

/* loaded from: classes6.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f379251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f379252e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f379253f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(com.tencent.mm.plugin.appbrand.y yVar, int i16, o oVar) {
        super(1);
        this.f379251d = yVar;
        this.f379252e = i16;
        this.f379253f = oVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        j result = (j) obj;
        kotlin.jvm.internal.o.g(result, "result");
        boolean z16 = result instanceof i;
        o oVar = this.f379253f;
        int i16 = this.f379252e;
        com.tencent.mm.plugin.appbrand.y yVar = this.f379251d;
        if (z16) {
            i iVar = (i) result;
            yVar.a(i16, oVar.w(yVar, f51.f.f225946a, c1.j(new oh5.l("data", iVar.f379239a), new oh5.l("width", Integer.valueOf(iVar.f379240b)), new oh5.l("height", Integer.valueOf(iVar.f379241c)))));
        } else if (result instanceof h) {
            String str2 = ((h) result).f379238a;
            if (str2 == null || str2.length() == 0) {
                str = "fail";
            } else {
                str = "fail: " + str2;
            }
            yVar.a(i16, oVar.o(str));
        }
        return f0.f319900a;
    }
}
