package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public final class az {

    /* renamed from: a, reason: collision with root package name */
    public static final az f125793a = new az();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f125794b = new ConcurrentHashMap();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(com.tencent.mm.plugin.finder.viewmodel.component.az r5, java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5.getClass()
            boolean r0 = r7 instanceof com.tencent.mm.plugin.finder.viewmodel.component.sy
            if (r0 == 0) goto L16
            r0 = r7
            com.tencent.mm.plugin.finder.viewmodel.component.sy r0 = (com.tencent.mm.plugin.finder.viewmodel.component.sy) r0
            int r1 = r0.f127814g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f127814g = r1
            goto L1b
        L16:
            com.tencent.mm.plugin.finder.viewmodel.component.sy r0 = new com.tencent.mm.plugin.finder.viewmodel.component.sy
            r0.<init>(r5, r7)
        L1b:
            java.lang.Object r5 = r0.f127812e
            uh5.a r7 = uh5.a.f373049d
            int r1 = r0.f127814g
            r2 = 5
            r3 = 1
            if (r1 == 0) goto L37
            if (r1 != r3) goto L2f
            java.lang.Object r6 = r0.f127811d
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r5)
            goto L62
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r5)
            wq4.yj2 r5 = new wq4.yj2
            r5.<init>()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r5.set(r3, r1)
            boolean r1 = com.tencent.mm.storage.d3.L3(r6)
            if (r1 == 0) goto L4e
            r1 = r6
            goto L4f
        L4e:
            r1 = 0
        L4f:
            r4 = 3
            r5.set(r4, r1)
            com.tencent.mm.modelbase.i r5 = r5.d()
            r0.f127811d = r6
            r0.f127814g = r3
            java.lang.Object r5 = ch0.h.b(r5, r0)
            if (r5 != r7) goto L62
            goto L91
        L62:
            com.tencent.mm.modelbase.f r5 = (com.tencent.mm.modelbase.f) r5
            com.tencent.mm.plugin.finder.viewmodel.component.ry r7 = new com.tencent.mm.plugin.finder.viewmodel.component.ry
            boolean r0 = r5.b()
            com.tencent.mm.protobuf.f r1 = r5.f66523d
            wq4.zj2 r1 = (wq4.zj2) r1
            int r1 = r1.getInteger(r2)
            if (r1 != r3) goto L75
            goto L76
        L75:
            r3 = 0
        L76:
            com.tencent.mm.protobuf.f r1 = r5.f66523d
            wq4.zj2 r1 = (wq4.zj2) r1
            r2 = 6
            java.lang.String r1 = r1.getString(r2)
            if (r1 != 0) goto L83
            java.lang.String r1 = ""
        L83:
            r7.<init>(r6, r0, r3, r1)
            boolean r5 = r5.b()
            if (r5 == 0) goto L91
            java.util.concurrent.ConcurrentHashMap r5 = com.tencent.mm.plugin.finder.viewmodel.component.az.f125794b
            r5.put(r6, r7)
        L91:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.az.a(com.tencent.mm.plugin.finder.viewmodel.component.az, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean b() {
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        return ((Number) com.tencent.mm.plugin.finder.storage.a20.f119240u1.p()).intValue() == 1;
    }

    public boolean c(Context context, String username, int i16, di5.a passCall) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(passCall, "passCall");
        if (!b()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.PublishSecurityCheck", "[safeVerify] it's not in black list. username=".concat(username), null);
            passCall.invoke();
            return false;
        }
        ry ryVar = (ry) f125794b.get(username);
        if (ryVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.PublishSecurityCheck", "[safeVerify] ret=" + ryVar, null);
            if (ryVar.f127708c) {
                ah0.v.V(new xy(ryVar, context, i16));
                return true;
            }
            passCall.invoke();
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.PublishSecurityCheck", "[safeVerify] checkVerifyFromServer. username=".concat(username), null);
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(mb3.b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        d05.e.launch$default((d05.e) c1VarA, null, null, new zy(username, context, i16, passCall, null), 3, null);
        return true;
    }
}
