package i32;

import kotlin.jvm.internal.q;
import wq4.io2;

/* loaded from: classes.dex */
public final class g extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final g f266596d = new g();

    public g() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        io2 io2Var = (io2) obj;
        boolean z16 = true;
        if (io2Var.getInteger(2) != 2 && io2Var.getInteger(2) != 1) {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
