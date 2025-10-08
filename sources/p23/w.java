package p23;

import android.app.Activity;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323917d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f323918e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f323919f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(r0 r0Var, String str, String str2) {
        super(0);
        this.f323917d = r0Var;
        this.f323918e = str;
        this.f323919f = str2;
    }

    @Override // di5.a
    public Object invoke() {
        Activity activityB;
        MBBuildConfig mBBuildConfig = this.f323917d.f323885f;
        if (mBBuildConfig != null && (activityB = mBBuildConfig.b().B()) != null) {
            r0 r0Var = this.f323917d;
            String msg = this.f323918e;
            b43.g0 g0Var = b43.g0.f11874a;
            String instanceName = r0Var.f323881b;
            g0Var.getClass();
            kotlin.jvm.internal.o.g(instanceName, "instanceName");
            kotlin.jvm.internal.o.g(msg, "msg");
            if (!vs4.c.a()) {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            } else if (((Boolean) b43.g0.f11876c.b(g0Var, b43.g0.f11875b[0])).booleanValue()) {
                m2.e("MBServerUtil", "\u68c0\u6d4b\u5230 js \u5f02\u5e38: ".concat(msg), null);
            } else {
                ((rd5.t0) rd5.t0.f344539d).B(new b43.f0(activityB, instanceName, msg));
            }
        }
        HashSet hashSet = this.f323917d.f323886g;
        String str2 = this.f323919f;
        String str3 = this.f323918e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((j23.q) it.next()).F3(str2, str3);
        }
        r0 r0Var2 = this.f323917d;
        if (r0Var2.f323893n < 4) {
            m2.e(r0Var2.f323899t, "onStartupJsException", null);
            y33.i.Lb(y33.j.f429387e, this.f323917d.f323896q, "js-exception-startup", this.f323918e, null, 1.0f, 8, null);
            r0 r0Var3 = this.f323917d;
            r0Var3.f323895p = false;
            r0Var3.n();
        }
        return oh5.f0.f319900a;
    }
}
