package mi5;

import di5.p;
import gk5.s0;
import ki5.f;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.o;
import nj5.j0;

/* loaded from: classes14.dex */
public final /* synthetic */ class d extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public static final d f305565d = new d();

    public d() {
        super(2);
    }

    @Override // kotlin.jvm.internal.e, ki5.c
    public final String getName() {
        return "loadFunction";
    }

    @Override // kotlin.jvm.internal.e
    public final f getOwner() {
        return i0.a(s0.class);
    }

    @Override // kotlin.jvm.internal.e
    public final String getSignature() {
        return "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;";
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s0 p06 = (s0) obj;
        j0 p16 = (j0) obj2;
        o.g(p06, "p0");
        o.g(p16, "p1");
        return p06.e(p16);
    }
}
