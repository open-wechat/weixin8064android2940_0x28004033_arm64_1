package sh4;

import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class a extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final a f356477d = new a();

    public a() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        o.g(it, "it");
        return Boolean.valueOf(it.length() > 0);
    }
}
