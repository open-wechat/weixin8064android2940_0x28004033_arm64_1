package y62;

import wq4.y55;

/* loaded from: classes.dex */
public final class jv extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final jv f431048d = new jv();

    public jv() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        y55 y55Var = (y55) obj;
        return "type:" + y55Var.getInteger(0) + ",total:" + y55Var.getLong(1) + ",cur:" + y55Var.getLong(2) + ",id:" + y55Var.getString(3) + "; ";
    }
}
