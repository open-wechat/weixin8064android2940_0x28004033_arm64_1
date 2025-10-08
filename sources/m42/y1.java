package m42;

import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final y1 f302447d = new y1();

    public y1() {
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
