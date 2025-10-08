package sh1;

import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public final class g1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f356231d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f356232e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f356233f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(kotlin.jvm.internal.f0 f0Var, CountDownLatch countDownLatch, String str) {
        super(2);
        this.f356231d = f0Var;
        this.f356232e = countDownLatch;
        this.f356233f = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).intValue();
        ArrayList<com.tencent.wechat.aff.affroam.g> pkgs = (ArrayList) obj2;
        kotlin.jvm.internal.o.g(pkgs, "pkgs");
        int iMax = 0;
        for (com.tencent.wechat.aff.affroam.g gVar : pkgs) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CreatePackageUI", "preNum=" + iMax + ", curPkgName=" + gVar.f202442f + " deviceId=" + gVar.f202443g.f202604e, null);
            if (kotlin.jvm.internal.o.b(gVar.f202443g.f202604e, this.f356233f)) {
                String str = gVar.f202442f;
                kotlin.jvm.internal.o.f(str, "getPackageName(...)");
                if (wk5.i0.w(str, "WXGBACKUPPACKAGEPREFIX_", false)) {
                    Pattern patternCompile = Pattern.compile("\\d+");
                    kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
                    String str2 = gVar.f202442f;
                    kotlin.jvm.internal.o.f(str2, "getPackageName(...)");
                    Matcher matcher = patternCompile.matcher(str2);
                    kotlin.jvm.internal.o.f(matcher, "matcher(...)");
                    wk5.m mVarA = wk5.u.a(matcher, 23, str2);
                    iMax = mVarA != null ? Math.max(iMax, Integer.parseInt(((wk5.q) mVarA).c())) : Math.max(iMax, 1);
                }
            }
        }
        this.f356231d.f292775d = iMax;
        this.f356232e.countDown();
        return oh5.f0.f319900a;
    }
}
