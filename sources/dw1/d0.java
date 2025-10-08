package dw1;

import com.tencent.mm.plugin.appbrand.service.y4;
import h21.b5;

/* loaded from: classes7.dex */
public final class d0 implements y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f216795a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ vv1.d f216796b;

    public d0(int i16, vv1.d dVar) {
        this.f216795a = i16;
        this.f216796b = dVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public final void a(b5 b5Var) {
        if (b5Var != null) {
            ew1.c cVar = ew1.c.f224352a;
            int i16 = this.f216795a;
            String field_nickname = b5Var.field_nickname;
            kotlin.jvm.internal.o.f(field_nickname, "field_nickname");
            String field_username = this.f216796b.field_username;
            kotlin.jvm.internal.o.f(field_username, "field_username");
            cVar.a(i16, 3, field_nickname, 2, 2, field_username);
        }
    }
}
