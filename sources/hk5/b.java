package hk5;

import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final /* synthetic */ class b extends l implements di5.l {
    public b(Object obj) {
        super(1, obj);
    }

    @Override // kotlin.jvm.internal.e, ki5.c
    public final String getName() {
        return "loadResource";
    }

    @Override // kotlin.jvm.internal.e
    public final ki5.f getOwner() {
        return i0.a(f.class);
    }

    @Override // kotlin.jvm.internal.e
    public final String getSignature() {
        return "loadResource(Ljava/lang/String;)Ljava/io/InputStream;";
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String p06 = (String) obj;
        o.g(p06, "p0");
        return ((f) this.receiver).a(p06);
    }
}
