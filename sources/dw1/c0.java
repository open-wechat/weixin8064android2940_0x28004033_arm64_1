package dw1;

import com.tencent.mm.plugin.appbrand.service.y4;
import h21.b5;

/* loaded from: classes7.dex */
public final class c0 implements y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f216780a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f216781b;

    public c0(int i16, String str) {
        this.f216780a = i16;
        this.f216781b = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public final void a(b5 b5Var) {
        if (b5Var != null) {
            ew1.c cVar = ew1.c.f224352a;
            int i16 = this.f216780a;
            String field_nickname = b5Var.field_nickname;
            kotlin.jvm.internal.o.f(field_nickname, "field_nickname");
            cVar.a(i16, 3, field_nickname, 2, 2, this.f216781b);
        }
    }
}
