package dl2;

import com.tencent.mm.sdk.platformtools.m2;
import sf2.d3;

/* loaded from: classes13.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f214873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f214874e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f214875f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(d3 d3Var, boolean z16, String str) {
        super(0);
        this.f214873d = d3Var;
        this.f214874e = z16;
        this.f214875f = str;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean a(boolean r8, java.lang.String r9, sf2.d3 r10, java.lang.String r11, sf2.d3 r12) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dl2.v.a(boolean, java.lang.String, sf2.d3, java.lang.String, sf2.d3):boolean");
    }

    @Override // di5.a
    public Object invoke() {
        try {
            d3 d3Var = this.f214873d;
            String str = this.f214875f;
            boolean z16 = this.f214874e;
            if (d3Var != null) {
                a(z16, str, d3Var, "syncMemoryCacheToDB from cache", d3Var);
            } else {
                d3 d3Var2 = (d3) w.f214878c.get(str);
                if (d3Var2 != null) {
                    a(z16, str, d3Var, "syncMemoryCacheToDB from id", d3Var2);
                } else {
                    m2.s("Finder.MediaCacheLogic", "syncMemoryCacheToDB noting for cache mediaId:" + str + " cache:" + d3Var, null);
                }
            }
        } catch (Throwable th6) {
            m2.s("Finder.MediaCacheLogic", "syncMemoryCacheToDB throwable e:" + th6, null);
        }
        return oh5.f0.f319900a;
    }
}
