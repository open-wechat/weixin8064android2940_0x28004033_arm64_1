package sh4;

import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class c extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final c f356479d = new c();

    public c() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        byte[] bArr = (byte[]) obj;
        boolean z16 = false;
        if (bArr != null) {
            o.d(bArr);
            if (!(bArr.length == 0)) {
                z16 = true;
            }
        }
        return Boolean.valueOf(z16);
    }
}
