package wm4;

import java.nio.IntBuffer;

/* loaded from: classes13.dex */
public final class w3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f393964d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(k4 k4Var) {
        super(1);
        this.f393964d = k4Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IntBuffer it = (IntBuffer) obj;
        kotlin.jvm.internal.o.g(it, "it");
        k4 k4Var = this.f393964d;
        rm0.a aVar = k4Var.f393833r;
        k4Var.p(it, aVar.f346954x, aVar.f346955y);
        return oh5.f0.f319900a;
    }
}
