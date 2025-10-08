package xs0;

import com.tencent.mm.repairer.config.mjtemplate.RepairerConfigTemplateSelectNonBlocking;

/* loaded from: classes.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final s f427462d = new s();

    public s() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        RepairerConfigTemplateSelectNonBlocking repairerConfigTemplateSelectNonBlocking = new RepairerConfigTemplateSelectNonBlocking();
        int iG = v55.c1.f378898a.g(repairerConfigTemplateSelectNonBlocking);
        boolean z16 = true;
        if (iG != 1 && (iG == 2 || 1 != ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(repairerConfigTemplateSelectNonBlocking))) {
            z16 = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("SnsMaasConfigImpl", "enableSelectTemplateNonBlocking: local:" + iG + ", result:" + z16, null);
        return Boolean.valueOf(z16);
    }
}
