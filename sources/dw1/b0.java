package dw1;

import com.tencent.mm.plugin.appbrand.service.y4;
import h21.b5;
import wq4.c06;

/* loaded from: classes7.dex */
public final class b0 implements y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f216775a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f216776b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c06 f216777c;

    public b0(int i16, int i17, String str, c06 c06Var) {
        this.f216775a = i17;
        this.f216776b = str;
        this.f216777c = c06Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public final void a(b5 b5Var) {
        if (b5Var == null) {
            String str = this.f216777c.f396036d;
            return;
        }
        ew1.c cVar = ew1.c.f224352a;
        int i16 = this.f216775a;
        String field_nickname = b5Var.field_nickname;
        kotlin.jvm.internal.o.f(field_nickname, "field_nickname");
        cVar.a(i16, 3, field_nickname, 2, 2, this.f216776b);
    }
}
