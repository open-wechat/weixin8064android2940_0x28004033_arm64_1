package we2;

import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final c1 f391288d = new c1();

    public c1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        boolean z17 = false;
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (z16 || vs4.c.a()) {
            z17 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        return Boolean.valueOf(z17);
    }
}
