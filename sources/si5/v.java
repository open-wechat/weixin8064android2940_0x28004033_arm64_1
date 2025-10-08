package si5;

import java.util.List;

/* loaded from: classes14.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f356735d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(b0 b0Var) {
        super(1);
        this.f356735d = b0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.l lVar = (oh5.l) obj;
        kotlin.jvm.internal.o.g(lVar, "<name for destructuring parameter 0>");
        String str = (String) lVar.f319907d;
        String str2 = (String) lVar.f319908e;
        ui5.c cVarA = ui5.g.a(this.f356735d.f356664a.h(), "'" + str + "()' member of List is redundant in Kotlin and might be removed soon. Please use '" + str2 + "()' stdlib extension instead", str2 + "()", null, true, 4, null);
        int i16 = ui5.k.Z0;
        List listC = ph5.b0.c(cVarA);
        return listC.isEmpty() ? ui5.i.f373303a : new ui5.l(listC);
    }
}
