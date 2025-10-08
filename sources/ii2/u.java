package ii2;

import com.tencent.mm.storage.i8;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i8 f270285d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(i8 i8Var) {
        super(0);
        this.f270285d = i8Var;
    }

    @Override // di5.a
    public Object invoke() {
        i8 i8Var = this.f270285d;
        String strJ = i8Var != null ? i8Var.j() : null;
        if (strJ == null) {
            strJ = "";
        }
        return "index = -1, content = ".concat(strJ);
    }
}
