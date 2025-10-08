package si5;

import java.util.List;

/* loaded from: classes14.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f356661d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(b0 b0Var) {
        super(0);
        this.f356661d = b0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ui5.c cVarA = ui5.g.a(this.f356661d.f356664a.h(), "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", null, null, true, 6, null);
        int i16 = ui5.k.Z0;
        List listC = ph5.b0.c(cVarA);
        return listC.isEmpty() ? ui5.i.f373303a : new ui5.l(listC);
    }
}
