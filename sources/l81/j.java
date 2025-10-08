package l81;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class j extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final j f296583d = new j();

    public j() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r6 r6Var = new r6(vj0.b.D(), "wxacache");
        w6.v(r6Var.o());
        r6 r6Var2 = new r6(r6Var, "unzip");
        w6.v(r6Var2.o());
        return r6Var2;
    }
}
