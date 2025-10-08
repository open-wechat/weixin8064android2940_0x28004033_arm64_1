package dv;

import android.content.Context;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f216204d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, Continuation continuation) {
        super(2, continuation);
        this.f216204d = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f216204d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h hVar = (h) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r7)
            dv.l r7 = dv.l.f216220a
            java.lang.String r7 = "checkMediaPermission selfPermission:"
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 0
            java.lang.String r2 = "android.permission.ACCESS_MEDIA_LOCATION"
            java.lang.String r3 = "MicroMsg.BizFlutterSelectPhotoHandler"
            r4 = 29
            if (r0 >= r4) goto L15
            goto L2d
        L15:
            r0 = 0
            android.content.Context r4 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Exception -> L2f
            int r4 = u3.j.a(r4, r2)     // Catch: java.lang.Exception -> L2f
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L2f
            r5.<init>(r7)     // Catch: java.lang.Exception -> L2f
            r5.append(r4)     // Catch: java.lang.Exception -> L2f
            java.lang.String r7 = r5.toString()     // Catch: java.lang.Exception -> L2f
            com.tencent.mm.sdk.platformtools.m2.j(r3, r7, r1)     // Catch: java.lang.Exception -> L2f
            if (r4 != 0) goto L37
        L2d:
            r0 = 1
            goto L37
        L2f:
            r7 = move-exception
            java.lang.String r4 = ""
            java.lang.Object[] r5 = new java.lang.Object[r0]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r7, r4, r5)
        L37:
            if (r0 != 0) goto L54
            java.lang.String r7 = "requestPermissions ACCESS_MEDIA_LOCATION"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r7, r1)
            java.lang.Class<h70.j> r7 = h70.j.class
            bv4.m r7 = bv4.n0.c(r7)
            h70.j r7 = (h70.j) r7
            android.content.Context r0 = r6.f216204d
            android.app.Activity r0 = (android.app.Activity) r0
            g70.f r7 = (g70.f) r7
            r7.getClass()
            r7 = 1001(0x3e9, float:1.403E-42)
            pp4.u.i(r0, r2, r7)
        L54:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: dv.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
