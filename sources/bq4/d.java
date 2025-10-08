package bq4;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.pluginsdk.model.d2;
import com.tencent.mm.pluginsdk.ui.otherway.v;
import com.tencent.mm.sdk.platformtools.m2;
import dj.w;
import oh5.f0;

/* loaded from: classes6.dex */
public final class d extends b {

    /* renamed from: e, reason: collision with root package name */
    public y60.g f17415e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(d2 params, a aVar) {
        super(params, aVar);
        kotlin.jvm.internal.o.g(params, "params");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    @Override // bq4.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() {
        /*
            r9 = this;
            bq4.a r0 = r9.f17410b
            if (r0 == 0) goto L93
            com.tencent.mm.pluginsdk.ui.otherway.d0 r1 = com.tencent.mm.pluginsdk.ui.otherway.d0.f180499a
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            com.tencent.mm.pluginsdk.model.d2 r3 = r9.f17409a
            int r4 = r3.f178984g
            java.util.HashSet r5 = r3.f178983f
            java.lang.String r6 = r3.f178980c
            java.lang.String r3 = "blockSet"
            kotlin.jvm.internal.o.g(r5, r3)
            java.lang.String r3 = "text/html"
            java.lang.String r5 = r9.f17411c
            boolean r3 = kotlin.jvm.internal.o.b(r5, r3)
            java.lang.String r5 = r9.f17412d
            if (r3 == 0) goto L52
            r3 = 0
            if (r5 == 0) goto L34
            java.lang.String r7 = "http"
            boolean r7 = wk5.i0.w(r5, r7, r3)
            r8 = 1
            if (r7 != r8) goto L34
            r3 = r8
        L34:
            if (r3 == 0) goto L52
            android.content.Intent r3 = new android.content.Intent
            r3.<init>()
            java.lang.String r7 = "android.intent.action.VIEW"
            r3.setAction(r7)
            r7 = 268435456(0x10000000, float:2.524355E-29)
            r3.addFlags(r7)
            android.net.Uri r5 = android.net.Uri.parse(r5)
            r3.setData(r5)
            java.lang.String r5 = "android.intent.category.BROWSABLE"
            r3.addCategory(r5)
            goto L58
        L52:
        */
        //  java.lang.String r3 = "*/*"
        /*
            android.content.Intent r3 = com.tencent.mm.pluginsdk.ui.tools.f.b(r2, r3, r5)
        L58:
            r5 = r3
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r3 = 3
            if (r4 == r3) goto L76
            r3 = 4
            if (r4 == r3) goto L73
            r3 = 6
            if (r4 == r3) goto L70
            r3 = 7
            if (r4 == r3) goto L6d
            dj.b0 r3 = dj.b0.f211804n
            goto L78
        L6d:
            dj.b0 r3 = dj.b0.f211803m
            goto L78
        L70:
            dj.b0 r3 = dj.b0.f211805o
            goto L78
        L73:
            dj.b0 r3 = dj.b0.f211806p
            goto L78
        L76:
            dj.b0 r3 = dj.b0.f211806p
        L78:
            java.util.ArrayList r1 = r1.b(r2, r3, r4, r5, r6)
            java.util.Iterator r1 = r1.iterator()
        L80:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L90
            java.lang.Object r2 = r1.next()
            com.tencent.mm.pluginsdk.ui.otherway.u r2 = (com.tencent.mm.pluginsdk.ui.otherway.u) r2
            r7.add(r2)
            goto L80
        L90:
            r0.a(r7)
        L93:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: bq4.d.b():void");
    }

    @Override // bq4.b
    public void c(Context context, com.tencent.mm.pluginsdk.ui.otherway.u info) {
        Intent intent;
        f0 f0Var;
        String str;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(info, "info");
        m2.j("MicroMsg.OpenWayControllerAd", "open, itemType: " + info.h(), null);
        v vVar = info.f180578d;
        if (vVar == null || (intent = vVar.f180599o) == null) {
            return;
        }
        ej.m mVar = info.f180586o;
        if (mVar == null || (str = mVar.f221725a) == null) {
            f0Var = null;
        } else {
            ((w) ((ej.i) n0.c(ej.i.class))).fa(str, new ej.o(ej.n.f221734e, intent, context), new c(this, info));
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            m2.j("MicroMsg.OpenWayControllerAd", "aid is null, magicAdPosId: " + info.f180585n, null);
        }
    }
}
