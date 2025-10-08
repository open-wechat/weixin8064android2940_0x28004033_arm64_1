package k34;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class a extends c {
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d4  */
    @Override // k34.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v(org.json.JSONObject r13, com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer r14, int r15) {
        /*
            r12 = this;
            java.lang.String r0 = "data"
            kotlin.jvm.internal.o.g(r13, r0)
            java.lang.String r0 = "rootView"
            kotlin.jvm.internal.o.g(r14, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "invokeImpl:data:"
            r0.<init>(r1)
            r0.append(r13)
            java.lang.String r1 = ",viewId:"
            r0.append(r1)
            r0.append(r15)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.MBBaseInsertCoverViewJsApi"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            cl0.a r0 = r14.getF64667e()
            if (r0 != 0) goto L39
            java.lang.String r13 = "rootView.getCustomViewContainer() is null"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r13, r2)
            java.lang.String r13 = "fail:cover view is null"
            r12.u(r13)
            return
        L39:
            cl0.a r0 = r14.getF64667e()
            kotlin.jvm.internal.o.d(r0)
            com.tencent.mm.plugin.appbrand.page.aa r0 = r0.p(r15)
            r3 = 0
            if (r0 == 0) goto L49
            r0 = 1
            goto L4a
        L49:
            r0 = r3
        L4a:
            if (r0 == 0) goto L64
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r14 = "already exist:"
            r13.<init>(r14)
            r13.append(r15)
            java.lang.String r13 = r13.toString()
            com.tencent.mm.sdk.platformtools.m2.s(r1, r13, r2)
            java.lang.String r13 = "view already exist"
            r12.u(r13)
            return
        L64:
            android.content.Context r0 = r14.getContext()
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.o.f(r0, r4)
            android.view.View r0 = r12.w(r0, r13, r15)
            java.lang.String r4 = "parentId"
            int r4 = r13.optInt(r4, r3)
            cl0.a r5 = r14.getF64667e()     // Catch: org.json.JSONException -> L9a
            kotlin.jvm.internal.o.d(r5)     // Catch: org.json.JSONException -> L9a
            float[] r9 = r12.t(r13)     // Catch: org.json.JSONException -> L9a
            java.lang.String r14 = "hide"
            boolean r14 = r13.getBoolean(r14)     // Catch: org.json.JSONException -> L8f
            if (r14 == 0) goto L8d
            r14 = 4
            goto L90
        L8d:
            r10 = r3
            goto L91
        L8f:
            r14 = -1
        L90:
            r10 = r14
        L91:
            r11 = 0
            r6 = r0
            r7 = r15
            r8 = r4
            boolean r3 = r5.e(r6, r7, r8, r9, r10, r11)     // Catch: org.json.JSONException -> L9a
            goto L9f
        L9a:
            java.lang.String r14 = "addView fail"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r14, r2)
        L9f:
            if (r3 == 0) goto Ld4
            boolean r13 = r12.x(r15, r0, r13)
            if (r13 == 0) goto Lad
            java.lang.String r14 = ""
            r12.u(r14)
            goto Lb2
        Lad:
            java.lang.String r14 = "fail:onInsertView error"
            r12.u(r14)
        Lb2:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "insert view parentId:"
            r14.<init>(r0)
            r14.append(r4)
            java.lang.String r0 = ", viewId:"
            r14.append(r0)
            r14.append(r15)
            java.lang.String r15 = ", result:"
            r14.append(r15)
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r13, r2)
            return
        Ld4:
            java.lang.String r13 = "fail:insertView error"
            r12.u(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k34.a.v(org.json.JSONObject, com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer, int):void");
    }

    public View w(Context context, JSONObject data, int i16) {
        o.g(context, "context");
        o.g(data, "data");
        throw new IllegalStateException("inflateView must be inflated." + this);
    }

    public boolean x(int i16, View view, JSONObject data) {
        o.g(view, "view");
        o.g(data, "data");
        return true;
    }
}
