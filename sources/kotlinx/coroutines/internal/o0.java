package kotlinx.coroutines.internal;

import kotlinx.coroutines.s3;

/* loaded from: classes12.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final o0 f293161d = new o0();

    public o0() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        th5.i iVar = (th5.i) obj2;
        if (!(iVar instanceof s3)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? iVar : Integer.valueOf(iIntValue + 1);
    }
}
