package q6;

import coil.size.Size;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import pl5.k0;

/* loaded from: classes14.dex */
public abstract class j implements g {

    /* renamed from: b, reason: collision with root package name */
    public static final pl5.l f333449b;

    /* renamed from: c, reason: collision with root package name */
    public static final pl5.l f333450c;

    /* renamed from: a, reason: collision with root package name */
    public final pl5.m f333451a;

    static {
        pl5.k kVar = new pl5.k();
        kVar.f328501a = true;
        kVar.f328502b = true;
        f333449b = new pl5.l(kVar);
        pl5.k kVar2 = new pl5.k();
        kVar2.f328501a = true;
        kVar2.f328504d = true;
        f333450c = new pl5.l(kVar2);
    }

    public j(pl5.m callFactory) {
        o.g(callFactory, "callFactory");
        this.f333451a = callFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object d(q6.j r3, l6.a r4, java.lang.Object r5, coil.size.Size r6, o6.k r7, kotlin.coroutines.Continuation r8) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q6.j.d(q6.j, l6.a, java.lang.Object, coil.size.Size, o6.k, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // q6.g
    public boolean a(Object data) {
        o.g(data, "data");
        return true;
    }

    @Override // q6.g
    public Object b(l6.a aVar, Object obj, Size size, o6.k kVar, Continuation continuation) {
        return d(this, aVar, obj, size, kVar, continuation);
    }

    public abstract k0 e(Object obj);
}
